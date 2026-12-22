package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty()) {
            messageLabel.setText("Enter Username ❌");
            messageLabel.setTextFill(Color.RED);
        } else if (password.length() != 8) {
            messageLabel.setText("Password must be 8 characters ❌");
            messageLabel.setTextFill(Color.RED);
        } else {
            messageLabel.setText("Login Successful ✅");
            messageLabel.setTextFill(Color.GREEN);
        }
    }
}