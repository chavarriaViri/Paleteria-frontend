package com.paleteria.pos.ui;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class Router {
    private final BorderPane root = new BorderPane();
    private final StackPane content = new StackPane();
    private final Map<String, Supplier<Node>> factories = new HashMap<>();
    private final Map<String, Node> cache = new HashMap<>();

    public Router() {
        Button btCorte = new Button("Corte del día");
        btCorte.setMaxWidth(Double.MAX_VALUE);
        btCorte.setOnAction(e -> go("corte"));

        VBox menu = new VBox(8, btCorte);
        menu.setPadding(new Insets(10));
        menu.setPrefWidth(170);

        root.setLeft(menu);
        root.setCenter(content);
        BorderPane.setMargin(content, new Insets(8));
    }

    public void register(String name, Supplier<Node> factory) { factories.put(name, factory); }

    public void go(String name) {
        Node view = cache.computeIfAbsent(name, n -> factories.get(n).get());
        content.getChildren().setAll(view);
    }

    public BorderPane getRoot() { return root; }
}
