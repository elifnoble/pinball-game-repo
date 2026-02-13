import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.Menu;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.VBox;
import javafx.scene.Parent;
import java.util.concurrent.ScheduledExecutorService;
import javafx.scene.text.Font;
import java.util.concurrent.Executors;
import javafx.scene.text.FontWeight;
import javafx.scene.text.FontPosture;
import javafx.scene.layout.Pane;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.layout.StackPane;
import javafx.scene.Node;
import javafx.scene.text.Text;
import javafx.scene.paint.Color;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javafx.util.Duration;
import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.control.Slider;
import javafx.scene.control.CustomMenuItem;
import javafx.scene.control.ProgressBar;
import javafx.scene.Group;
import javafx.scene.paint.PhongMaterial;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import java.util.Optional;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;
import javafx.animation.AnimationTimer;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
/**
 * Write a description of JavaFX class ContentFrame here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ContentFrame extends StackPane{
        
        public ContentFrame(Node content){
            setAlignment(Pos.CENTER); // content will be in the centre
            
            Rectangle frame = new Rectangle(200,200); // the square frame around the content
            frame.setArcWidth(25); // makes the corners smoother
            frame.setArcHeight(25);
            frame.setStroke(Color.WHITESMOKE); // sets the colour of the border
            
            getChildren().addAll(frame, content);
        }
        
}