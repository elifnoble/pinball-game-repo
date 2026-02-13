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
import javafx.animation.SequentialTransition;

/**
 * 
 * This class simply contains methods that allow transitions to take place when the game is 'loading' before starting.
 * 
 * 
 * @author Elif Noble
 * @version (a version number or a date)
 */
public class LoadingTransition extends SeqTransition {
    
    private LoadingScreen loadingScreen;
    private ProgressBar progressBar;
    public LoadingTransition(LoadingScreen loadingScreen){
        super();
        this.loadingScreen = loadingScreen;
        this.loadingScreen.setTranslateX(0);
        this.loadingScreen.setTranslateY(600);
        bottomToMiddle();
        middleToBottom();
    
        
    }
    
    private void bottomToMiddle(){
        TranslateTransition tt = new TranslateTransition(Duration.seconds(0.5), loadingScreen);
        tt.setToY(10); // bring the description into view

        FadeTransition ft = new FadeTransition(Duration.seconds(0.5), loadingScreen);
        ft.setToValue(1); // make it fully visible
        
        ft.setOnFinished(event ->{
            loadingScreen.run();
        });
        sequentialTransition.getChildren().addAll(ft, tt);
        
    }
    
    public void middleToBottom(){
        PauseTransition pause = new PauseTransition(Duration.seconds(4.5));
        
        TranslateTransition resetTT = new TranslateTransition(Duration.seconds(0.5), loadingScreen);
        resetTT.setToY(610); // Return to original Y position 

        FadeTransition resetFT = new FadeTransition(Duration.seconds(0.5), loadingScreen);
        resetFT.setToValue(0); // Fade out to fully transparent

        
        sequentialTransition.getChildren().addAll(pause, resetTT, resetFT);
        
        progressBar = loadingScreen.getProgressBar();
        progressBar.setProgress(0);
    }
    
    
    
    
    
}
