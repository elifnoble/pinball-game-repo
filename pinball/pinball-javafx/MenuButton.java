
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
import javafx.scene.effect.GaussianBlur;
import javafx.scene.effect.Glow;
import javafx.scene.shape.Circle;
import javafx.geometry.Bounds;

public class MenuButton extends StackPane {
    private Sound sound = new Sound();
    private Text text;
    private static final Font FONT = Font.font("Arial", FontWeight.BOLD, 20);
    private Rectangle bg = new Rectangle(250, 30);
    public MenuButton(String name){
        text = new Text(name);
        text.setFont(text.getFont().font(21));
        text.setFill(Color.WHITE);
    
        Rectangle bg = new Rectangle(250,30);
        bg.setOpacity(0.6);
        bg.setFill(Color.BLACK);
        bg.setEffect(new GaussianBlur(3.5));
    
        this.setAlignment(Pos.CENTER);
        setRotate(-0.5);
        getChildren().addAll(bg, text);
    
        this.setOnMouseEntered(event ->{
            sound.playButtonSound();
            bg.setTranslateX(10);
            text.setTranslateX(10);
            bg.setFill(Color.WHITE);
            text.setFill(Color.BLACK);
        });
        
        this.setOnMouseExited( event ->{
            bg.setTranslateX(0);
            text.setTranslateX(0);
            bg.setFill(Color.BLACK);
            text.setFill(Color.WHITE);
        });
    
        DropShadow drop = new DropShadow(50, Color.WHITE);
        drop.setInput(new Glow());
        
        setOnMousePressed(event -> setEffect(drop));
        setOnMousePressed(event -> setEffect(null));
    
        
    
        
    }
        
       
}