package com.jociel.marketplace;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    @FXML
    private Button botaoAcessar;

    @FXML
    private TextField email;

    @FXML
    private PasswordField senha;

    private String emailGuardado = "jociel@email.com";
    private String senhaGuardada = "123456";

    @FXML
    protected void aoAcessar(ActionEvent event) throws IOException {

        if( emailGuardado.equalsIgnoreCase(email.getText()) && senhaGuardada.equals(senha.getText())){
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("tela-inicial.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle("Tela Inicial");
            stage.setScene(scene);
            stage.show();
        } else {
            System.out.println("Email ou senha incorretos");
        }






    }
}
