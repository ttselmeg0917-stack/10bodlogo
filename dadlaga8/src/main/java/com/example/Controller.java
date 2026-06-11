package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField intA;

    @FXML
    private TextField intB;

    @FXML
    private Label intMax;

    @FXML
    void onButtonClick(ActionEvent event) {

    }

    @FXML
    void onCalculateClick(ActionEvent event) {

        int n = Integer.parseInt(intA.getText());

        String[] numbers = intB.getText().split("\\s+");

        int count = 0;

        for (int i = 1; i < n; i++) {
            int prev = Integer.parseInt(numbers[i - 1]);
            int current = Integer.parseInt(numbers[i]);

            if (current > prev) {
                count++;
            }
        }

        intMax.setText(String.valueOf(count));
    }
}