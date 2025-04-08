package lk.ijse.sparepartssystem.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class SendMailPageController {

    @FXML
    private TextArea txtMessage;

    @FXML
    private TextField txtSubject;

    @FXML
    private TextField txtTo;

    // මෙය initialize() method එකට call කරලා email set කරන්න පුළුවන්
    private String customerEmail;

    public void setCustomerEmail(String email) {
        this.customerEmail = email;
        if (txtTo != null) {
            txtTo.setText(email);
        }
    }

    @FXML
    public void initialize() {
        if (customerEmail != null) {
            txtTo.setText(customerEmail);
        }
    }

    @FXML
    void btnSendOnAction(ActionEvent event) {
        String toMail = txtTo.getText();
        String subject = txtSubject.getText();
        String message = txtMessage.getText();

        if (toMail == null || toMail.isEmpty() || subject.isEmpty() || message.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter all data!").show();
            return;
        }

        String from = "pasindu24hh@gmail.com";
        String password = "nhgn ceqv uskc oang";

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });

        session.setDebug(true);

        try {
            Message mimeMessage = new MimeMessage(session);
            mimeMessage.setFrom(new InternetAddress(from));
            mimeMessage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toMail));
            mimeMessage.setSubject(subject);
            mimeMessage.setText(message);

            Transport.send(mimeMessage);
            new Alert(Alert.AlertType.INFORMATION, "Email sent successfully!").show();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Sending email failed!").show();
            e.printStackTrace();
        }
    }
}
