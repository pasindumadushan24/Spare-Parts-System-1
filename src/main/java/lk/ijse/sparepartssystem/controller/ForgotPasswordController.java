package lk.ijse.sparepartssystem.controller;



import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
        import javafx.stage.Stage;
import lk.ijse.sparepartssystem.model.UserModel;

import java.io.IOException;
import java.sql.SQLException;

public class ForgotPasswordController {
    public TextField txtUsername;
    public PasswordField txtNewPassword;

    public void btnResetPasswordOnAction(ActionEvent event) {
        String username = txtUsername.getText();
        String newPassword = txtNewPassword.getText();

        try {
            boolean isUpdated = UserModel.resetPassword(username, newPassword);
            if (isUpdated) {
                new Alert(Alert.AlertType.INFORMATION, "Password updated successfully!").show();
                Parent root = FXMLLoader.load(getClass().getResource("/view/Dashboad.fxml"));
                Stage stage = (Stage) txtUsername.getScene().getWindow();
                stage.setScene(new Scene(root));
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update password.").show();
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error occurred while resetting password.").show();
        }
    }

    public void btnBackToLoginOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/LoginPage.fxml"));
        Stage stage = (Stage) txtUsername.getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}
