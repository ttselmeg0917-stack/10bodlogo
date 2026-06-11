package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class PrimaryController {

    @FXML
    private TextField intA;   

    @FXML
    private TextField intB;   

    @FXML
    private TextField intMax; 

    @FXML
    void calculate() {

        int n = Integer.parseInt(intA.getText());

        String[] arr = intB.getText().split("\\s+");

        int count = 0;

        for (int i = 1; i < n; i++) {
            int prev = Integer.parseInt(arr[i - 1]);
            int current = Integer.parseInt(arr[i]);

            if (current > prev) {
                count++;
            }
        }

        intMax.setText(String.valueOf(count));
    }
}