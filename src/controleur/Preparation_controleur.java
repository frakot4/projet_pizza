package controleur;

import modele.Course_modele;
import modele.Preparation_modele;
import vue.Preparation_vue;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;


/**
 * @author Fanatitra RAKOTOMAVO
 */
public class Preparation_controleur {
    private Preparation_vue preparationVue;
    private Preparation_modele preparationModele;
    private Connection connection;
    private int identifiantindividuDansLivreur;

    private int identifiantLivreurDansLivreur;

    private int capacite;


    /**
     * @param preparationVue vue de la page de preparation de course
     * @param preparationModele modele de la page de preparation de course
     * @param connection connection à la base de donnee
     * @param identifiantindividuDansLivreur int identifiant de l'individu dans la table livreur
     * @param capacite int representant la capacite du sac du livreur
     * @param identifiantLivreurDansLivreur int identifiant du livreur dans la table livreur
     * @throws SQLException peut soit retourner une liste vide (si aucune pizza ni produit n'est à rattache à la commande) soit retourner la valeurs -1 si l'idientifiant de l'individu ne correspond à aucun livreur
     * constructeur simple qui permet de passer de la page de preparation de course à la page de course en plaçant un listener sur le bouton de la page de preparation de course.
     */

    public Preparation_controleur(Preparation_vue preparationVue, Preparation_modele preparationModele, Connection connection, int identifiantindividuDansLivreur, int capacite, int identifiantLivreurDansLivreur) throws SQLException {
        this.preparationVue = preparationVue;
        this.preparationModele = preparationModele;
        this.connection = connection;
        this.identifiantindividuDansLivreur = identifiantindividuDansLivreur;
        this.capacite = capacite;


        int identifiantDunLivreur = this.preparationModele.obtenirIdentifiantDunLivreur(connection, identifiantindividuDansLivreur);
        ArrayList<Integer> ListDesCommandes = new ArrayList<Integer>(capacite);


        try {

            ListDesCommandes = (ArrayList<Integer>) this.preparationModele.obtenirListeDesCommandes(connection, identifiantindividuDansLivreur);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, "probleme de la base de donnee la liste des commandes ne peut pas être chargee");
            throw new RuntimeException(e);
        }


        ArrayList<Integer> ListDesCommandesnotdelivered = new ArrayList<Integer>(capacite);

        try {

            ListDesCommandesnotdelivered = (ArrayList<Integer>) this.preparationModele.obtenirListeDesCommandesNonCommencer(connection, ListDesCommandes);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, "probleme de la base de donnee la liste des commandes à livrer ne peut pas être chargee");
            throw new RuntimeException(e);
        }


        for (JCheckBox checkBox : this.preparationVue.getCheckBoxes()) {
            checkBox.addItemListener(new ItemListener() {
                @Override
                public void itemStateChanged(ItemEvent e) {
                    boolean allChecked = Preparation_controleur.this.preparationVue.getCheckBoxes().stream().allMatch(JCheckBox::isSelected);
                    Preparation_controleur.this.preparationVue.getButton().setEnabled(allChecked);
                }
            });
        }
        Course_modele courseModele = new Course_modele();


        Course_controleur courseControleur = new Course_controleur(connection, identifiantindividuDansLivreur, identifiantDunLivreur);


        this.preparationVue.getButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (Preparation_controleur.this.preparationVue.getButton().isEnabled()) {
                    Preparation_controleur.this.preparationVue.dispose();

                    try {
                        courseControleur.TransitionVersLaPageCourse(connection, identifiantindividuDansLivreur, identifiantDunLivreur);
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(null, "Problem durant le listener the transition from the preparation page to the delivery page");
                        throw new RuntimeException(ex);
                    }
                }
            }
        });
    }
}