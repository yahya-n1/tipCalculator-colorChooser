import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class ColorChooserController {

    @FXML private Slider redSlider, greenSlider, blueSlider;
    @FXML private TextField redField, greenField, blueField;
    @FXML private Rectangle colorRect;

    @FXML
    public void initialize() {
        // Bind sliders to text fields bidirectionally
        Bindings.bindBidirectional(redField.textProperty(), redSlider.valueProperty(), new javafx.util.converter.NumberStringConverter());
        Bindings.bindBidirectional(greenField.textProperty(), greenSlider.valueProperty(), new javafx.util.converter.NumberStringConverter());
        Bindings.bindBidirectional(blueField.textProperty(), blueSlider.valueProperty(), new javafx.util.converter.NumberStringConverter());

        // Update rectangle color whenever sliders change
        redSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());
        greenSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());
        blueSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());
    }

    private void updateColor() {
        colorRect.setFill(Color.rgb(
                (int) redSlider.getValue(),
                (int) greenSlider.getValue(),
                (int) blueSlider.getValue()
        ));
    }
}