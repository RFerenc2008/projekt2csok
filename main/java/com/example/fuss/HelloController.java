package com.example.fuss;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class HelloController {


    @FXML
    private ComboBox<String> poziComboBox;

    @FXML
    private TextField nevTextField;

    @FXML
    private Button keresButton;

    @FXML
    private Button szuresButton;

    @FXML
    private Label betoltesLabel;

    @FXML
    private ListView<Jatekos> jatekosListView;

    @FXML
    private Button alapButton;

    private ArrayList<Jatekos> jatekosArrayList = new ArrayList<>();

    @FXML
    private void betoltes() {
        Scanner scanner = null;
        try {
                scanner = new Scanner(HelloApplication.class.getResourceAsStream("fut.txt"));
                jatekosArrayList.clear();
                jatekosListView.getItems().clear();
                while (scanner.hasNext()) {
                    String[] data = scanner.nextLine().split(";");
                    jatekosArrayList.add(
                            new Jatekos(data[0], data[1], data[2], Integer.parseInt(data[3]))
                    );
                }
                betoltesLabel.setText("Találatok: " + jatekosListView.getItems().size());
                jatekosListView.getItems().addAll(jatekosArrayList);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (scanner != null) scanner.close();
            }
        betoltesLabel.setText("Találatok: " + jatekosListView.getItems().size());
        }
    public void initialize() {
        poziComboBox.getItems().addAll("Összes Pozíció","Középcsatár","Jobb szélső","Bal szélső","Támadó középpályás");
        poziComboBox.getSelectionModel().selectFirst();
    }


    @FXML
    protected void onSzuresClicked() {
        String keres = nevTextField.getText().trim().toLowerCase();
        String pozi = poziComboBox.getValue();
        boolean osszes = pozi == null || pozi.equals("Összes Pozíció");
        jatekosListView.getItems().clear();
        for (Jatekos jatekos : jatekosArrayList) {
            boolean nevek = jatekos.nev.toLowerCase().contains(keres);
            boolean pozik = osszes || jatekos.pozicio.equals(pozi);

            if (nevek && pozik) {
                jatekosListView.getItems().add(jatekos);
            }
        }

        betoltesLabel.setText("Találatok: " + jatekosListView.getItems().size());
    }

    @FXML
    protected void onAlapClicked() {
        jatekosListView.getItems().clear();
        jatekosListView.getItems().addAll(jatekosArrayList);
        betoltesLabel.setText("Találatok: " + jatekosListView.getItems().size());
    }
}






