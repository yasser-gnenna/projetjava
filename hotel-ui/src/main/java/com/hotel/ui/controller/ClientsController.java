package com.hotel.ui.controller;

import com.hotel.model.Client;
import com.hotel.service.ClientService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ClientsController {

    @FXML private TableView<Client> table;
    @FXML private TableColumn<Client, Long>   colId;
    @FXML private TableColumn<Client, String> colNom;
    @FXML private TableColumn<Client, String> colPrenom;
    @FXML private TableColumn<Client, String> colCin;
    @FXML private TableColumn<Client, String> colEmail;
    @FXML private TableColumn<Client, String> colTel;

    @FXML private TextField tfNom;
    @FXML private TextField tfPrenom;
    @FXML private TextField tfCin;
    @FXML private TextField tfEmail;
    @FXML private TextField tfTel;
    @FXML private Label lblMessage;

    private final ClientService service = new ClientService();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getId()));
        colNom.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getNom()));
        colPrenom.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getPrenom()));
        colCin.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getCin()));
        colEmail.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getEmail()));
        colTel.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getTelephone()));
        chargerDonnees();
    }

    private void chargerDonnees() {
        table.setItems(FXCollections.observableArrayList(service.tousLesClients()));
    }

    @FXML
    public void ajouterClient() {
        try {
            Client c = new Client();
            c.setNom(tfNom.getText());
            c.setPrenom(tfPrenom.getText());
            c.setCin(tfCin.getText());
            c.setEmail(tfEmail.getText());
            c.setTelephone(tfTel.getText());
            service.ajouterClient(c);
            lblMessage.setText("Client ajoute avec succes !");
            chargerDonnees();
            viderFormulaire();
        } catch (Exception e) {
            lblMessage.setText("Erreur : " + e.getMessage());
        }
    }

    @FXML
    public void supprimerClient() {
        Client selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            service.supprimerClient(selected.getId());
            lblMessage.setText("Client supprime.");
            chargerDonnees();
        } else {
            lblMessage.setText("Selectionnez un client.");
        }
    }

    private void viderFormulaire() {
        tfNom.clear(); tfPrenom.clear(); tfCin.clear(); tfEmail.clear(); tfTel.clear();
    }
}
