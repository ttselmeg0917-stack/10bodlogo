package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class PrimaryController {

    @FXML
    private TextField intA;

    @FXML
    private TextField intResult;

    @FXML
    void onCalculateClick() {
        try {
            String[] input = intA.getText().trim().split("\\s+");

            long n = Long.parseLong(input[0]);
            long m = Long.parseLong(input[1]);
            long k = Long.parseLong(input[2]);

            if (n > m || k <= 0) {
                intResult.setText("-1");
                return;
            }

            long[] freq = new long[10];

            for (long i = n; i <= m; i++) {
                long num = i;
                while (num > 0) {
                    freq[(int)(num % 10)]++;
                    num /= 10;
                }
            }

            long count = 0;
            for (int d = 9; d >= 0; d--) {
                count += freq[d];
                if (count >= k) {
                    intResult.setText(String.valueOf(d));
                    return;
                }
            }

            intResult.setText("-1");

        } catch (Exception e) {
            intResult.setText("-1");
        }
    }
}