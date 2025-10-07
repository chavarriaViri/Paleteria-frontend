
package com.paleteria.pos;

import com.paleteria.pos.db.Db;
import com.paleteria.pos.service.VentaService;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        Db.init(); // crea tablas y seed si no existen

        Label title = new Label("POS Paletería — Demo");
        Button btn = new Button("Vender: Paleta de Mango (1 pza)");
        TextArea log = new TextArea();
        log.setPrefRowCount(14);

        btn.setOnAction(e -> {
            try {
                VentaService service = new VentaService();
                long ventaId = service.venderPaletaDemo();
                log.appendText("Venta creada ID: " + ventaId + "\n");
            } catch (Exception ex) {
                ex.printStackTrace();
                log.appendText("ERROR: " + ex.getMessage() + "\n");
            }
        });

        VBox root = new VBox(10, title, btn, new Label("Log:"), log);
        root.setPadding(new Insets(12));
        stage.setTitle("POS Paletería — Starter");
        stage.setScene(new Scene(root, 620, 420));
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}
