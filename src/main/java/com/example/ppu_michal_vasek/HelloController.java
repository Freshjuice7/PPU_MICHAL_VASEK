package com.example.ppu_michal_vasek;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {
    private static final int KAPACITA_FRONTY = 5;

    private Fronta fronta = new Fronta(KAPACITA_FRONTY);

    private double trzba = 0;
    private int pocetUmytAut = 0;

    @FXML
    private Label cenaLabel;

    @FXML
    private Label pocetAutomobilu;

    @FXML
    private Label pocetUmytichAut;

    @FXML
    private Label trzbaLabel;

    @FXML
    private RadioButton typProgramuZaklad;

    @FXML
    private RadioButton typProgramuStandard;

    @FXML
    private RadioButton typProgramuPremium;

    @FXML
    private CheckBox voskovani;

    @FXML
    private TextField spz;

    @FXML
    private Button pridatAuto;

    @FXML
    private Button umytAuto;

    @FXML
    private void onPridatAutoButtonClick() {
        String spzText = spz.getText().trim();
        if (fronta.plna() || spzText.isEmpty()) {
            zobrazAlert("Fronta je plná nebo je pole na SPZ nevyplněné.");
            return;
        }

        String program = radioButtonCheck();
        if (program == null) {
            zobrazAlert("Vyberte prosím mycí program.");
            return;
        }

        fronta.add(new Automobil(spzText, program, voskovani.isSelected()));
        spz.clear();
        aktualizujStavFronty();
    }

    @FXML
    private void onUmytAutoButtonClick() {
        if (fronta.prazdne()) {
            zobrazAlert("Fronta je prázdná.");
            return;
        }

        Automobil aktualni = fronta.getAutomobil(fronta.getFront());
        trzba += aktualni.getCena();
        trzbaLabel.setText(String.valueOf(trzba));

        fronta.clean();
        pocetUmytAut++;
        pocetUmytichAut.setText(String.valueOf(pocetUmytAut));

        aktualizujStavFronty();
    }

    private void aktualizujStavFronty() {
        pocetAutomobilu.setText(String.valueOf(fronta.size()));
        if (fronta.prazdne()) {
            cenaLabel.setText("0");
        } else {
            cenaLabel.setText(String.valueOf(fronta.getAutomobil(fronta.getFront()).getCena()));
        }
    }

    @FXML
    private void reset() {
        trzba = 0;
        pocetUmytAut = 0;
        fronta = new Fronta(KAPACITA_FRONTY);

        spz.clear();
        voskovani.setSelected(false);
        cenaLabel.setText("0");
        pocetAutomobilu.setText("0");
        pocetUmytichAut.setText("0");
        trzbaLabel.setText("0");
    }

    private String radioButtonCheck() {
        if (typProgramuZaklad != null && typProgramuZaklad.isSelected()) {
            return "Základní";
        } else if (typProgramuStandard != null && typProgramuStandard.isSelected()) {
            return "Standard";
        } else if (typProgramuPremium != null && typProgramuPremium.isSelected()) {
            return "Premium";
        }
        return null;
    }

    @FXML
    public void close() {
        System.exit(0);
    }

    private void zobrazAlert(String zprava) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Chyba!");
        alert.setHeaderText(null);
        alert.setContentText(zprava);
        alert.showAndWait();
    }

    @FXML
    private void zobrazInfo() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Info");
        alert.setHeaderText(null);
        alert.setContentText("Program vytvořen Václavem Vaškem a Michalem Zahradníčkem");
        alert.showAndWait();
    }

    @FXML
    private void vyprazdnitFrontu() {
        fronta = new Fronta(KAPACITA_FRONTY);
        aktualizujStavFronty();
    }

    @FXML
    public void initialize() {
        ToggleGroup skupinaProgramu = new ToggleGroup();
        if (typProgramuZaklad != null) typProgramuZaklad.setToggleGroup(skupinaProgramu);
        if (typProgramuStandard != null) typProgramuStandard.setToggleGroup(skupinaProgramu);
        if (typProgramuPremium != null) typProgramuPremium.setToggleGroup(skupinaProgramu);
        if (typProgramuZaklad != null) typProgramuZaklad.setSelected(true);

        reset();
    }
}