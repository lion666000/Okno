package com.example.ukol;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.Optional;

public class HelloController {
    @FXML
    private TextField textField;

    @FXML
    private ListView<String> listView;

    private String text;

    private void handleShowAlert() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Whoopsie");
        alert.setHeaderText("Something went wrong!");
        alert.setContentText("Good luck");
        alert.showAndWait();
    }

    private void handleShowTextWindow() {
        TextInputDialog dialog = new TextInputDialog("Výchozý text");
        dialog.setTitle("Zadani textu");
        dialog.setHeaderText("Zadani textu");
        dialog.setContentText("e");

        Optional<String> result = dialog.showAndWait();
        if (result.isPresent()) {
            text = result.get();
        }
    }

    @FXML
    protected void onAddButtonClick() {
        if (textField.getText().isEmpty()) {
            handleShowAlert();
        }
        else {
            listView.getItems().add(textField.getText());
        }
    }

    @FXML
    protected void onAlertButtonClick() {
        handleShowAlert();
    }

    @FXML
    protected void onTextButtonClick() {
        handleShowTextWindow();
        listView.getItems().add(text);
    }


}
