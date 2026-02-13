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
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.util.Scanner;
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
 * This class contains methods that show everything you see on the start screen
 *
 * @author Elif Noble (with integration modifications)
 * @version (a version number or a date)
 */
public class StartScreen extends Application {
    private static final Font FONT = Font.font("", FontWeight.BOLD, 24); // add more !!
    private static final Font PINBALL_FONT = Font.font("Arial", FontWeight.BOLD, FontPosture.ITALIC, 40); // customise !!!
    private static final Font BOTTOM_FONT = Font.font("", FontWeight.BOLD, 30);
    
    private static final String HIGHSCORE_FILE = "highscore.txt";
    private static int highScore = 0;
    
    private static MediaPlayer backgroundMusicPlayer;

    private int currentItem = 0;
    private int messages;
    private ScheduledExecutorService bgThread = Executors.newSingleThreadScheduledExecutor();

    private static Stage parentStage;

    Sphere sphere = new Sphere(60);
    private static final Font ABOUT_FONT = Font.font("Arial", FontPosture.ITALIC, 20);

    // --- Instance Variables for shared access ---
    private Sound sound = new Sound();
    private LoadingScreen loadingScreen = new LoadingScreen();
    private PinballGame[] currentGame = {null};
    private BorderPane root; // Main layout reference
    // -------------------------------------------

    private Parent createContent() {
        // Use the instance variable root
        this.root = new BorderPane();

        root.setStyle("-fx-background-color: black;");
        MenuBar menuBar = new MenuBar();
        root.setTop(menuBar);

        Menu file = new Menu("File");
        Menu help = new Menu("Help");

        MenuItem quitItm = new MenuItem("Quit");
        quitItm.setOnAction(event -> {
            sound.playButtonSound();

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Exit Confirmation");
            alert.setHeaderText("Are you sure you want to quit?");
            alert.setContentText("Click OK to quit, or Cancel to stay.");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                // Ensure clean shutdown
                shutdownThreadsAndLoops();
                if (parentStage != null) {
                     parentStage.close();
                }
            } else {
                sound.playButtonSound();
            }
        });

        // Node pauseNode = pauseScreen.getRoot(); // Removed pause node
        // pauseNode.setVisible(false); // Removed pause node

        // Removed Pause MenuItem and its logic

    
        // --- About Popup Setup ---
        Text text1 = new Text("Welcome to our version of Pinball! ");
        text1.setFont(ABOUT_FONT);
        Text text2 = new Text("This game was developed by");
        Text text3 = new Text("Emmanuel Ankomah, \n Oguzhan Cagirir, \n Elif Noble, \n and Vishal Thakwani.");
        Text text4 = new Text("We hope you enjoy our game :)");
        Text text5 = new Text("Click anywhere in this box to close this information");
        text2.setFont(ABOUT_FONT);
        text3.setFont(ABOUT_FONT);
        text4.setFont(ABOUT_FONT);
        text5.setFont(ABOUT_FONT);

        Rectangle aboutBox = new Rectangle(500, 250);
        aboutBox.setOpacity(0.6);
        aboutBox.setFill(Color.GREY);
        aboutBox.setEffect(new GaussianBlur(3.5));
        aboutBox.setRotate(-0.5);

        DropShadow drop = new DropShadow(20, 20, 15, Color.WHITE);
        aboutBox.setEffect(drop);

        VBox textContainer = new VBox(5);
        textContainer.setAlignment(Pos.CENTER);
        textContainer.getChildren().addAll(text1, text2, text3, text4, text5);
        StackPane aboutStackPane = new StackPane(); // Renamed to avoid confusion
        aboutStackPane.getChildren().addAll(aboutBox, textContainer);
        aboutStackPane.setTranslateX(200);
        aboutStackPane.setTranslateY(610); // Start off-screen below
        aboutStackPane.setOpacity(0); // invisible initially
        // -------------------------

