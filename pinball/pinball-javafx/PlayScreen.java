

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

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import java.util.Optional;

/**
 * Write a description of JavaFX class PlayScreen here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PlayScreen extends BorderPane{
    
    private Text text;
    
    private static final Font PLAY_FONT = Font.font("Arial", FontWeight.BOLD,FontPosture.ITALIC, 80);
    StackPane root;
    private Rectangle bg;
    private VBox vbox;
    
    
    public PlayScreen(String text){
        this.root = new StackPane();
        this.root.setPrefSize(900, 600);
        
        this.text = new Text(text);
        this.text.setFont(PLAY_FONT);
        // this.text.setFill(Color.WHITE);
        
        
        VBox vbox = new VBox(10, this.text); // 10 px spacing
        vbox.setAlignment(Pos.CENTER); 
            
        this.root.getChildren().addAll(vbox);
            
        this.setCenter(root);
        
    }
    
    public Text getText(){
        return this.text;
    }
    
    
}
