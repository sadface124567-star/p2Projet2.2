package org.example;

import javafx.concurrent.Task;

/**
 * Représente une matrice et permet d'effectuer
 * des opérations matricielles.
 *
 * @author Dave
 */
public class Matrice {

    private int nbLigne;
    private int nbColonne;
    private double[][] entrees;

    /**
     * Construit une matrice de dimensions données.
     *
     * @param nbLigne nombre de lignes
     * @param nbColonne nombre de colonnes
     */
    public Matrice(int nbLigne, int nbColonne) {
        this.nbLigne = nbLigne;
        this.nbColonne = nbColonne;
        entrees = new double[nbLigne][nbColonne];
    }

    /**
     * Additionne deux matrices de mêmes dimensions.
     *
     * @param mat1 première matrice
     * @param mat2 deuxième matrice
     * @param res matrice contenant le résultat
     */
    static void addition(Matrice mat1, Matrice mat2, Matrice res) {

        double[][] entreesMat1 = mat1.getEntrees();
        double[][] entreesMat2 = mat2.getEntrees();

        double[][] entreesRes =
                new double[entreesMat2.length][entreesMat2[0].length];

        res.setEntrees(entreesRes);

        for (int i = 0; i < entreesMat1.length; i++) {
            for (int j = 0; j < entreesMat1[0].length; j++) {

                entreesRes[i][j] =
                        entreesMat1[i][j] + entreesMat2[i][j];
            }
        }
    }

    /**
     * Soustrait la deuxième matrice de la première.
     *
     * @param mat1 première matrice
     * @param mat2 deuxième matrice
     * @param res matrice contenant le résultat
     */
    static void soustraction(Matrice mat1, Matrice mat2, Matrice res) {

        double[][] entreesMat1 = mat1.getEntrees();
        double[][] entreesMat2 = mat2.getEntrees();

        double[][] entreesRes =
                new double[entreesMat2.length][entreesMat2[0].length];

        res.setEntrees(entreesRes);

        for (int i = 0; i < entreesMat1.length; i++) {
            for (int j = 0; j < entreesMat1[0].length; j++) {

                entreesRes[i][j] =
                        entreesMat1[i][j] - entreesMat2[i][j];
            }
        }
    }

    /**
     * Multiplie deux matrices de dimensions compatibles
     * en utilisant le produit scalaire.
     *
     * @param mat1 première matrice
     * @param mat2 deuxième matrice
     * @param res matrice contenant le résultat
     * @return tâche de multiplication à exécuter dans un thread secondaire
     */
    static Task<Void> multiplication(Matrice mat1, Matrice mat2, Matrice res) {

        Task<Void> tache = new Task<Void>() {

            @Override
            protected Void call() throws Exception {

                double[][] entreesMat1 = mat1.getEntrees();
                double[][] entreesMat2 = mat2.getEntrees();
                double[][] entreesRes = res.getEntrees();

                double[] colonne = new double[mat2.getNbLigne()];

                for (int i = 0; i < mat2.getNbColonne(); i++) {

                    for (int j = 0; j < entreesMat2.length; j++) {
                        colonne[j] = entreesMat2[j][i];
                    }

                    for (int k = 0; k < entreesMat1.length; k++) {

                        entreesRes[k][i] =
                                produitScalaire(colonne, entreesMat1[k]);
                    }
                }

                return null;
            }
        };

        return tache;
    }

    /**
     * Calcule le produit scalaire de deux vecteurs
     * possédant le même nombre de composantes.
     *
     * @param vec1 premier vecteur
     * @param vec2 deuxième vecteur
     * @return produit scalaire des deux vecteurs
     */
    static double produitScalaire(double[] vec1, double[] vec2) {

        double res = 0;

        for (int i = 0; i < vec1.length; i++) {
            res += vec1[i] * vec2[i];
        }

        return res;
    }

    /**
     * Remplace les entrées de la matrice.
     *
     * @param tabEntrees tableau des nouvelles entrées,
     *                   de mêmes dimensions que la matrice
     */
    public void setEntrees(double[][] tabEntrees) {
        entrees = tabEntrees;
    }

    /**
     * Retourne le nombre de lignes.
     *
     * @return nombre de lignes
     */
    public int getNbLigne() {
        return nbLigne;
    }

    /**
     * Retourne le nombre de colonnes.
     *
     * @return nombre de colonnes
     */
    public int getNbColonne() {
        return nbColonne;
    }

    /**
     * Retourne le tableau contenant les entrées.
     *
     * @return tableau à deux dimensions des entrées
     */
    public double[][] getEntrees() {
        return entrees;
    }
}