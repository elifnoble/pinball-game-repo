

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
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

/**
 * Write a description of JavaFX class PlayTransition here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PlayTransition extends SeqTransition {
    private PlayScreen readyScreen;
    private PlayScreen threeScreen;
    private PlayScreen twoScreen;
    private PlayScreen oneScreen;
    private PlayScreen beginScreen;
    
    private BorderPane root;
    private Sound sound;
    // make final variables for pauses maybe?
    
    public PlayTransition(BorderPane root){
        super();
        this.root = root;
        
        this.readyScreen = new PlayScreen("Ready?");
        this.readyScreen.getText().setFill(Color.BLUE);
        this.readyScreen.getText().setStroke(Color.WHITE);
        this.readyScreen.setTranslateX(-600);
        this.readyScreen.setTranslateY(0); // middle of the screen
        this.readyScreen.setOpacity(0);
        root.setCenter(readyScreen);
        leftToMiddle();
        middleToLeft();
        
        this.threeScreen = new PlayScreen("3");
        this.threeScreen.getText().setFill(Color.GREEN);
        this.threeScreen.getText().setStroke(Color.WHITE);
        this.threeScreen.setTranslateX(0);
        this.threeScreen.setTranslateY(-600);
        this.threeScreen.setOpacity(0);
        topToMiddle();
        middleToTop();
        
        this.twoScreen = new PlayScreen("2");
        this.twoScreen.getText().setFill(Color.ORANGE);
        this.twoScreen.getText().setStroke(Color.WHITE);
        this.twoScreen.setTranslateX(600);
        this.twoScreen.setTranslateY(0);
        this.twoScreen.setOpacity(0);
        rightToMiddle();
        middleToRight();
        
        
        this.oneScreen = new PlayScreen("1");
        this.oneScreen.getText().setFill(Color.RED);
        this.oneScreen.getText().setStroke(Color.WHITE);
        this.oneScreen.setTranslateX(0);
        this.oneScreen.setTranslateY(600);
        this.oneScreen.setOpacity(0);
        bottomToMiddle();
        middleToBottom();
        
        
        this.beginScreen = new PlayScreen("Begin!");
        this.beginScreen.getText().setFill(Color.LIGHTGREEN);
        this.beginScreen.getText().setStroke(Color.WHITE);
        this.beginScreen.setTranslateX(0);
        this.beginScreen.setTranslateY(0);
        this.beginScreen.setOpacity(0);
        beginOnScreen();
        beginFadeOut();
        
        
    }
    
    private void leftToMiddle(){
        
        TranslateTransition tt = new TranslateTransition(Duration.seconds(0.2), readyScreen);
        tt.setToX(0);
                            
        FadeTransition ft = new FadeTransition(Duration.seconds(0.2), readyScreen);
        ft.setToValue(1); // make it fully visible
        
        sequentialTransition.getChildren().addAll(ft, tt);
    }
    
    private void middleToLeft(){
        PauseTransition pause = new PauseTransition(Duration.seconds(0.2));
         
        TranslateTransition resetTT = new TranslateTransition(Duration.seconds(0.2), readyScreen);
        resetTT.setToX(-600); // Return to original X position 

        FadeTransition resetFT = new FadeTransition(Duration.seconds(0.2), readyScreen);
        resetFT.setToValue(0); // Fade out to fully transparent
        
        resetFT.setOnFinished(event ->{
            root.setCenter(threeScreen);
        });
        
        sequentialTransition.getChildren().addAll(pause, resetTT, resetFT);
    }
    
    private void topToMiddle(){
        TranslateTransition tt = new TranslateTransition(Duration.seconds(0.2), threeScreen);
        tt.setToY(0); // middle
                            
        FadeTransition ft = new FadeTransition(Duration.seconds(0.2), threeScreen);
        ft.setToValue(1); // make it fully visible
        
        sequentialTransition.getChildren().addAll(ft, tt);
    }
    
    private void middleToTop(){
        PauseTransition pause = new PauseTransition(Duration.seconds(0.2));
        
        TranslateTransition resetTT = new TranslateTransition(Duration.seconds(0.2), threeScreen);
        resetTT.setToY(-400); // Return to original Y position 

        FadeTransition resetFT = new FadeTransition(Duration.seconds(0.2), threeScreen);
        resetFT.setToValue(0); // Fade out to fully transparent
        
        resetFT.setOnFinished(event ->{
            root.setCenter(twoScreen);
        });
        
        sequentialTransition.getChildren().addAll(pause, resetTT, resetFT);
        
    }
    
    private void rightToMiddle(){
        TranslateTransition tt = new TranslateTransition(Duration.seconds(0.2), twoScreen);
        tt.setToX(0); // middle
                            
        FadeTransition ft = new FadeTransition(Duration.seconds(0.2), twoScreen);
        ft.setToValue(1); // make it fully visible
        
        sequentialTransition.getChildren().addAll(ft, tt);
    }
    
    private void middleToRight(){
        PauseTransition pause = new PauseTransition(Duration.seconds(0.2));
        
        TranslateTransition resetTT = new TranslateTransition(Duration.seconds(0.2), twoScreen);
        resetTT.setToX(800); // Return to original X position 

        FadeTransition resetFT = new FadeTransition(Duration.seconds(0.2), twoScreen);
        resetFT.setToValue(0); // Fade out to fully transparent
        
        resetFT.setOnFinished(event ->{
            root.setCenter(oneScreen);
        });
        
        sequentialTransition.getChildren().addAll(pause, resetTT, resetFT);
        
    }
    
    private void bottomToMiddle(){
        TranslateTransition tt = new TranslateTransition(Duration.seconds(0.2), oneScreen);
        tt.setToY(0); // bring the description into view
        
        FadeTransition ft = new FadeTransition(Duration.seconds(0.2), oneScreen);
        ft.setToValue(1); // make it fully visible

        sequentialTransition.getChildren().addAll(ft, tt);
    }
    
    private void middleToBottom(){
        
        PauseTransition pause = new PauseTransition(Duration.seconds(0.2));
        
        TranslateTransition resetTT = new TranslateTransition(Duration.seconds(0.2), oneScreen);
        resetTT.setToY(610); // Return to original Y

        FadeTransition resetFT = new FadeTransition(Duration.seconds(0.2), oneScreen);
        resetFT.setToValue(0);
        
        resetFT.setOnFinished(event ->{
            root.setCenter(beginScreen);
        });
        
        sequentialTransition.getChildren().addAll(pause, resetTT, resetFT);
        
    }
    
    private void beginOnScreen(){
        
        FadeTransition ft = new FadeTransition(Duration.seconds(0.2), beginScreen);
        ft.setToValue(1); // make it fully visible
        
        sequentialTransition.getChildren().addAll(ft);
    }
    
    private void beginFadeOut(){
        PauseTransition pause = new PauseTransition(Duration.seconds(0.4));
        
        ScaleTransition st = new ScaleTransition(Duration.seconds(0.4), beginScreen);
        st.setToX(5);
        st.setToY(5);
                                                                    
        FadeTransition ft = new FadeTransition(Duration.seconds(0.6), beginScreen);
        ft.setToValue(0);
        
        sequentialTransition.getChildren().addAll(pause, st, ft);
        
    }
    
    
}
