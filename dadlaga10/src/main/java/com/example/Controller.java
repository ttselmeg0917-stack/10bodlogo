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
    private Label intResult;

    @FXML
    void onButtonClick(ActionEvent event) {
        
    }

    @FXML
    void onCalculateClick(ActionEvent event) {

        String[] parts = intB.getText().trim().split("\\s+");

        int n = parts.length;
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(parts[i]);
        }

        for (int i = 0; i < n - 1; i += 2) {
            int temp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = temp;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(arr[i]);
            if (i < n - 1) sb.append(" ");
        }

        intResult.setText(sb.toString());
    }
}