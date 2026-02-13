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
 * Write a description of JavaFX class GameOverScreen here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameOverScreen extends BorderPane{
    Sound sound = new Sound();
    private static final Font GAME_OVER_FONT = Font.font("Arial", FontWeight.BOLD,FontPosture.ITALIC, 90);
    private static final Font FONT =  Font.font("Arial", FontWeight.BOLD,40);
    StackPane stackPane = new StackPane();

    MenuButton playAgainButton = new MenuButton("Play again");
    MenuButton homeButton = new MenuButton("Home");

    private StackPane root;
    private Rectangle bg;

    private HBox hbox;
    HBox textContainer = new HBox(10);
    String gameOverText = "GAME OVER";
    private Text[] letters;
    private VBox vbox;

    private MenuItem aboutItm;


    // Constructor updated to remove menuItm2 (Pause)
    public GameOverScreen(BorderPane borderPane, Node oldScreen, MenuItem menuItm1, MenuItem menuItm3, int score){
            // this.aboutItm = aboutItm; // This was commented out originally
            // this.aboutItm.setDisable(true); // This was commented out originally
            this.root = new StackPane();
            this.root.setPrefSize(900, 650);

            Text highestScoreText = new Text("Your score: " + Integer.toString(score) + "  Highest score: " + StartScreen.getHighScore());
            highestScoreText.setFont(FONT);
            highestScoreText.setFill(Color.WHITE);

            this.textContainer.setAlignment(Pos.CENTER);

            this.letters = new Text[gameOverText.length()]; // create an array containing the letters of the text

            for (int i= 0; i< gameOverText.length(); i++){
                Text letter = new Text(gameOverText.charAt(i) +"" ); // take the character from that index and convert it to a String
                letter.setFont(GAME_OVER_FONT);
                letter.setFill(Color.MAGENTA);
                letter.setStroke(Color.BLUE);
                letter.setOpacity(0);

                letters[i] = letter; // add the letters into the array
                textContainer.getChildren().addAll(letter);
            }

            MenuButton homeButton = new MenuButton("BACK TO HOME");
            homeButton.setOnMouseClicked(event ->{
                sound.playButtonSound();
                borderPane.setCenter(oldScreen);
                menuItm1.setDisable(false); // Enable Play
                // menuItm2.setDisable(false); // Removed Pause re-enabling
                menuItm3.setDisable(false); // Enable About
            });


            this.hbox= new HBox(20,homeButton);
            this.hbox.setAlignment(Pos.CENTER);

            this.vbox = new VBox(40,textContainer, highestScoreText, hbox);
            this.vbox.setAlignment(Pos.CENTER);


            this.root.getChildren().addAll(vbox);

            this.setCenter(root);
    }

    public Text[] getLetters(){
        return letters;
    }
}