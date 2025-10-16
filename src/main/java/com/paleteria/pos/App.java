package com.paleteria.pos;

import com.paleteria.pos.db.Db;
import com.paleteria.pos.ui.Router;
import com.paleteria.pos.ui.views.CorteDelDiaView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        Db.init();

        Router router = new Router();
        router.register("corte", () -> new CorteDelDiaView().getNode());
        router.go("corte");

        stage.setTitle("POS Paletería — Principal");
        stage.setScene(new Scene(router.getRoot(), 900, 560));
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
