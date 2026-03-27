import javafx.beans.binding.Bindings;
import javafx.beans.value.ChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class TipCalculatorController {

    @FXML private TextField billField;
    @FXML private Slider tipSlider;
    @FXML private Label tipLabel, tipAmountLabel, totalLabel;

    @FXML
    public void initialize() {
        // Update tip label whenever slider changes
        tipLabel.textProperty().bind(Bindings.format("%.0f%%", tipSlider.valueProperty()));

        // Listener for bill or tip change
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
}