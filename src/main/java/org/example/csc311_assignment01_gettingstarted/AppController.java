package org.example.csc311_assignment01_gettingstarted;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AppController {
    @FXML
    private Label welcomeText;

    @FXML
    private TextField number1;

    @FXML
    private TextField number2;
    // ToDo 01: add two text fields to the GUI so that the user can find the sum

    // ToDo 02: when the button is clicked show the output on the screen

    // ToDo 03: you should accept only the numeric values

    // ToDo 04: modify the CSS file to make the background of the application Lightblue and the button color red

    // ToDo 05: commit changes and push back to the same repo


    @FXML
    protected void onCalculateButtonClick() {
        try {
            int a = Integer.parseInt(number1.getText());
            int b = Integer.parseInt(number2.getText());
            int sum = a + b;
            welcomeText.setText("The sum of " + a + " and " + b + " is " + sum + ".");
        } catch (NumberFormatException e) {
            welcomeText.setText("Please only enter numbers.");
        }

    }
}