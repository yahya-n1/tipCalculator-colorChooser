import javafx.beans.binding.Bindings;
import javafx.beans.value.ChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.converter.NumberStringConverter;

public class MainWindowController {

    // Tip Calculator UI
    @FXML private Slider tipSlider;
    @FXML private TextField billField;
    @FXML private Label tipLabel, tipAmountLabel, totalLabel;

    // Color Chooser UI
    @FXML private Slider redSlider, greenSlider, blueSlider;
    @FXML private TextField redField, greenField, blueField;
    @FXML private Rectangle colorRect;

    @FXML
    public void initialize() {
        setupTipCalculator();
        setupColorChooser();
    }

    // --- TIP CALCULATOR METHODS ---
    private void setupTipCalculator() {
        // Bind tip label to slider
        tipLabel.textProperty().bind(Bindings.format("%.0f%%", tipSlider.valueProperty()));

        // Recalculate tip when bill or slider changes
        ChangeListener<Number> recalc = (obs, oldVal, newVal) -> calculateTip();
        tipSlider.valueProperty().addListener(recalc);
        billField.textProperty().addListener((obs, oldText, newText) -> calculateTip());
    }

    private void calculateTip() {
        try {
            double bill = Double.parseDouble(billField.getText());
            double tip = bill * tipSlider.getValue() / 100.0;
            tipAmountLabel.setText(String.format("$%.2f", tip));
            totalLabel.setText(String.format("$%.2f", bill + tip));
        } catch (NumberFormatException e) {
            tipAmountLabel.setText("$0.00");
            totalLabel.setText("$0.00");
        }
    }

    // --- COLOR CHOOSER METHODS ---
    private void setupColorChooser() {
        // Bind sliders and text fields bidirectionally
        Bindings.bindBidirectional(redField.textProperty(), redSlider.valueProperty(), new NumberStringConverter());
        Bindings.bindBidirectional(greenField.textProperty(), greenSlider.valueProperty(), new NumberStringConverter());
        Bindings.bindBidirectional(blueField.textProperty(), blueSlider.valueProperty(), new NumberStringConverter());

        // Update rectangle color when sliders change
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