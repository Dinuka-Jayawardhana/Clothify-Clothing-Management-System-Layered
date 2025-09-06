package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import util.EmailUtil;
import util.crudUtil;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class LoginFormController implements Initializable {

    private String generatedOtp;

    public TextField txtEmail;
    public PasswordField txtPassword;
    public TextField txtOTP;
    public PasswordField txtNewPassword;
    public PasswordField txtConfirmPassword;
    public AnchorPane loginPane;
    public AnchorPane forgotPasswordPane;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        forgotPasswordPane.setVisible(false);
        loginPane.setVisible(true);
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");
    }


    public void btnLoginOnAction(ActionEvent actionEvent) {
        String newEmail = txtEmail.getText();
        String newPassword = txtPassword.getText();

        if (newEmail.isEmpty() || newPassword.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all the fields!").show();
            return;
        }

        if (!isValidEmail(newEmail)) {
            new Alert(Alert.AlertType.ERROR, "Invalid email format!").show();
            return;
        }

        try {
            ResultSet resultSet = crudUtil.execute("SELECT * FROM accounts WHERE email = ?", newEmail);

            if (resultSet.next()) {
                String dbEmail = resultSet.getString("email");
                String dbPassword = resultSet.getString("password");

                if (newEmail.equals(dbEmail) && newPassword.equals(dbPassword)) {
                    String userId = resultSet.getString("user_id");
                    String name = resultSet.getString("name");
                    String role = resultSet.getString("role");

                    ((Stage) txtEmail.getScene().getWindow()).close();

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Login");
                    alert.setHeaderText(null);
                    alert.setContentText("Login successful!");
                    alert.showAndWait(); // Waits until OK is clicked

                    // Load new scene with controller access
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/order_management_form.fxml"));
                    Scene scene = new Scene(loader.load());

                    // Get controller and pass values
                    OrderFormController controller = loader.getController();
                    controller.setUserDetails(userId, name, role);

                    // Show the new stage
                    Stage stage = new Stage();
                    stage.setScene(scene);
                    stage.show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Invalid password!").show();
                }
            } else {
                new Alert(Alert.AlertType.ERROR, "Email not found!").show();
            }

        } catch (SQLException | IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Database error occurred!").show();
        }

    }

    public void btnChangePasswordOnAction(ActionEvent actionEvent) {
        String enteredOtp = txtOTP.getText().trim();
        String newPassword = txtNewPassword.getText().trim();
        String confirmPassword = txtConfirmPassword.getText().trim();
        String email = txtEmail.getText().trim();

        if (enteredOtp.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all fields.").show();
            return;
        }

        if (!enteredOtp.equals(generatedOtp)) {
            new Alert(Alert.AlertType.ERROR, "Invalid OTP.").show();
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            new Alert(Alert.AlertType.ERROR, "Passwords do not match.").show();
            return;
        }

        try {
            boolean isUpdated = crudUtil.execute(
                    "UPDATE accounts SET password = ? WHERE email = ?",
                    newPassword,
                    email
            );

            if (isUpdated) {
                new Alert(Alert.AlertType.INFORMATION, "Password updated successfully!").show();
                forgotPasswordPane.setVisible(false);
                loginPane.setVisible(true);
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update password.").show();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "An error occurred while updating password.").show();
        }
    }

    public void btnBackOnAction(ActionEvent actionEvent) {
        loginPane.setVisible(true);
        forgotPasswordPane.setVisible(false);
    }

    public void linkFogotPassword(ActionEvent actionEvent) {
        String email = txtEmail.getText();

        if (email.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter your email!").show();
            return;
        }

        generatedOtp = String.format("%06d", (int) (Math.random() * 1000000));

        boolean sent = EmailUtil.sendOtpEmail(email, generatedOtp);
        if (sent) {
            new Alert(Alert.AlertType.INFORMATION, "OTP sent to " + email).show();
            System.out.println("OTP sent to email: " + generatedOtp);

            loginPane.setVisible(false);
            forgotPasswordPane.setVisible(true);
        } else {
            new Alert(Alert.AlertType.ERROR, "Failed to send OTP. Please try again later.").show();
        }
    }


}
