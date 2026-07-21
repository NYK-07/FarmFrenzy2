module org.example.game {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;


    opens org.example.game to javafx.fxml;
    exports org.example.game;
    exports org.example.game.View;
    opens org.example.game.View to javafx.fxml;
}