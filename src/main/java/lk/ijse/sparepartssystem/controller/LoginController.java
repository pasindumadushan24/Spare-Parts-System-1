package lk.ijse.sparepartssystem.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lk.ijse.sparepartssystem.dto.UserDTO;
import lk.ijse.sparepartssystem.model.UserModel;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;

public class LoginController {
    public TextField txtUsername;
    public PasswordField txtPassword;

    public void btnLoginOnAction(ActionEvent actionEvent) {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        try {
            UserDTO user = UserModel.searchUser(username, password);

            if (user != null) {
                // Login successful
                String role = user.getRole();
                String fxmlPath;

                if (role.equals("Owner")) {
                    fxmlPath = "/view/Dashboad.fxml";//OwnerDashboard
                } else {
                    fxmlPath = "/view/CashierDashboard.fxml";
                }

                URL resource = getClass().getResource(fxmlPath);
                if (resource == null) {
                    new Alert(Alert.AlertType.ERROR, "FXML file not found!").show();
                    return;
                }

                Parent root = FXMLLoader.load(resource);
                Stage stage = (Stage) txtUsername.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle(role + " Dashboard");
                stage.centerOnScreen();

            } else {
                // Login failed
                new Alert(Alert.AlertType.ERROR, "Invalid username or password").show();
            }

        } catch (SQLException | IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Login failed: " + e.getMessage()).show();
        }
    }


    public void btnGoToSignupOnAction(ActionEvent actionEvent) {
        try {
            URL resource = getClass().getResource("/view/SignUpPage.fxml");
            if (resource == null) {
                new Alert(Alert.AlertType.ERROR, "FXML file not found!").show();
                return;
            }

            Parent load = FXMLLoader.load(resource);
            Stage stage = (Stage) txtUsername.getScene().getWindow();
            stage.setScene(new Scene(load));
            stage.setTitle("Sign Up");
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
