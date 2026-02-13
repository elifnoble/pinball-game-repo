// ========== PinballGame.java ==========
import javafx.animation.AnimationTimer;
import javafx.geometry.Point2D; // Import Point2D
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class PinballGame extends Pane {

    private final double WIDTH = 400; // Game area width
    private final double HEIGHT = 600; // Game area height

    private Canvas canvas;
    private GraphicsContext gc;
    private AnimationTimer gameLoop;

    private Ball ball;
    private Flipper leftFlipper;
    private Flipper rightFlipper;
    private List<Bumper> bumpers;

    // --- Funnel Line Points ---
    private final double FUNNEL_START_Y = 350; // Y-coord where funnel lines start from walls/separator
    private final double FUNNEL_END_GAP = 5;   // Small horizontal gap from flipper pivot
    private Point2D funnelLeftStart, funnelLeftEnd;
    private Point2D funnelRightStart, funnelRightEnd;
    // --- Plunger Separator Wall Points ---
    private Point2D plungerWallStart, plungerWallEnd; // Added for separator physics
    // --------------------------

    private final int FLIPPER_SPACING = 75; // Original spacing

    private int score = 0;
    private int lives = 3;

    private boolean leftFlipperActive = false;
    private boolean rightFlipperActive = false;
    private boolean plungerPulled = false;
    private double plungerPower = 0;
    private final double MAX_PLUNGER_POWER = 40;

    private Sound soundManager; // Reference to Elif's Sound class
    private BorderPane mainLayout; // Reference to the main layout to switch back
    private Node oldStartScreen; // Reference to the node to switch back to on game over

    private final double GRAVITY = 0.15;
    private final double FLIPPER_STRENGTH = -12.0;
    private final double PLUNGER_RELEASE_VELOCITY_SCALE = -0.3;
    private final double BALL_LOSS_Y = HEIGHT - 10; // Y-coordinate below which ball is lost
    private final double LINE_BOUNCE_DAMPING = 0.7; // Damping factor for funnel/wall bounce
    // *** Define push-out buffer constant ***
    private final double COLLISION_PUSH_BUFFER = 0.5;


    public PinballGame(BorderPane mainLayout, Sound soundManager, Node oldStartScreen) {
        this.mainLayout = mainLayout;

        this.soundManager = soundManager;
        this.oldStartScreen = oldStartScreen;

        setPrefSize(WIDTH, HEIGHT);
        this.canvas = new Canvas(WIDTH, HEIGHT);
        // Center Canvas
         double parentWidth = 900; // Assuming the standard width from StartScreen etc.
         this.canvas.setLayoutX((parentWidth - WIDTH) / 2);
        this.canvas.setLayoutY(0);
        this.gc = canvas.getGraphicsContext2D();
        getChildren().add(canvas);

        initGameElements();
        initBoundaryLines(); // Renamed to include all lines
        resetBallToPlunger(); // Start ball at plunger
    }

    private void initGameElements() {
        // Initialise Ball
        ball = new Ball(0, 0, 8, Color.WHITE); // Position set by resetBallToPlunger

        // Initialise Flippers (Using original positions)
        double flipperLen = 60;
        double flipperWid = 10;
        double flipperPivotY = HEIGHT - 60;

        double leftFlipperPivotX = WIDTH / 2 - FLIPPER_SPACING; // Original: 125
        double rightFlipperPivotX = WIDTH / 2 + FLIPPER_SPACING; // Original: 275
        leftFlipper = new Flipper(leftFlipperPivotX, flipperPivotY, flipperLen, flipperWid, Flipper.Side.LEFT, Color.BLUE);
        rightFlipper = new Flipper(rightFlipperPivotX, flipperPivotY, flipperLen, flipperWid, Flipper.Side.RIGHT, Color.BLUE);

        bumpers = new ArrayList<>();

        // Circular bumpers
        bumpers.add(new Bumper(WIDTH / 2, 150, 20, 150, Bumper.Shape.CIRCLE));
        bumpers.add(new Bumper(WIDTH / 2 - 100, 250, 15, 100, Bumper.Shape.CIRCLE));
        bumpers.add(new Bumper(WIDTH / 2 + 100, 250, 15, 100, Bumper.Shape.CIRCLE));

        // Rectangular bumpers
        bumpers.add(new Bumper(WIDTH / 2 - 50, 350, 20, 120, Bumper.Shape.RECTANGLE));
        bumpers.add(new Bumper(WIDTH / 2 + 50, 350, 20, 120, Bumper.Shape.RECTANGLE));
        bumpers.add(new Bumper(WIDTH / 2, 400, 25, 200, Bumper.Shape.RECTANGLE));
    }

    // --- Method to define funnel and plunger wall lines ---
    private void initBoundaryLines() { // Renamed
        // Left Funnel Line (Starts from left wall)
        funnelLeftStart = new Point2D(0, FUNNEL_START_Y);
        funnelLeftEnd = new Point2D(leftFlipper.pivotX - FUNNEL_END_GAP, leftFlipper.pivotY);

        // Right Funnel Line (Starts from plunger lane separator)
        funnelRightStart = new Point2D(WIDTH - 40, FUNNEL_START_Y);
        funnelRightEnd = new Point2D(rightFlipper.pivotX + FUNNEL_END_GAP, rightFlipper.pivotY);

        // Plunger Separator Wall Line (Vertical segment below funnel start)
        plungerWallStart = new Point2D(WIDTH - 40, FUNNEL_START_Y);
        plungerWallEnd = new Point2D(WIDTH - 40, HEIGHT); // Goes down to bottom
    }
    // ----------------------------------------


    private void resetBallToPlunger() {
        ball.x = WIDTH - 25; // Plunger lane on the right
        ball.y = HEIGHT - 50;
        ball.dx = 0;
        ball.dy = 0;
        plungerPower = 0;
        plungerPulled = false;
    }


    public void startGameLoop() {
        gameLoop = new AnimationTimer() {
            private long lastTime = System.nanoTime();
            private final long interval = 1_000_000_000L / 60; // Target 60 FPS

            @Override
            public void handle(long now) {
                if (now - lastTime >= interval) {
                    updateGameLogic();
                    drawGame();
                    lastTime = now;
                }
            }
        };

        gameLoop.start(); // Start animation timer
    }

    public void stopGameLoop() {
        if (gameLoop != null) {
            gameLoop.stop();
        }
    }

    private void updateGameLogic() {
        if (lives <= 0) return; // Game already over

        // Update Flipper Angles
        leftFlipper.update(leftFlipperActive);
        rightFlipper.update(rightFlipperActive);

        // Apply Gravity if ball is in play area
        if (ball.x < WIDTH - 40) { // Don't apply gravity in plunger lane
             ball.applyGravity(GRAVITY);
        }

        // Move Ball
        ball.updatePosition();

        // --- Collision Detection ---

        // Walls (Only apply collision checks ABOVE the funnel start point)
        if (ball.y < FUNNEL_START_Y) {
            if (ball.x - ball.radius <= 0) { // Left wall
                ball.x = ball.radius;
                ball.dx *= -0.8;
            }
            // Right wall (Main Area side - Plunger Separator)
            if (ball.x + ball.radius >= WIDTH - 40) {
                 ball.x = WIDTH - 40 - ball.radius;
                 ball.dx *= -0.8;
            }
        }
         // Absolute Right Wall (Only relevant inside plunger lane)
        if (ball.x > WIDTH - 40 && ball.x + ball.radius >= WIDTH) { // Check it's actually in the lane
             ball.x = WIDTH - ball.radius;
             ball.dx *= -0.8;
        }

         if (ball.y - ball.radius <= 0) { // Top wall
            ball.y = ball.radius;
            ball.dy *= -0.8;
        }


        // Bumpers
        for (Bumper bumper : bumpers) {
            if (bumper.checkCollision(ball)) {
                score += bumper.scoreValue;
                double angle = Math.atan2(ball.y - bumper.y, ball.x - bumper.x);
                double speed = Math.sqrt(ball.dx * ball.dx + ball.dy * ball.dy) * 1.1; // slight boost
                ball.dx = Math.cos(angle) * speed;
                ball.dy = Math.sin(angle) * speed;
                // --- Push out slightly from bumper ---
                // Calculate overlap based on distance (more accurate for rectangle corners)
                double dist = Math.sqrt(Math.pow(ball.x - bumper.x, 2) + Math.pow(ball.y - bumper.y, 2));
                double radiiSum = ball.radius + (bumper.shape == Bumper.Shape.CIRCLE ? bumper.radius : Math.max(bumper.width, bumper.height)/2.0); // Estimate rect radius

                // Check if dist is valid before calculating overlap this way
                if (dist > 0 && dist < radiiSum) {
                     double overlap = radiiSum - dist;
                     // *** INCREASED BUMPER PUSH BUFFER ***
                     double pushX = Math.cos(angle) * (overlap + COLLISION_PUSH_BUFFER);
                     double pushY = Math.sin(angle) * (overlap + COLLISION_PUSH_BUFFER);
                     ball.x += pushX;
                     ball.y += pushY;
                } else if (dist == 0) { // Exactly overlapping center - push out directly
                     ball.x += Math.cos(angle) * (ball.radius + COLLISION_PUSH_BUFFER);
                     ball.y += Math.sin(angle) * (ball.radius + COLLISION_PUSH_BUFFER);
                }
                // -------------------------------------
                 if (soundManager != null) soundManager.playBumperSound();
            }
        }

        // --- Boundary Line Collisions ---
        // Check funnel lines only if near/below start Y
        if (ball.y >= FUNNEL_START_Y - ball.radius) {
            checkAndHandleLineCollision(ball, funnelLeftStart, funnelLeftEnd);
            checkAndHandleLineCollision(ball, funnelRightStart, funnelRightEnd);
            // Check plunger separator wall only if near/below start Y AND potentially near the wall
             if (ball.x >= WIDTH - 40 - ball.radius) { // Optimization
                 checkAndHandleLineCollision(ball, plungerWallStart, plungerWallEnd);
             }
        }
        // -----------------------------

        // Flippers
        if (leftFlipper.checkCollision(ball)) {
             applyFlipperBounce(ball, leftFlipper);
             if (soundManager != null) soundManager.playFlipperSound();
        }
        if (rightFlipper.checkCollision(ball)) {
            applyFlipperBounce(ball, rightFlipper);
             if (soundManager != null) soundManager.playFlipperSound();
        }

        // Ball Lost Check
        if (ball.y > BALL_LOSS_Y) {
            lives--;
            if (soundManager != null) soundManager.playLostBallSound();
            if (lives <= 0) {
                signalGameOver();
            } else {
                resetBallToPlunger();
            }
        }
    }

     // --- Funnel/Wall Collision Helper ---
     private void checkAndHandleLineCollision(Ball ball, Point2D lineStart, Point2D lineEnd) {
        double lineX1 = lineStart.getX();
        double lineY1 = lineStart.getY();
        double lineX2 = lineEnd.getX();
        double lineY2 = lineEnd.getY();

        double pointX = ball.x;
        double pointY = ball.y;

        // Find closest point on the line segment to the ball center
        double lineLenSq = distSq(lineX1, lineY1, lineX2, lineY2);

        if (lineLenSq < 1e-9) return; // Avoid division by zero / handle tiny segments

        // Project point onto the line: t = dot(P-A, B-A) / |B-A|^2
        double t = ((pointX - lineX1) * (lineX2 - lineX1) + (pointY - lineY1) * (lineY2 - lineY1)) / lineLenSq;
        t = Math.max(0, Math.min(1, t)); // Clamp t to [0, 1]

        double closestX = lineX1 + t * (lineX2 - lineX1);
        double closestY = lineY1 + t * (lineY2 - lineY1);

        // Check distance from ball center to closest point
        double distSqToClosest = distSq(pointX, pointY, closestX, closestY);

        if (distSqToClosest <= ball.radius * ball.radius) {
            // Collision detected!

            // Calculate line normal
            double lineVecX = lineX2 - lineX1;
            double lineVecY = lineY2 - lineY1;
            double normalX, normalY;
            double epsilon = 1e-6;

            if (Math.abs(lineVecX) < epsilon) { // Vertical Line
                normalY = 0;
                normalX = (ball.x > lineX1) ? -1.0 : 1.0;
            } else if (Math.abs(lineVecY) < epsilon) { // Horizontal Line
                normalX = 0;
                normalY = (ball.y > lineY1) ? -1.0 : 1.0;
            } else { // Slanted lines
                 normalX = -lineVecY;
                 normalY = lineVecX;
                 double len = Math.sqrt(normalX * normalX + normalY * normalY);
                 if (len > epsilon) {
                     normalX /= len;
                     normalY /= len;
                 } else {
                     normalX = 0; normalY = -1;
                 }
                 // Ensure normal points inwards for funnels
                 double midX = (lineX1 + lineX2) / 2.0;
                 double midY = (lineY1 + lineY2) / 2.0;
                 double toCenterX = WIDTH / 2.0 - midX;
                 double toCenterY = HEIGHT / 1.5 - midY; // Check against a point lower down
                 if (normalX * toCenterX + normalY * toCenterY < 0) {
                     normalX *= -1.0;
                     normalY *= -1.0;
                 }
            }


            // Reflect velocity
            double dotProduct = ball.dx * normalX + ball.dy * normalY;

             if (dotProduct < 0) { // Only reflect if moving towards line
                 double reflectDx = ball.dx - 2 * dotProduct * normalX;
                 double reflectDy = ball.dy - 2 * dotProduct * normalY;

                 // Apply damping
                 ball.dx = reflectDx * LINE_BOUNCE_DAMPING;
                 ball.dy = reflectDy * LINE_BOUNCE_DAMPING;

                 // Push ball out slightly along the normal
                 double penetration = ball.radius - Math.sqrt(distSqToClosest);
                 // *** INCREASED LINE PUSH BUFFER ***
                 double pushAmount = Math.max(0, penetration) + COLLISION_PUSH_BUFFER;
                 ball.x += normalX * pushAmount;
                 ball.y += normalY * pushAmount;

                  if (soundManager != null) soundManager.playBumperSound(); // Reuse sound
             }
        }
     }

     // Helper for squared distance between points
    private double distSq(double x1, double y1, double x2, double y2) {
        double dx = x1 - x2;
        double dy = y1 - y2;
        return dx * dx + dy * dy;
    }
    // -------------------------------


     private void applyFlipperBounce(Ball ball, Flipper flipper) {
        ball.dy = FLIPPER_STRENGTH;
        // Add some horizontal component based on flipper side
        ball.dx += (flipper.side == Flipper.Side.LEFT ? 1 : -1) * Math.random() * 3; // Add variability
        // Prevent ball sinking into flipper
        ball.y = Math.min(ball.y, flipper.pivotY - ball.radius - 2);
    }


    private void drawGame() {
        // Clear Canvas
        gc.setFill(Color.rgb(10, 10, 30)); // Dark blue background
        gc.fillRect(0, 0, WIDTH, HEIGHT);

        // Draw Walls / Boundaries
        gc.setStroke(Color.LIGHTGRAY);
        gc.setLineWidth(2);
        gc.strokeLine(0, 0, WIDTH, 0); // Top

        // --- Draw Partial Side Walls ---
        gc.strokeLine(0, 0, 0, FUNNEL_START_Y); // Left wall down to funnel start
        gc.strokeLine(WIDTH - 40, FUNNEL_START_Y, WIDTH - 40, HEIGHT); // Plunger Separator
        gc.strokeLine(WIDTH, 0, WIDTH, HEIGHT); // Absolute right edge
        // --- End Partial Side Walls ---


        // --- Draw Funnel Lines ---
        gc.setStroke(Color.WHITE); // Funnel color like the sketch
        gc.setLineWidth(3);      // Make them visible
        if (funnelLeftStart != null && funnelLeftEnd != null) {
            gc.strokeLine(funnelLeftStart.getX(), funnelLeftStart.getY(), funnelLeftEnd.getX(), funnelLeftEnd.getY());
        }
        if (funnelRightStart != null && funnelRightEnd != null) {
            gc.strokeLine(funnelRightStart.getX(), funnelRightStart.getY(), funnelRightEnd.getX(), funnelRightEnd.getY());
        }
        // -------------------------

        // Draw Bumpers
        for (Bumper bumper : bumpers) {
            bumper.draw(gc);
        }

        // Draw Flippers
        leftFlipper.draw(gc);
        rightFlipper.draw(gc);

        // Draw Ball
        ball.draw(gc);

        // Draw Plunger
        gc.setFill(Color.GRAY);
        gc.fillRect(WIDTH - 30, HEIGHT - 10 - plungerPower, 15, 10 + plungerPower);


        // Draw Score and Lives
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        gc.fillText("Score: " + score, 20, 30);
        gc.fillText("Lives: " + lives, WIDTH - 80, 30);

        // Draw Game Over Text if applicable
        if (lives <= 0) {
            gc.setFill(Color.RED);
            gc.setFont(Font.font("Arial", FontWeight.BOLD, 50));
            String gameOverMsg = "GAME OVER";
            double textWidth = gameOverMsg.length() * gc.getFont().getSize() * 0.6; // Rough estimate
            gc.fillText(gameOverMsg, (WIDTH - textWidth) / 2, HEIGHT / 2);
        }
    }

    public void handleKeyPress(KeyCode code) {
        switch (code) {
            case LEFT:
            case A: // Allow WASD too
                leftFlipperActive = true;
                break;
            case RIGHT:
            case D:
                rightFlipperActive = true;
                break;
            case SPACE:
            case DOWN: // Allow Down Arrow for plunger
                 if(ball.x > WIDTH - 40 && ball.y > HEIGHT - 100){ // Check ball is in lane and near bottom
                     plungerPulled = true;
                     plungerPower = Math.min(plungerPower + 4, MAX_PLUNGER_POWER); // Increase power
                 }
                break;
        }
    }

    public void handleKeyRelease(KeyCode code) {
        switch (code) {
            case LEFT:
            case A:
                leftFlipperActive = false;
                break;
            case RIGHT:
            case D:
                rightFlipperActive = false;
                break;
            case SPACE:
             case DOWN:
                 if (plungerPulled) {
                     // Launch ball
                     ball.dy = plungerPower * PLUNGER_RELEASE_VELOCITY_SCALE;
                     plungerPower = 0;
                     plungerPulled = false;
                     // Add slight random sideways nudge out of the lane
                     ball.dx = -1 - Math.random() * 2;
                      if (soundManager != null) soundManager.playSpringSound();
                 }
                 break;
        }
    }

    // No changes made to signalGameOver() as per strict instructions
    private void signalGameOver() {
        MenuBar menuBar = (MenuBar) mainLayout.getTop();
        ArrayList<MenuItem> menuItmsList = new ArrayList<>();
        // Robustly find menu items (assuming File->Play is 0, Help->About is 2 based on original code)
        if (menuBar != null && menuBar.getMenus().size() > 0) {
            Menu fileMenu = menuBar.getMenus().get(0);
             if (fileMenu != null && fileMenu.getItems().size() > 0) {
                 menuItmsList.add(fileMenu.getItems().get(0)); // Add Play item
             } else {
                 menuItmsList.add(null); // Placeholder
             }
        } else {
             menuItmsList.add(null); // Placeholder
        }

         // Add placeholder for potential second item in File menu if structure changes
        menuItmsList.add(null);

        if (menuBar != null && menuBar.getMenus().size() > 1) {
             Menu helpMenu = menuBar.getMenus().get(1);
             if (helpMenu != null && helpMenu.getItems().size() > 0) {
                  menuItmsList.add(helpMenu.getItems().get(0)); // Add About item
             } else {
                 menuItmsList.add(null); // Placeholder
             }
        } else {
             menuItmsList.add(null); // Placeholder
        }

        stopGameLoop();

        StartScreen.saveHighScoreIfBeaten(score);

        MenuItem playItm = menuItmsList.size() > 0 ? menuItmsList.get(0) : null; // Index 0
        MenuItem aboutItm = menuItmsList.size() > 2 ? menuItmsList.get(2) : null; // Index 2

        // Play game over sound (moved here to play before pause)
        if (soundManager != null) {
             javafx.application.Platform.runLater(() -> soundManager.playGameOverSound());
        }

        javafx.animation.PauseTransition pause = new javafx.animation.PauseTransition(javafx.util.Duration.seconds(2));
        pause.setOnFinished(event -> {
             javafx.application.Platform.runLater(() -> {
                // Ensure menu items are not null before passing
                GameOverTransition transition = new GameOverTransition(mainLayout, oldStartScreen, playItm, aboutItm, score);
                transition.play();
             });
        });
        pause.play();
    }
}