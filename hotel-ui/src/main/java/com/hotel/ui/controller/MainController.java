package com.hotel.ui.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.StackPane;
import javafx.scene.Node;
import java.io.IOException;

public class MainController {

    @FXML private StackPane contentArea;

    @FXML
    public void showChambres() { loadView("/com/hotel/ui/fxml/ChambresView.fxml"); }

    @FXML
    public void showClients() { loadView("/com/hotel/ui/fxml/ClientsView.fxml"); }

    @FXML
    public void showReservations() { loadView("/com/hotel/ui/fxml/ReservationsView.fxml"); }

    @FXML
    public void showFactures() { loadView("/com/hotel/ui/fxml/FacturesView.fxml"); }

    private void loadView(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Node view = loader.load();
            contentArea.getChildren().setAll(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
