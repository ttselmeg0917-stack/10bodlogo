package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Arrays;

public class Controller {

    @FXML
    private TextField intA;

    @FXML
    private Label intResult;

    @FXML
    void onButtonClick(ActionEvent event) {

    }

    @FXML
    void onCalculateClick(ActionEvent event) { 

        try {
            String[] input = intA.getText().trim().split("\\s+");

            long n = Long.parseLong(input[0]);
            long m = Long.parseLong(input[1]);
            long k = Long.parseLong(input[2]);

            StringBuilder sb = new StringBuilder();

            for (long i = n; i <= m; i++) {
                sb.append(i);
            }

            char[] digits = sb.toString().toCharArray();

            Arrays.sort(digits);

            // Буурахаар эрэмбэлэх
            for (int i = 0; i < digits.length / 2; i++) {
                char temp = digits[i];
                digits[i] = digits[digits.length - 1 - i];
                digits[digits.length - 1 - i] = temp;
            }

            if (k < 1 || k > digits.length) {
                intResult.setText("-1");
            } else {
                intResult.setText(String.valueOf(digits[(int) k - 1]));
            }

        } catch (Exception e) {
            intResult.setText("-1");
        }
    }
}