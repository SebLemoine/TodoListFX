package appli.accueil;

import appli.StartApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField emailField;

    @FXML
    private Label labelErreur;

    @FXML
    private PasswordField mdpField;

    @FXML
    void connexion(ActionEvent event) {
        String email = emailField.getText();
        String mdp = mdpField.getText();

        System.out.println("email: " + email);
        System.out.println("mdp: " + mdp);

        if (email.isEmpty() || mdp.isEmpty()) {
            labelErreur.setText("Tous les champs sont obligatoires");

        }else if(email.equals("s.lemoine@lyceerobertschuman.com") && mdp.equals("Azerty1234")) {
            labelErreur.setText("Vous êtes connecté !");

        }else{
            labelErreur.setText("Les informations founis ne permettent pas de vous authentifier");
        }
    }

    @FXML
    void inscription(ActionEvent event) throws IOException {
        StartApplication.changeScene("accueil/Inscription");
    }

    @FXML
    void mdpOublie(ActionEvent event) {

    }

}
