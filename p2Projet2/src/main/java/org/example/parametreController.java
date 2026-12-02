package org.example;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.Screen;
import javafx.geometry.Rectangle2D;

/**
 * Contrôleur de la fenêtre des paramètres.
 * Permet de sélectionner une opération, de valider
 * les dimensions et de créer les matrices.
 *
 * @author Dave
 */
public class parametreController {

    private Operation choixOpp = Operation.ADDITION;

    private Matrice matrice1;
    private Matrice matrice2;
    private Matrice matrice3;

    private Parent rootOpp;
    private Label signe;
    private Scene scene;
    private opperationController oppCtrl;

    @FXML
    private RadioButton sous;

    @FXML
    private RadioButton add;

    @FXML
    private RadioButton multi;

    @FXML
    private TextField inRowM1;

    @FXML
    private TextField inColMat1;

    @FXML
    private TextField inRowM2;

    @FXML
    private TextField inColMat2;

    /**
     * Récupère l'opération sélectionnée par l'utilisateur
     * et lance la validation des dimensions.
     */
    @FXML
    private void suivant() {

        if (add.isSelected()) {

            signe.setText("+");
            choixOpp = Operation.ADDITION;

        } else if (sous.isSelected()) {

            signe.setText("-");
            choixOpp = Operation.SOUSTRACTION;

        } else if (multi.isSelected()) {

            signe.setText("×");
            choixOpp = Operation.MULTIPLICATION;
        }

        tailleValide();
    }

    /**
     * Vérifie si les entrées correspondent au type demandé.
     * Les dimensions entières doivent être positives.
     *
     * @param textField tableau des champs à vérifier
     * @param type type numérique attendu
     * @return true si les entrées sont valides,
     *         false dans le cas contraire
     */
    private boolean entrerValide(TextField[] textField, String type) {

        for (TextField txt : textField) {

            try {

                switch (type) {

                    case ("int") -> {

                        // MODIFICATION
                        if (Integer.parseInt(txt.getText()) <= 0) {
                            throw new NumberFormatException();
                        }
                    }

                    case ("double") ->
                            Double.parseDouble(txt.getText());
                }

            } catch (NumberFormatException e) {

                Alert alertInfo =
                        new Alert(Alert.AlertType.INFORMATION);

                alertInfo.setTitle("Erreur");
                alertInfo.setHeaderText("Entrée invalide");

                alertInfo.setContentText(
                        "Veuillez entrer des dimensions entières positives."
                );

                alertInfo.showAndWait();

                return false;
            }
        }

        return true;
    }

    /**
     * Vérifie la compatibilité des dimensions selon
     * l'opération sélectionnée.
     *
     * Crée les matrices, génère leur représentation
     * graphique et affiche la fenêtre des opérations
     * lorsque les dimensions sont valides.
     */
    private void tailleValide() {

        if (!entrerValide(
                new TextField[]{
                        inRowM1, inRowM2, inColMat1, inColMat2
                }, "int")) {

            return;
        }

        int nbRowMat1 = Integer.parseInt(inRowM1.getText());
        int nbColMat1 = Integer.parseInt(inColMat1.getText());

        int nbRowMat2 = Integer.parseInt(inRowM2.getText());
        int nbColMat2 = Integer.parseInt(inColMat2.getText());

        // MODIFICATION
        boolean valide = false;

        if (choixOpp.isAdd() || choixOpp.isSous()) {

            if (nbRowMat1 == nbRowMat2 &&
                    nbColMat1 == nbColMat2) {

                matrice1 = new Matrice(nbRowMat1, nbColMat1);
                matrice2 = new Matrice(nbRowMat2, nbColMat2);
                matrice3 = new Matrice(nbRowMat1, nbColMat1);

                valide = true;
            }

        } else if (choixOpp.isMulti()) {

            if (nbColMat1 == nbRowMat2) {

                matrice1 = new Matrice(nbRowMat1, nbColMat1);
                matrice2 = new Matrice(nbRowMat2, nbColMat2);
                matrice3 = new Matrice(nbRowMat1, nbColMat2);

                valide = true;
            }
        }

        // MODIFICATION
        if (valide) {

            oppCtrl.setMatrice();

            scene.setRoot(rootOpp);

            rootOpp.applyCss();
            rootOpp.layout();

            Stage stage = (Stage) scene.getWindow();

            // Adapte la fenêtre aux dimensions des matrices.
            stage.sizeToScene();

            // Empêche la fenêtre de dépasser la taille de l'écran.
            Rectangle2D ecran = Screen.getPrimary().getVisualBounds();

            stage.setWidth(
                    Math.min(stage.getWidth(), ecran.getWidth())
            );

            stage.setHeight(
                    Math.min(stage.getHeight(), ecran.getHeight())
            );

            stage.centerOnScreen();

            return;
        }

        Alert alertInfo =
                new Alert(Alert.AlertType.INFORMATION);

        alertInfo.setTitle("Erreur");
        alertInfo.setHeaderText("Taille invalide");

        alertInfo.setContentText(
                choixOpp.isMulti()
                        ? "Le nombre de colonnes de la première matrice doit être égal au nombre de lignes de la deuxième."
                        : "Les deux matrices doivent avoir le même nombre de lignes et de colonnes."
        );

        alertInfo.showAndWait();
    }

    /**
     * Associe la racine de la fenêtre des opérations.
     *
     * @param rootOpp racine des opérations
     */
    public void setRootOpp(Parent rootOpp) {
        this.rootOpp = rootOpp;
    }

    /**
     * Associe le contrôleur des opérations.
     *
     * @param ctrl contrôleur des opérations
     */
    public void setOppCtrl(opperationController ctrl) {
        this.oppCtrl = ctrl;
    }

    /**
     * Associe la scène principale au contrôleur.
     *
     * @param scene scène principale
     */
    public void setScene(Scene scene) {
        this.scene = scene;
    }

    /**
     * Associe le label contenant le signe de l'opération.
     *
     * @param signe label du signe
     */
    public void setSigne(Label signe) {
        this.signe = signe;
    }

    /**
     * Retourne la première matrice.
     *
     * @return première matrice
     */
    public Matrice getMatrice1() {
        return matrice1;
    }

    /**
     * Retourne la deuxième matrice.
     *
     * @return deuxième matrice
     */
    public Matrice getMatrice2() {
        return matrice2;
    }

    /**
     * Retourne la matrice destinée à recevoir le résultat.
     *
     * @return matrice résultat
     */
    public Matrice getMatrice3() {
        return matrice3;
    }
}