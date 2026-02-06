package controleur;

import vue.Formulaire_vue;
import modele.Formulaire_modele;
import vue.Preparation_vue;
import modele.Preparation_modele;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.util.List;
import java.util.ArrayList;

/**
 * @author Fanatitra RAKOTOMAVO
 */

public class Formulaire_controleur {
    private Formulaire_vue vue;
    private Formulaire_modele modele;
    private Connection connection;

    /**
     * @param formulaireVue vue necaissaire pour l'affichage de la page de Formulaire
     * @param formulaireModele  modele necaissaire pour l'appel des differentes fonciton "requetes" de la base de donnee pour la page de Formulaire, notamment les differentes verifications.
     * @param connection connection a la base de donnee
     * constructeur simple qui permet de passer de la page de formulaire, uniquement si tout les verificaitons sont passe, a la page de preparation de en plaçant un listener sur le bouton de la page de Formulaire.
     */


    public Formulaire_controleur(Formulaire_vue formulaireVue, Formulaire_modele formulaireModele, Connection connection) {
        this.vue = formulaireVue;
        this.modele = formulaireModele;
        this.connection = connection;

        this.vue.getLoginButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String courielElectronique = vue.getEmail();
                    String motDePasse = vue.getPassword();

                    int identifiantIndividuDunLivreur = formulaireModele.verificationMail(connection, courielElectronique);
                    if (identifiantIndividuDunLivreur == -1) {
                        JOptionPane.showMessageDialog(null, "Email innexistant dans la base de donnees.");
                        return;
                    }

                    if (!formulaireModele.verificationLivreur(connection, identifiantIndividuDunLivreur)) {
                        JOptionPane.showMessageDialog(null, " vous n'êtes pas un livreur.");
                        return;
                    }

                    if (!formulaireModele.verificationDisponibilite(connection, identifiantIndividuDunLivreur)) {
                        JOptionPane.showMessageDialog(null, "vous n'êtes pas disponible.");
                        return;
                    }

                    if (!formulaireModele.validationMdp(connection, courielElectronique, motDePasse)) {
                        JOptionPane.showMessageDialog(null, "Mot de passe incorrect.");
                        return;
                    }


                    formulaireVue.dispose();
                    Preparation_modele preparationModele = new Preparation_modele();
                    int capacite = preparationModele.obtenirLaCapaciteDunLivreur(connection, identifiantIndividuDunLivreur);
                    int identifantDunLivreur = preparationModele.obtenirIdentifiantDunLivreur(connection, identifiantIndividuDunLivreur);
                    List<Integer> ListeDescommandes = preparationModele.obtenirListeDesCommandes(connection, identifantDunLivreur);
                    List<Integer> ListeDesCommandesNonCommencer = preparationModele.obtenirListeDesCommandesNonCommencer(connection, ListeDescommandes);
                    List<List<String>> listeDetailleeDesContenuDesDifferentesCommmandes = new ArrayList<>();
                    for (int identifiantDunClient : ListeDesCommandesNonCommencer) {
                        List<String> listeDesPizzasDansLaCommande = preparationModele.obtenirDetailDunePizza(connection, identifiantDunClient);
                        List<String> listeDesProduitDansLaCommande = preparationModele.obtenirDetailDunProduit(connection, identifiantDunClient);
                        List<String> listeDetailleeDesContenuDuneDifferentesCommmandes = new ArrayList<>();
                        listeDetailleeDesContenuDuneDifferentesCommmandes.addAll(listeDesPizzasDansLaCommande);
                        listeDetailleeDesContenuDuneDifferentesCommmandes.addAll(listeDesProduitDansLaCommande);
                        listeDetailleeDesContenuDesDifferentesCommmandes.add(listeDetailleeDesContenuDuneDifferentesCommmandes);
                    }
                    Preparation_vue preparationVue = new Preparation_vue(listeDetailleeDesContenuDesDifferentesCommmandes, ListeDesCommandesNonCommencer, capacite);
                    new Preparation_controleur(preparationVue, preparationModele, connection, identifiantIndividuDunLivreur, capacite, identifantDunLivreur);

                    preparationVue.visible();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }
}