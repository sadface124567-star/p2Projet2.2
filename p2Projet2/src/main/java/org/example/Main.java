package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Classe principale de l'application de calcul matriciel.
 * Charge les vues FXML et établit la communication
 * entre leurs contrôleurs.
 *
 * @author Dave
 */
public class Main extends Application {

    /**
     * Initialise la fenêtre principale, charge les vues
     * et associe les différents contrôleurs.
     *
     * @param primaryStage fenêtre principale de l'application
     * @throws Exception si le chargement des vues échoue
     */
    @Override
    public void start(Stage primaryStage) throws Exception {

        FXMLLoader loaderParam = new FXMLLoader(
                getClass().getResource("/TailleDeuxMatrice.fxml")
        );

        FXMLLoader loaderOpp = new FXMLLoader(
                getClass().getResource("/Opperation.fxml")
        );

        Parent rootparam = loaderParam.load();
        Parent rootOpp = loaderOpp.load();

        parametreController param = loaderParam.getController();

        opperationController oppCtrl = loaderOpp.getController();

        Scene scene = new Scene(rootparam);

        param.setRootOpp(rootOpp);
        param.setScene(scene);
        param.setSigne(oppCtrl.getSigne());

        oppCtrl.setParam(param);
        oppCtrl.setScene(scene);
        oppCtrl.setRootParam(rootparam);

        param.setOppCtrl(oppCtrl);

        primaryStage.setScene(scene);
        primaryStage.sizeToScene();
        primaryStage.show();
    }

    /**
     * Lance l'application JavaFX.
     *
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args) {

        launch(args);
    }
}