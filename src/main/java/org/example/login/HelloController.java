package org.example.login;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.List;

public class HelloController {
    @FXML
    private TextField usuario;
    @FXML
    private PasswordField senha;

    @FXML
    protected void botaoDeTroca() throws IOException {
        HelloApplication.switchScene("Cadastro.fxml");
    }


    @FXML
    protected void onLoginButtonClick() {
        String nomeDigitado = usuario.getText();

        SenacDAO usuarioDao = new SenacDAO();
        List<String> resultado = usuarioDao.lerUsuario(nomeDigitado);

        if (!resultado.isEmpty()) {
            String[] partes = resultado.get(0).split(" - ");
            String user = partes[0];
            String pass = partes[1];

            String senhaDigitada = senha.getText();
            if(senhaDigitada.equals(pass)){
                IO.println("Login realizado com sucesso!");
            }
            else {
                IO.println("Senha incorreta!");
            }
        } else {
            IO.println("Usuário não cadastrado.");
        }
    }

}