        MenuItem aboutItm = new MenuItem("About");
        aboutItm.setOnAction(event -> {
            sound.playButtonSound();
            // No need for Popup class, just animate the StackPane

            TranslateTransition tt = new TranslateTransition(Duration.seconds(0.5), aboutStackPane);
            tt.setToY(315); // bring the description into view

            FadeTransition ft = new FadeTransition(Duration.seconds(0.5), aboutStackPane);
            ft.setToValue(1); // make it fully visible

            // Play animations (using ParallelTransition for simultaneous effect)
            ParallelTransition showAbout = new ParallelTransition(tt, ft);
            showAbout.play();

            aboutStackPane.setOnMouseClicked(evnt -> {
                sound.playButtonSound();
                TranslateTransition tt2 = new TranslateTransition(Duration.seconds(0.5), aboutStackPane);
                tt2.setToY(700); // Move back off-screen

                FadeTransition ft2 = new FadeTransition(Duration.seconds(0.5), aboutStackPane);
                ft2.setToValue(0); // Fade out

                ParallelTransition hideAbout = new ParallelTransition(tt2, ft2);
                hideAbout.play();
            });
        });

        MenuItem playItm = new MenuItem("Play");
        playItm.setOnAction(event -> {
            playItm.setDisable(true); // Disable play while loading/playing
            aboutItm.setDisable(true);
            sound.playButtonSound();
            sound.playLoadingSound();

            Node oldStartScreenNode = root.getCenter(); // Capture the node to potentially return to

            root.setCenter(loadingScreen); // Show loading screen
            LoadingTransition transition1 = new LoadingTransition(loadingScreen);
            transition1.play();
            transition1.setOnFinished(evt -> { // When loading finishes...
                new Thread(() -> sound.playStartSound()).start(); // Play start sound async
                PlayTransition transition2 = new PlayTransition(root); // Start countdown
                transition2.play();
                transition2.setOnFinished(evt1 -> { // When countdown finishes...
                    // *** INTEGRATION POINT: Start the Actual Game ***
                    PinballGame pinballGame = new PinballGame(root, sound, oldStartScreenNode);
                    currentGame[0] = pinballGame; // Store the reference
                    root.setCenter(pinballGame); // Set game as the main view
                    pinballGame.startGameLoop(); // Start the game's internal loop
                    // pauseItm.setDisable(false); // Removed pause item enabling
                    // Play button remains disabled until game is over or returned to home
                    // *** END INTEGRATION POINT ***
                });
            });
        });
        
        file.getItems().addAll(playItm, quitItm);

        Menu soundMenu = new Menu("Sound");

        Slider volumeSlider = new Slider(0, 100, 50);
        volumeSlider.setShowTickMarks(false);
        volumeSlider.setShowTickLabels(false);
        volumeSlider.setPrefWidth(100); // Give it some width

        // Binding slider to music, if loaded!
        if (backgroundMusicPlayer != null) {
            backgroundMusicPlayer.volumeProperty().bind(
                volumeSlider.valueProperty().divide(100.0)
            );
            backgroundMusicPlayer.play();
        } else {
            volumeSlider.setDisable(true);
        }
        
        CustomMenuItem customMenuItm = new CustomMenuItem();
        customMenuItm.setContent(volumeSlider);
        customMenuItm.setHideOnClick(false); // Keep menu open when slider is used

        soundMenu.getItems().add(customMenuItm); // Add slider first

        help.getItems().addAll(aboutItm, soundMenu); // Add About and Sound Menu


        menuBar.getMenus().addAll(file, help);

        // --- Setup Initial Start Screen View ---

        ContentFrame frame1 = new ContentFrame(createLeftContent());
        ContentFrame frame2 = new ContentFrame(createMiddleContent());
        ContentFrame frame3 = new ContentFrame(createRightContent());

        Node bottomContent = createBottomContent();
        StackPane bottomStackPane = new StackPane(bottomContent); // Simpler setup
        bottomStackPane.setTranslateX(119);
        bottomStackPane.setTranslateY(59);

        // Main layout for start screen elements
        BorderPane startScreenLayout = new BorderPane();
        HBox topFrames = new HBox(20, frame1, frame2, frame3);
        topFrames.setTranslateX(120);
        topFrames.setTranslateY(50);
        topFrames.setAlignment(Pos.CENTER);

        startScreenLayout.setCenter(topFrames); // Frames in the center area
        startScreenLayout.setBottom(bottomStackPane); // "Ready to play?" at the bottom
        BorderPane.setAlignment(bottomStackPane, Pos.CENTER);
        BorderPane.setMargin(bottomStackPane, new Insets(0, 0, 50, 0)); // Add some bottom margin

