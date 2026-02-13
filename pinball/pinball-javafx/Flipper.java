import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.transform.Affine;
import javafx.scene.transform.Rotate;

public class Flipper {
    enum Side { LEFT, RIGHT }

    double pivotX, pivotY;
    double length;
    double width;
    double currentAngle; // Angle in degrees
    double restAngle;    // Angle when inactive
    double activeAngle;  // Angle when active
    boolean active = false;
    Side side;
    Color color;

    private final double ROTATION_SPEED = 8.0; // Degrees per update tick

    public Flipper(double pivotX, double pivotY, double length, double width, Side side, Color color) {
        this.pivotX = pivotX;
        this.pivotY = pivotY;
        this.length = length;
        this.width = width;
        this.side = side;
        this.color = color;

        if (side == Side.LEFT) {
            // Assuming these values work visually for the left flipper based on the video
            this.restAngle = 30;  // Pointing slightly up-right
            this.activeAngle = -30; // Pointing slightly up-left (Or wherever it swings to)
        } else { // RIGHT
            // Mirror the angles used for the left flipper across the Y-axis
            // Left rest (30) mirrored -> 180 - 30 = 150
            // Left active (-30) mirrored -> 180 - (-30) = 210
            this.restAngle = 150; // Pointing slightly up-left
            this.activeAngle = 210; // Pointing slightly up-right (Swinging opposite to left active)
            // --- Old Incorrect Angles ---
            // this.restAngle = -30; // Original: Pointing down-right
            // this.activeAngle = 30;  // Original: Pointing up-right (incorrect swing)
        }
        this.currentAngle = this.restAngle;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    public void update(boolean isActive) {
         this.active = isActive;
        // Smoothly move towards target angle
        double targetAngle = active ? activeAngle : restAngle;
        if (currentAngle < targetAngle) {
            currentAngle += ROTATION_SPEED;
            if (currentAngle > targetAngle) currentAngle = targetAngle;
        } else if (currentAngle > targetAngle) {
            currentAngle -= ROTATION_SPEED;
            if (currentAngle < targetAngle) currentAngle = targetAngle;
        }
    }

    public void draw(GraphicsContext gc) {
        gc.save(); // Save current transform state
        gc.translate(pivotX, pivotY); // Move origin to pivot point
        gc.rotate(currentAngle); // Rotate the context
        gc.setFill(color);

        // Draw the flipper rectangle relative to the new origin (0,0)
        // Adjust drawing based on side if needed, here we draw centered on pivot's width
        gc.fillRect(0, -width / 2, length, width); // Draw extending along positive X axis after rotation

        gc.restore(); // Restore original transform state
    }

     // Simple collision check using line segment intersection
     public boolean checkCollision(Ball ball) {
        Point2D endPoint = getEndPoint();
        Point2D startPoint = new Point2D(pivotX, pivotY);

        // Basic check: is ball anywhere near the flipper's sweep?
        // A more precise check would involve distance from point to line segment
        double distSq = distanceSq(ball.x, ball.y, startPoint.getX(), startPoint.getY(), endPoint.getX(), endPoint.getY());

        // Check if ball center is within flipper length + ball radius distance from the line segment
         // And also check if ball is roughly within the vertical range of the flipper
        // Collision check likely needs refinement for accurate physics, but using original check for now.
        return distSq <= (ball.radius + width/2) * (ball.radius + width/2) &&
               ball.y > pivotY - length * 0.5 && ball.y < pivotY + length * 0.5; // Rough vertical check
    }

    // Helper to get the flipper's tip coordinates
     private Point2D getEndPoint() {
        double angleRad = Math.toRadians(currentAngle);
        double endX = pivotX + length * Math.cos(angleRad);
        double endY = pivotY + length * Math.sin(angleRad);
        return new Point2D(endX, endY);
    }

     // --- Point-to-Line Segment Distance Squared ---
     // Adapted from https://stackoverflow.com/a/1501725
     private double distanceSq(double px, double py, double x1, double y1, double x2, double y2) {
        double l2 = distSq(x1, y1, x2, y2);
        if (l2 == 0.0) return distSq(px, py, x1, y1);
        double t = ((px - x1) * (x2 - x1) + (py - y1) * (y2 - y1)) / l2;
        t = Math.max(0, Math.min(1, t)); // Clamp t to [0, 1]
        double projX = x1 + t * (x2 - x1);
        double projY = y1 + t * (y2 - y1);
        return distSq(px, py, projX, projY);
    }

     private double distSq(double x1, double y1, double x2, double y2) {
        double dx = x1 - x2;
        double dy = y1 - y2;
        return dx * dx + dy * dy;
    }

}