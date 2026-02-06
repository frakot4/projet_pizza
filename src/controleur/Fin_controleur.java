
package controleur;

import modele.Preparation_modele;
import vue.Fin_Vue;
import modele.Fin_modele;
import main.Main;
import vue.Preparation_vue;

import java.sql.Connection;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Fanatitra RAKOTOMAVO
 */

public class Fin_controleur {
    private Fin_Vue finVue;
    private Fin_modele modele;
    private Connection connection;

    private int identifiantIndividu;

    private int identifiantLivreur;


    /**
     * @param finVue vue neccaisaire pour l'affchiage de la page de fin de course
     * @param finModele modele neccaisaire pour l'appel des differentes fonciton "requetes" à la base de donnee
     * @param connection connexion à la base de donnee
     * @param identifiantIndividu int identifiant de l'individu dans la table livreur
     * @param identifiantLivreurDansLivreur int identifiant du livreur dans la table livreur
     * constructeur simple qui permet de passer de la page de fin de course à la page de preparation de course en plaçant un listener sur le bouton de la page de fin de course ou de se deconnecter en plaçant un listener sur le bouton de deconnection.     */


    public Fin_controleur(Fin_Vue finVue, Fin_modele finModele, Connection connection, int identifiantIndividu, int identifiantLivreurDansLivreur) {

        this.finVue = finVue;
        this.modele = finModele;
        this.connection = connection;
        this.identifiantIndividu = identifiantIndividu;


        this.finVue.boutonPournouveellecourse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Fin_controleur.this.finVue.dispose();
                Preparation_modele preparationModele = new Preparation_modele();
                int capacite = 0;
                try {
                    capacite = preparationModele.obtenirLaCapaciteDunLivreur(connection, identifiantIndividu);
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
                int identifiantLivreurDansLivreur = 0;
                try {
                    identifiantLivreurDansLivreur = preparationModele.obtenirIdentifiantDunLivreur(connection, identifiantIndividu);
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
                List<Integer> listeDesIdentifiants = null;
                try {
                    listeDesIdentifiants = preparationModele.obtenirListeDesCommandes(connection, identifiantLivreurDansLivreur);
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
                List<Integer> ListeDesCOmmandesNonCommencer = null;
                try {
                    ListeDesCOmmandesNonCommencer = preparationModele.obtenirListeDesCommandesNonCommencer(connection, listeDesIdentifiants);
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
                List<List<String>> listeDetailleeDesCommandes = new ArrayList<>();
                for (int identifiantCommande : ListeDesCOmmandesNonCommencer) {
                    List<String> pizzaDetails = null;
                    try {
                        pizzaDetails = preparationModele.obtenirDetailDunePizza(connection, identifiantCommande);
                    } catch (SQLException ex) {
                        throw new RuntimeException(ex);
                    }
                    List<String> productDetails = null;
                    try {
                        productDetails = preparationModele.obtenirDetailDunProduit(connection, identifiantCommande);
                    } catch (SQLException ex) {
                        throw new RuntimeException(ex);
                    }
                    List<String> details = new ArrayList<>();
                    details.addAll(pizzaDetails);
                    details.addAll(productDetails);
                    listeDetailleeDesCommandes.add(details);
                }
                Preparation_vue preparationVue = new Preparation_vue(listeDetailleeDesCommandes, ListeDesCOmmandesNonCommencer, capacite);
                try {
                    new Preparation_controleur(preparationVue, preparationModele, connection, identifiantIndividu, capacite, identifiantLivreurDansLivreur);
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }

                preparationVue.visible();

            }
        });

        this.finVue.BoutonDeconnection.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Main.closeConnection(connection);
                Fin_controleur.this.finVue.dispose();
            }
        });
    }
}
