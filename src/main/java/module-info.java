module appli.accueil {
    requires javafx.controls;
    requires javafx.fxml;


    opens appli.accueil to javafx.fxml;
    exports appli.accueil;

    exports appli;
    opens appli to javafx.fxml;
    exports appli.admin;
    opens appli.admin to javafx.fxml;
}