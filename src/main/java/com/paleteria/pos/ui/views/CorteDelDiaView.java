package com.paleteria.pos.ui.views;

import com.paleteria.pos.dao.ReporteDao;
import com.paleteria.pos.service.ReporteService;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class CorteDelDiaView {
    private final ReporteService service = new ReporteService();
    private final Label lblTickets = new Label("Tickets: 0");
    private final Label lblTotal   = new Label("Total: $0.00");
    private final TableView<ReporteDao.Linea> table = new TableView<>();

    public Node getNode() {
        Button btnActualizar = new Button("Actualizar");
        btnActualizar.setOnAction(e -> cargar());

        HBox top = new HBox(8, btnActualizar, new Pane(), lblTickets, lblTotal);
        HBox.setHgrow(top.getChildren().get(1), Priority.ALWAYS);
        top.setPadding(new Insets(8));

        TableColumn<ReporteDao.Linea, Long> cVenta = new TableColumn<>("Venta");
        cVenta.setCellValueFactory(d -> new ReadOnlyObjectWrapper<>(d.getValue().ventaId));
        cVenta.setPrefWidth(90);

        TableColumn<ReporteDao.Linea, String> cProd = new TableColumn<>("Producto");
        cProd.setCellValueFactory(d -> new ReadOnlyObjectWrapper<>(d.getValue().producto));
        cProd.setPrefWidth(300);

        TableColumn<ReporteDao.Linea, Integer> cCant = new TableColumn<>("Cant");
        cCant.setCellValueFactory(d -> new ReadOnlyObjectWrapper<>(d.getValue().cantidad));
        cCant.setPrefWidth(70);

        TableColumn<ReporteDao.Linea, Double> cImp = new TableColumn<>("Importe");
        cImp.setCellValueFactory(d -> new ReadOnlyObjectWrapper<>(d.getValue().importe));
        cImp.setPrefWidth(120);

        table.getColumns().addAll(cVenta, cProd, cCant, cImp);
        table.setPrefHeight(420);

        VBox root = new VBox(8, new Label("Corte del día"), top, table);
        root.setPadding(new Insets(8));
        cargar();
        return root;
    }

    private void cargar() {
        try {
            var r = service.corteHoy();
            lblTickets.setText("Tickets: " + r.tickets);
            lblTotal.setText("Total: $" + String.format("%.2f", r.total));
            table.getItems().setAll(service.detalleHoy());
        } catch (Exception ex) {
            ex.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error al cargar corte: " + ex.getMessage()).showAndWait();
        }
    }
}
