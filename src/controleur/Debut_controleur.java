package controleur;

import vue.Debut_vue;
import modele.Debut_modele;
import vue.Formulaire_vue;
import modele.Formulaire_modele;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

/**
 * @author Fanatitra RAKOTOMAVO
 */
public class Debut_controleur {
    private static Debut_vue vue;
    private Debut_modele modele;
    private Connection connection;

    /**
     * @param debutVue vue necessaire pour l'affichage de la page de debut
     * @param debutModele modele necaissaire pour l'appel des differentes fonciton "requetes" de la base de donnee
     * @param connection constructeur simple qui permet de passer de la page de login, uniquement si tout les verificaitons sont passe, à la page de preparation de en plaçant un listener sur le bouton de la page de Formulaire
     */
    public Debut_controleur(Debut_vue debutVue, Debut_modele debutModele, Connection connection) {
        this.vue = debutVue;
        this.modele = debutModele;
        this.connection = connection;


        this.vue.getButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Debut_controleur.vue.dispose();


                Formulaire_vue formulaireVue = new Formulaire_vue();
                Formulaire_modele loginModel = new Formulaire_modele();


                new Formulaire_controleur(formulaireVue, loginModel, connection);
                formulaireVue.visible();
            }
        });
    }
}