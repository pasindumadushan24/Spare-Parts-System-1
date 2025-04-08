package lk.ijse.sparepartssystem.controller;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
        import javafx.scene.control.*;
        import javafx.stage.Stage;

import lk.ijse.sparepartssystem.dto.UserDTO;
import lk.ijse.sparepartssystem.model.UserModel;


import java.io.IOException;
import java.sql.SQLException;

public class SignUpController {
    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private ComboBox<String> cmbRole;

    @FXML
    public void initialize() {
        cmbRole.getItems().addAll("Owner", "Cashier");
    }

    public void btnSignupOnAction(ActionEvent event) throws IOException {
        UserDTO user = new UserDTO(txtUsername.getText(), txtPassword.getText(), cmbRole.getValue());
        try {
            if (UserModel.saveUser(user)) {
                new Alert(Alert.AlertType.INFORMATION, "User Registered Successfully").show();
                Parent root = FXMLLoader.load(getClass().getResource("/view/LoginPage.fxml"));
                Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.centerOnScreen();
                stage.show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Registration Failed").show();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void btnBackToLoginOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/LoginPage.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("Login Page");
    }



}
