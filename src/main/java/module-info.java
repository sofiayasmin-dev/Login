module org.example.login {
    requires javafx.controls;
    requires javafx.fxml;
    requires atlantafx.base;

    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires jbcrypt;

    opens org.example.login to javafx.fxml;
    exports org.example.login;
}