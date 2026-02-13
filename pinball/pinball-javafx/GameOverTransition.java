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
import javafx.scene.image.Image;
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
import javafx.animation.SequentialTransition;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;
import javafx.stage.Popup;
import javafx.animation.Interpolator;
import javafx.scene.shape.Polygon;
import javafx.scene.layout.AnchorPane;

 import javafx.scene.shape.Circle;
 import javafx.geometry.Bounds;

/**
 * Write a description of JavaFX class GameOverTransition here.
 *
 * @author Elif Noble
 * @version (a version number or a date)
 */
public class GameOverTransition extends SeqTransition{

    private GameOverScreen gameOverScreen;
    private BorderPane root;

    // Constructor updated to remove menuItm2 (Pause)
    public GameOverTransition(BorderPane root, Node oldScreen, MenuItem menuItm1, MenuItem menuItm3, int score){
        super();
        this.root = root;
        // Pass only menuItm1 (Play) and menuItm3 (About) to GameOverScreen
        this.gameOverScreen = new GameOverScreen(root, oldScreen, menuItm1, menuItm3, score);
        this.root.setCenter(gameOverScreen);
        bottomToMiddle();

    }

    private void bottomToMiddle(){
        Text[] letters = gameOverScreen.getLetters();

        for (int i = 0; i < letters.length; i++) {
            Text letter = letters[i];


            TranslateTransition tt = new TranslateTransition(Duration.seconds(0.1), letter);

            tt.setFromY(800);
            tt.setToY(-100);
            tt.setDelay(Duration.millis( i * 0.1));

            FadeTransition ft = new FadeTransition(Duration.seconds(0.1), letter);
            ft.setFromValue(0);
            ft.setToValue(1);
            ft.setDelay(Duration.millis(i * 10));

            sequentialTransition.getChildren().addAll(ft, tt);
        }

   }
}