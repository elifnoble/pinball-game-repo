import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.Random;

public class Bumper {
    enum Shape { CIRCLE, RECTANGLE }

    double x, y;
    double radius; // Used for circular bumpers
    double width, height; // Used for rectangular bumpers
    int scoreValue;
    Color color;
    Shape shape;

    private static final Random rand = new Random();

    public Bumper(double x, double y, double size, int scoreValue, Shape shape) {
        this.x = x;
        this.y = y;
        this.scoreValue = scoreValue;
        this.shape = shape;

        // Assign size based on shape
        if (shape == Shape.CIRCLE) {
            this.radius = size;
            this.color = Color.RED;       // Red for circles
        } else { // RECTANGLE
            this.width = size * 1.5;
            this.height = size;
            this.color = Color.YELLOW;    // Yellow for rectangles
        }
    }

    public void draw(GraphicsContext gc) {
        // Fill the shape with the bumper colour
        gc.setFill(this.color);
        
        gc.setStroke(Color.WHITE);
        gc.setLineWidth(2);  // Stroke thickness

        if (shape == Shape.CIRCLE) {
            gc.fillOval(x - radius, y - radius, radius * 2, radius * 2);
            gc.strokeOval(x - radius, y - radius, radius * 2, radius * 2);
        } else { // RECTANGLE with rounded corners
            double arcWidth = 15;   // Horizontal corner radius
            double arcHeight = 15;  // Vertical corner radius

            gc.fillRoundRect(x - width / 2, y - height / 2, width, height, arcWidth, arcHeight);
            gc.strokeRoundRect(x - width / 2, y - height / 2, width, height, arcWidth, arcHeight);
        }
    }

    public boolean checkCollision(Ball ball) {
        if (shape == Shape.CIRCLE) {
            double dx = ball.x - this.x;
            double dy = ball.y - this.y;
            double distanceSquared = dx * dx + dy * dy;
            double totalRadius = ball.radius + this.radius;
            return distanceSquared <= totalRadius * totalRadius;
        } else { // RECTANGLE collision check
            return ball.x + ball.radius > x - width / 2 &&
                   ball.x - ball.radius < x + width / 2 &&
                   ball.y + ball.radius > y - height / 2 &&
                   ball.y - ball.radius < y + height / 2;
        }
    }
}