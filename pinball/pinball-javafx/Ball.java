import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Ball {
    double x, y;
    double dx, dy;
    double radius;
    Color color;

    public Ball(double x, double y, double radius, Color color) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.color = color;
        this.dx = 0;
        this.dy = 0;
    }

    public void applyGravity(double gravity) {
        this.dy += gravity;
    }

    public void updatePosition() {
        this.x += this.dx;
        this.y += this.dy;
    }

    public void draw(GraphicsContext gc) {
        gc.setFill(this.color);
        gc.fillOval(this.x - this.radius, this.y - this.radius, this.radius * 2, this.radius * 2);
    }
}