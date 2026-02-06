package controleur;

import modele.Course_modele;
import modele.Fin_modele;
import modele.Preparation_modele;
import vue.Course_vue;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import vue.Fin_Vue;

/**
 * @author Fanatitra RAKOTOMAVO
 */


public class Course_controleur {
    private Course_vue view;
    private Course_modele model;
    private Connection connection;
    private List<Integer> ListDesCommandes;

    private int identifiantIndividu;

    private int identifiantLivreur;

    /**
     * @param co connection à la base de donnee
     * @param identifiantindividuDansLivreur int identifiant de l'individu dans la table livreur
     * @param identifiantLivreurDansLivreur int identifiant du livreur dans la table livreur
     * @throws SQLException peut soit retourner une liste vide (si aucune pizza ni produit n'est à rattache à la commande) soit retourner la valeurs -1 si la capacite n'est pas definie dans la base de donnee
     * du fait que des variables de type liste ne peuvent pas être transmis entre les pages à cause des listeners (on a une obligation d'avoir une copie des differentes variables de type liste ce qui ne permet pas la transmission "à la voleee" des variables), par consequent il faut rappeler les fonctions de la page precedente pour pouvoir les utiliser dans la page suivante  on peut ainsi observer dans la fonction recree les listes des commandes et des commandes non livrees pour pouvoir les utiliser dans la page suivante ce qui peremt une utilisation à la vollee des variables, finnalement j'inclus aussi les liteners necessaire pour la page course au sein de la fonction de transition pour avoir justement cette trasnmision à la volee des variables
     * methode permettant de passer de la page de preparation à la page de course et de mettre en place les listeners necessaire pour la page course (notamment les listeners des checkbox)
     */
    public void TransitionVersLaPageCourse(Connection co, int identifiantindividuDansLivreur, int identifiantLivreurDansLivreur) throws SQLException {
        List<List<String>> ListeDesAdresses = new ArrayList<>();
        Course_modele courseModele = new Course_modele();

        Preparation_modele preparationModele = new Preparation_modele();

        int capacite = preparationModele.obtenirLaCapaciteDunLivreur(connection, identifiantindividuDansLivreur);
        try {
            capacite = preparationModele.obtenirLaCapaciteDunLivreur(connection, identifiantindividuDansLivreur);
            System.out.println("valeurs capacite" + capacite);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "probleme transition de la capacite");
            throw new RuntimeException(e);
        }
        int initialcapacite = capacite;
        List<Integer> ListeDesCommandes = new ArrayList<>(initialcapacite);
        List<Integer> ListeDesCommandesPasPartis = new ArrayList<>(initialcapacite);
        try {

            ListeDesCommandes = preparationModele.obtenirListeDesCommandes(connection, identifiantLivreurDansLivreur);
            ListeDesCommandesPasPartis = preparationModele.obtenirListeDesCommandesNonCommencer(connection, ListeDesCommandes);

            System.out.print("taille de ListeDesCommandes (liste dans la procedure transition) : " + ListeDesCommandes.size() + "\n");
            System.out.println(ListeDesCommandes);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "probleme lors de transition Liste Des Commandes");
            throw new RuntimeException(e);
        }

        //ATTENTION !!! ici il faudra rappeler une deuxieme fois les différents algorithme selon le critère voulue car on refait totalement la liste des commandes et des commandes non livrees pour pouvoir les utiliser dans la page de course

        for (int identifiantCommande : ListeDesCommandesPasPartis) {
            try {
                List<String> adresseDunClient = new ArrayList<>();
                int identifiantDunClientIndividu = courseModele.obtenirIdentifiantDunClient(connection, identifiantCommande);
                int identifiantDeLAdresseDunIndividu = courseModele.obtenirIdentifantAdresseDeLaTableClient(connection, identifiantIndividu);
                String numero = courseModele.obtenirNumeroDeADRESSE(connection, identifiantDeLAdresseDunIndividu);
                System.out.println(numero);
                String suffixe = courseModele.obtenirSuffixeDeADRESSE(connection, identifiantDeLAdresseDunIndividu);
                System.out.println(suffixe);
                String nomRue = courseModele.obtenirNomDeLaRueDeADRESSE(connection, identifiantDeLAdresseDunIndividu);
                System.out.println(nomRue);
                String complement = courseModele.obtenirComplementDeADRESSE(connection, identifiantDeLAdresseDunIndividu);
                System.out.println(complement);
                String ville = courseModele.obtenirNomDuneVille(connection, courseModele.obtenirIdentifantVILLE(connection, identifiantDeLAdresseDunIndividu));
                System.out.println(ville);
                String codePostal = courseModele.obtenirCodePostalDeVILLE(connection, courseModele.obtenirIdentifantVILLE(connection, identifiantDeLAdresseDunIndividu));
                System.out.println(codePostal);

                adresseDunClient.add(numero);
                adresseDunClient.add(suffixe);
                adresseDunClient.add(nomRue);
                adresseDunClient.add(complement);
                adresseDunClient.add(ville);
                adresseDunClient.add(codePostal);
                System.out.println(adresseDunClient);
                ListeDesAdresses.add(adresseDunClient);
                try {
                    preparationModele.miseAJourDunStatusVersEnCoursDeLivraison(connection, identifiantCommande);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "attention probleme lors du passage des commanddes en status :  'En cours de livraison'");

                }

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "probleme lors de la transition adresse lie à SQL");
            }


        }

        Course_vue coursVue = new Course_vue(ListeDesAdresses, ListeDesCommandesPasPartis, capacite);

        this.view = coursVue;
        this.ListDesCommandes = preparationModele.obtenirlistDesCommandesEnCoursDeLivraison(connection, ListeDesCommandesPasPartis);

        for (int i = 0; i < view.getCheckBoxes().size(); i++) {

            JCheckBox checkBox = view.getCheckBoxes().get(i);
            int identifiantCommande = ListDesCommandes.get(i);


            checkBox.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JCheckBox source = (JCheckBox) e.getSource();
                    if (source.isSelected()) {

                        int resultatConfirmation = JOptionPane.showConfirmDialog(null, "Confirmation de la livraison de la commande numero: " + identifiantCommande, "Confirmation", JOptionPane.YES_NO_OPTION);
                        if (resultatConfirmation == JOptionPane.YES_OPTION) {
                            try {
                                preparationModele.miseAJourDunStatusVersLivree(connection, identifiantCommande);

                            } catch (SQLException ex) {
                                JOptionPane.showMessageDialog(null, "probleme lors de la mise à jour du status de la commande en 'livree'");
                            }

                        }
                        if (resultatConfirmation == JOptionPane.NO_OPTION) {

                        }
                    } else {

                    }
                }
            });
            this.view.getButton().addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (view.getButton().isEnabled()) {
                        view.dispose();


                        Fin_Vue finVue = new Fin_Vue();
                        Fin_modele finModele = new Fin_modele();
                        Fin_controleur endController = new Fin_controleur(finVue, finModele, connection, identifiantIndividu, identifiantLivreur);


                        finVue.visible();
                    }
                }
            });

        }
    }

    /**
     * @param connection connexion à la base de donnee
     * @param identifiantindividuDansLivreur int identifiant de l'individu dans la table livreur
     * @param identifiantLivreurDansLivreur int identifiant du livreur dans la table livreur
     * @throws SQLException 
     * ce constructeur est utilise pour la fonciton transition de la page  preparation à la course vers la page course du fait que certains types de vriable (notamment les listes) ne peuvent pas être transmis entre les page à cause des listeners
     * il est aussi appele dans la page course via le controleur de la page course pour pouvoir passer des variables à la page de course  necaissaire pour l'appel de la fonction transition
     */

    public Course_controleur(Connection connection, int identifiantindividuDansLivreur, int identifiantLivreurDansLivreur) throws SQLException {

        this.connection = connection;

        this.identifiantIndividu = identifiantindividuDansLivreur;

        this.identifiantLivreur = identifiantLivreurDansLivreur;


    }

}

