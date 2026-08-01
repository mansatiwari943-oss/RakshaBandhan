import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class RakshaBandhanVideo extends Application {
    private static final String SISTER_NAME = "Kritika";

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Text title = createText("🌟 Happy Raksha Bandhan, " + SISTER_NAME + "! 🌟", 40, Color.HOTPINK);
        Text line1 = createText("Dear " + SISTER_NAME + ",", 28, Color.WHITE);
        Text line2 = createText("On this special day, I promise to always protect you,", 24, Color.LIGHTYELLOW);
        Text line3 = createText("support your dreams, and keep you smiling.", 24, Color.LIGHTYELLOW);
        Text line4 = createText("Your love and laughter make every day brighter.", 24, Color.LIGHTYELLOW);
        Text sign = createText("With love, Your Brother/Bhai", 26, Color.LIGHTGREEN);
        Text emoji = createText("💖💫✨", 36, Color.CORNFLOWERBLUE);

        VBox root = new VBox(20, title, line1, line2, line3, line4, sign, emoji);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #1e3c72, #2a5298);"
            + "-fx-padding: 40;");

        Scene scene = new Scene(root, 900, 550);
        stage.setScene(scene);
        stage.setTitle("Raksha Bandhan Greeting");
        stage.show();

        animateText(title, line1, line2, line3, line4, sign, emoji);
    }

    private Text createText(String content, int size, Color color) {
        Text text = new Text(content);
        text.setFill(color);
        text.setFont(Font.font("Verdana", size));
        text.setOpacity(0);
        return text;
    }

    private void animateText(Text... texts) {
        SequentialTransition sequence = new SequentialTransition();
        for (Text text : texts) {
            FadeTransition fadeIn = new FadeTransition(Duration.seconds(1.2), text);
            fadeIn.setFromValue(0);
            fadeIn.setToValue(1);

            PauseTransition pause = new PauseTransition(Duration.seconds(1.2));
            sequence.getChildren().addAll(fadeIn, pause);
        }
        sequence.play();
    }
}