package org.example;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.geometry.HPos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * Contrôleur de la fenêtre des opérations matricielles.
 * Permet de générer les grilles, de récupérer les entrées
 * et d'afficher le résultat des opérations.
 *
 * @author Dave
 */
public class opperationController {

    @FXML
    private Label signe;

    @FXML
    private Button boutonCalculer;

    @FXML
    private Button boutonEffacer;

    @FXML
    private MenuItem menuChanger;

    private Matrice matrice1;
    private Matrice matrice2;
    private Matrice matriceRes;
    private parametreController param;

    @FXML
    private GridPane vueMat1;

    @FXML
    private GridPane vueMat2;

    @FXML
    private GridPane vueMatRes;

    private Scene scene;
    private Parent rootParam;

    /**
     * Retourne le label contenant le signe de l'opération.
     *
     * @return label du signe
     */
    public Label getSigne() {
        return signe;
    }

    /**
     * Associe le contrôleur des paramètres à ce contrôleur.
     *
     * @param param contrôleur des paramètres
     */
    public void setParam(parametreController param) {
        this.param = param;
    }

    /**
     * Récupère les matrices créées dans les paramètres
     * et génère leurs représentations graphiques.
     */
    public void setMatrice() {

        this.matrice1 = param.getMatrice1();
        this.matrice2 = param.getMatrice2();
        this.matriceRes = param.getMatrice3();

        this.setGrid();
    }

    /**
     * Génère les TextField des trois matrices selon
     * leurs dimensions respectives.
     * Supprime les anciennes entrées avant la génération.
     */
    private void setGrid() {

        //
        Matrice[] matrices = {
                matrice1, matrice2, matriceRes
        };

        GridPane[] grilles = {
                vueMat1, vueMat2, vueMatRes
        };

        for (int k = 0; k < matrices.length; k++) {


            grilles[k].getChildren().clear();

            grilles[k].getColumnConstraints().clear();
            grilles[k].getRowConstraints().clear();


            grilles[k].setHgap(10);
            grilles[k].setVgap(10);

            for (int i = 0; i < matrices[k].getNbLigne(); i++) {

                for (int j = 0; j < matrices[k].getNbColonne(); j++) {

                    TextField entree = new TextField();

                    GridPane.setHalignment(entree, HPos.CENTER);

                    entree.setMaxSize(60, 30);
                    entree.setMinSize(60, 30);
                    entree.setPrefSize(60, 30);

                    entree.setEditable(k != 2);

                    grilles[k].add(entree, j, i);
                }
            }
        }
    }

    /**
     * Récupère les valeurs saisies dans les TextField
     * et les affecte aux deux matrices.
     *
     * @return true si toutes les entrées sont valides,
     *         false dans le cas contraire
     */
    private boolean assignerValeur() {

        // MODIFICATION
        Matrice[] matrices = {matrice1, matrice2};

        GridPane[] grilles = {vueMat1, vueMat2};

        for (int k = 0; k < matrices.length; k++) {

            Object[] entrees = grilles[k].getChildren().toArray();

            int index = 0;

            for (int i = 0; i < matrices[k].getNbLigne(); i++) {

                for (int j = 0; j < matrices[k].getNbColonne(); j++) {

                    try {

                        matrices[k].getEntrees()[i][j] =
                                Double.parseDouble(
                                        ((TextField) entrees[index]).getText()
                                );

                        index++;

                    } catch (NumberFormatException nf) {

                        Alert alertInfo =
                                new Alert(Alert.AlertType.INFORMATION);

                        alertInfo.setTitle("Erreur");
                        alertInfo.setHeaderText("Entrée invalide");
                        alertInfo.setContentText(
                                "Veuillez entrer des nombres."
                        );

                        alertInfo.showAndWait();

                        return false;
                    }
                }
            }
        }

        return true;
    }

    /**
     * Effectue l'opération sélectionnée et affiche
     * les entrées de la matrice résultat.
     */
    @FXML
    public void calculer() {

        if (!assignerValeur()) return;


        switch (signe.getText()) {

            case ("+") ->{
                    Matrice.addition(matrice1, matrice2, matriceRes);

            }
            case ("-") ->{
                    Matrice.soustraction(matrice1, matrice2, matriceRes);

            }
            case ("×") ->{
                Task<Void> tache =
                        Matrice.multiplication(matrice1, matrice2, matriceRes);

                // Empêche un autre calcul ou un changement de grille pendant le calcul.
                boutonCalculer.setDisable(true);
                boutonEffacer.setDisable(true);
                menuChanger.setDisable(true);

                tache.setOnSucceeded(event -> {
                    boutonCalculer.setDisable(false);
                    boutonEffacer.setDisable(false);
                    menuChanger.setDisable(false);
                    afficherResultats();
                });

                tache.setOnFailed(event -> {
                    boutonCalculer.setDisable(false);
                    boutonEffacer.setDisable(false);
                    menuChanger.setDisable(false);
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setHeaderText("Calcul impossible");
                    alert.setContentText("Une erreur est survenue pendant la multiplication.");
                    alert.showAndWait();
                });

                Thread thread = new Thread(tache);
                thread.setDaemon(true);
                thread.start();

                return;
            }

        }

        afficherResultats();


    }

    /**
     * Affiche les résultats de l'opération dans la grille de droite.
     */
    public void afficherResultats(){
        int indexTF = 0;
        for (int i = 0; i < matriceRes.getNbLigne(); i++) {

            for (int j = 0; j < matriceRes.getNbColonne(); j++) {

                TextField vueEntreeRes =
                        (TextField) vueMatRes.getChildren().get(indexTF);

                vueEntreeRes.setText(
                        Double.toString(matriceRes.getEntrees()[i][j])
                );

                indexTF++;
            }
        }
    }

    /**
     * Efface les saisies et les résultats pour recommencer avec les mêmes dimensions.
     */
    @FXML
    private void effacer() {
        setGrid();
    }

    /**
     * Retourne à la fenêtre des paramètres et adapte
     * les dimensions de la fenêtre à son contenu.
     */
    @FXML
    public void changer() {

        scene.setRoot(rootParam);

        // MODIFICATION
        rootParam.applyCss();
        rootParam.layout();

        ((Stage) scene.getWindow()).sizeToScene();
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
     * Associe la racine de la fenêtre des paramètres.
     *
     * @param rootParam racine des paramètres
     */
    public void setRootParam(Parent rootParam) {
        this.rootParam = rootParam;
    }
}