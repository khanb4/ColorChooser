package edu.fsc.color;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.converter.NumberStringConverter;

public class ColorController {
  @FXML private Slider redSlider, greenSlider, blueSlider;
  @FXML private TextField redField, greenField, blueField;
  @FXML private Rectangle previewRect;

  @FXML
  private void initialize() {
    // Bi-directional bindings
    NumberStringConverter nsc = new NumberStringConverter();
    Bindings.bindBidirectional(redField.textProperty(),   redSlider.valueProperty(),   nsc);
    Bindings.bindBidirectional(greenField.textProperty(), greenSlider.valueProperty(), nsc);
    Bindings.bindBidirectional(blueField.textProperty(),  blueSlider.valueProperty(),  nsc);

    // Clamp to 0..255 when typing
    clamp(redField, redSlider);
    clamp(greenField, greenSlider);
    clamp(blueField, blueSlider);

    // Bind the rectangle fill to current RGB
    previewRect.fillProperty().bind(
      Bindings.createObjectBinding(() ->
          Color.rgb((int) redSlider.getValue(),
                    (int) greenSlider.getValue(),
                    (int) blueSlider.getValue()),
        redSlider.valueProperty(),
        greenSlider.valueProperty(),
        blueSlider.valueProperty())
    );
  }

  private void clamp(TextField field, Slider slider) {
    field.textProperty().addListener((o, ov, nv) -> {
      try {
        double v = Double.parseDouble(nv);
        if (v < 0) v = 0;
        if (v > 255) v = 255;
        if (v != slider.getValue()) slider.setValue(v);
      } catch (NumberFormatException ignored) { /* allow transient edits */ }
    });
  }
}
