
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

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

/**
 * Write a description of JavaFX class Sound here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Sound extends Parent{
    
    private String hitButton = "hit-sound.mp3";
    
    
    private String loadingScreen = "startup.mp3";
    
    private String countdown = "short-beep-countdown-1.mp3";
    
    private String gameOver = "game-over-sound.mp3";
    
    private String spring = "spring.mp3";
    
    private String bumper = "bumper.mp3";
    
    private String flipper = "flipper.mp3";
    
    private String lostBall = "drop.mp3";
    
   public Sound(){
        
    }
    
    public void playButtonSound(){
        Media sound = new Media(new File(hitButton).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(sound);

        // Play the sound
        mediaPlayer.play();
    }
    
    public void playLoadingSound(){
        Media sound = new Media(new File(loadingScreen).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        mediaPlayer.play();
        
        
    }
    
    public void playStartSound(){
        Media sound = new Media(new File(countdown).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        mediaPlayer.play();
        
    }
    
    public void playGameOverSound(){
        Media sound = new Media( new File(gameOver).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        mediaPlayer.play();
        
    }
    
    public void playSpringSound(){
        Media sound = new Media( new File(spring).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        mediaPlayer.play();
        
    }
    
    public void playBumperSound(){
        Media sound = new Media( new File(bumper).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        mediaPlayer.play();
        
    }
    
    public void playFlipperSound(){
        Media sound = new Media( new File(flipper).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        mediaPlayer.play();
        
    }
    
    public void playLostBallSound(){
        Media sound = new Media( new File(lostBall).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        mediaPlayer.play();
        
    }
}