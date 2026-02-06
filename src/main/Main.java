package main;

import javax.swing.*;
import java.sql.*;

import controleur.*;
import vue.*;
import modele.*;

/**
 * @author Fanatitra RAKOTOMAVO
 */

public class Main {


    /**
     * @return Connection ouvre une connextion avec la base de donnée et renvoie la dite connection
     * ouvre la connection à la base de donnée
     */


    public static Connection openConnection() {
        Connection co = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            co = DriverManager.getConnection("jdbc:mysql://projets.iut-orsay.fr:3306/saes3-eblanc13", "saes3-eblanc13", "YzlOrDbbTO8Qh1tO");
            System.out.println(" conencter via l'URL");
        } catch (Exception e) {
            JFrame frame_nondisponible = new JFrame("JOptionPane showMessageDialog example");
            JOptionPane.showMessageDialog(frame_nondisponible, "Impossible de se connecter à l'URL");
            frame_nondisponible.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame_nondisponible.setVisible(true);
            System.out.println("Impossible de se connecter à l'URL");
            System.exit(1);
        }
        return co;
    }


    /**
     * @param co connection qui sera clause lors de l'appel de la fonction
     * ferme la connection à la base de donnée
     */

    public static void closeConnection(Connection co) {
        try {
            co.close();
            System.out.println("Connexion fermée!");
        } catch (SQLException e) {
            System.out.println("Impossible de fermer la connexion");
        }
    }


    public static void main(String[] args) {
        Connection ConnexionAlaBaseDeDonnee = openConnection();


        Debut_vue PageDeDebut = new Debut_vue();

        Debut_modele DebutModele = new Debut_modele();


        new Debut_controleur(PageDeDebut, DebutModele, ConnexionAlaBaseDeDonnee);
        PageDeDebut.visible();

    }
}