        // Create a container Pane to hold elements that might overlay (like about)
        // Add background, start screen layout, and overlay panes
        Pane mainPane = new Pane( startScreenLayout, aboutStackPane); // Removed pauseNode
        // Ensure overlays are drawn last (on top)
        aboutStackPane.toFront();
        // pauseNode.toFront(); // Removed pause node

        root.setCenter(mainPane); // Set this pane containing everything as the initial center

        return root; // Return the main BorderPane
    }


    private Node createLeftContent(){
        final Text inbox = new Text("");
        String[] texts = { "Use left and right arrow keys\n \t to move the ball\t", "Press space to launch the ball", "You get 3 balls per game"};


        inbox.setFill(Color.WHITE); // set text colour to white

        // schedule a fixed rate to run this node after a two second delay and every five seconds
        bgThread.scheduleAtFixedRate(() -> {
            Platform.runLater( () ->{
                TranslateTransition tt = new TranslateTransition(Duration.seconds(0.5), inbox); // move the object over 0.5 seconds
                tt.setToY(150); // end y coordinate

                FadeTransition ft = new FadeTransition(Duration.seconds(0.5), inbox); // as it goes down, it fades
                ft.setToValue(0); // end value of the animation is 0 and changes the opacity

                ParallelTransition pt = new ParallelTransition(tt, ft); // create a parallel transition as we want both of those animations to happen simultaneously
                // set a callback that will be called when the parallel transition ends
                pt.setOnFinished(e ->{
                    inbox.setTranslateY(-150);
                    // inbox.setText("You have " + ++messages + " new message(-s)");
                    inbox.setText(texts[messages++ % texts.length]);
                    TranslateTransition tt2 = new TranslateTransition(Duration.seconds(0.5), inbox);
                    tt2.setToY(0);

                    FadeTransition ft2 = new FadeTransition(Duration.seconds(0.5), inbox);
                    ft2.setToValue(1);

                    ParallelTransition pt2 = new ParallelTransition(tt2, ft2);
                    pt2.play();

                });

                pt.play();
            });
        }, 2, 5, TimeUnit.SECONDS);

        return inbox;
    }


    private Node createMiddleContent() {
        String title = "PINBALL";
        HBox letters = new HBox(0);
        letters.setAlignment(Pos.CENTER);
        for (int i = 0; i < title.length(); i++) {
            Text letter = new Text(title.charAt(i) + "");
            letter.setFont(PINBALL_FONT);
            letter.setFill(Color.WHITE);
            letters.getChildren().add(letter); // Corrected from addAll

            TranslateTransition tt = new TranslateTransition(Duration.seconds(2), letter);
            tt.setDelay(Duration.millis(i * 50));
            tt.setToY(-25); // Slightly above center
            tt.setAutoReverse(true);
            tt.setCycleCount(TranslateTransition.INDEFINITE);
            tt.play();
        }
        return letters;
    }


    private Node createRightContent() {
        PhongMaterial material = new PhongMaterial();
        material.setSpecularColor(Color.BLACK);
        material.setDiffuseMap(new Image("download.png")); // yet to change the image
        sphere.setMaterial(material);

        Timeline timeline = new Timeline(
        new KeyFrame(Duration.seconds(0), e -> material.setDiffuseColor(Color.RED)),
        new KeyFrame(Duration.seconds(1), e -> material.setDiffuseColor(Color.BLUE)),
        new KeyFrame(Duration.seconds(2), e -> material.setDiffuseColor(Color.GREEN)),
        new KeyFrame(Duration.seconds(4), e -> material.setDiffuseColor(Color.YELLOW))

        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        sphere.setRotationAxis(Rotate.Y_AXIS);
        RotateTransition rotateTransition = new RotateTransition(Duration.seconds(5), sphere);
        rotateTransition.setCycleCount(RotateTransition.INDEFINITE);
        rotateTransition.setInterpolator(Interpolator.LINEAR);
        rotateTransition.setByAngle(360);

        rotateTransition.play();


        return sphere;
    }


    private Node createBottomContent() {
        String title = "Ready to play?";
        HBox letters = new HBox(0);
        letters.setAlignment(Pos.CENTER);
        for (int i = 0; i < title.length(); i++) {
            Text letter = new Text(title.charAt(i) + "");
            letter.setFont(BOTTOM_FONT);
            letter.setFill(Color.WHITE);
            letter.setOpacity(0);
            letters.getChildren().add(letter); // Corrected

            FadeTransition ft = new FadeTransition(Duration.seconds(2), letter);
            ft.setDelay(Duration.millis(i * 50));
            ft.setToValue(1);
            ft.setAutoReverse(true);
            ft.setCycleCount(TranslateTransition.INDEFINITE);
            ft.play();
        }
        return letters;
    }

    // Helper method for clean shutdown
    private void shutdownThreadsAndLoops() {
        if (bgThread != null && !bgThread.isShutdown()) {
            bgThread.shutdownNow();
        }
        if (currentGame[0] != null) {
            currentGame[0].stopGameLoop(); // Ensure game loop is stopped
        }
        if (backgroundMusicPlayer != null) {
            backgroundMusicPlayer.stop();
        }
    }


    @Override
    public void start(Stage primaryStage) throws Exception {
        loadHighScore();
        
        initBackgroundMusic();
        
        StartScreen.parentStage = primaryStage; // Assign the stage

        // Create the main content structure
        Parent content = createContent(); // This sets up the instance variable 'root'

        Scene mainScene = new Scene(content, 900, 650); // Use the Parent returned by createContent

        mainScene.setOnKeyPressed(e -> {
            if (currentGame[0] != null && root.getCenter() == currentGame[0]) {
                currentGame[0].handleKeyPress(e.getCode());
            }
        });

        mainScene.setOnKeyReleased(e -> {
            if (currentGame[0] != null && root.getCenter() == currentGame[0]) {
                currentGame[0].handleKeyRelease(e.getCode());
            }
        });

        primaryStage.setResizable(false); // Set to false now window size is known
        primaryStage.setTitle("Pinball");
        primaryStage.setOnCloseRequest(event -> {
            // Trigger clean shutdown on window close attempt
            shutdownThreadsAndLoops();
            // Note: Platform.exit() might be needed for full cleanup if threads hang
        });

        primaryStage.setScene(mainScene); // Use the scene with handlers attached
        primaryStage.show();
    }
    
    // Add this method to load the high score
    private static void loadHighScore() {
        try {
            File file = new File(HIGHSCORE_FILE);
            if (file.exists()) {
                Scanner scanner = new Scanner(file);
                if (scanner.hasNextInt()) {
                    highScore = scanner.nextInt();
                }
                scanner.close();
            }
        } catch (FileNotFoundException e) {
            System.err.println("High score file not found (will create on save).");
        } catch (Exception e) {
            System.err.println("Error loading high score: " + e.getMessage());
            // Optionally reset high score if file is corrupt
            // highScore = 0;
        }
    }

    // Add this method to save the high score (if needed)
    public static void saveHighScoreIfBeaten(int currentScore) {
        if (currentScore > highScore) {
            highScore = currentScore;
            try {
                PrintWriter writer = new PrintWriter(HIGHSCORE_FILE);
                writer.println(highScore);
                writer.close();
                System.out.println("Saved new high score: " + highScore); // For debugging
            } catch (FileNotFoundException e) {
                System.err.println("Error saving high score: " + e.getMessage());
            }
        }
    }

    // Add this getter
    public static int getHighScore() {
        return highScore;
    }
    
    private void initBackgroundMusic() {
        try {
            File musicFile = new File("music.mp3");
            if (!musicFile.exists()) {
                System.err.println("Background music file not found: music.mp3");
                return;
            }
            Media backgroundMusic = new Media(musicFile.toURI().toString());
            backgroundMusicPlayer = new MediaPlayer(backgroundMusic);
            backgroundMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE); // Loop!
            // Don't play() here yet, wait for slider binding
        } catch (Exception e) {
            System.err.println("Error loading background music: " + e.getMessage());
            backgroundMusicPlayer = null; // Ensure it's null if loading failed
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

} // End of StartScreen class