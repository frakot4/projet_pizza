package modele;

import java.sql.*;
import java.util.*;

/**
 * @author Fanatitra RAKOTOMAVO
 */


public class Preparation_modele {

    /**
     * @param connection connexion à la base de donnee
     * @param identifiantDeCommande identifiant de commande
     * @return le int representant l'identifiant d'un individu
     * @throws SQLException renvoi -1 si l'identifiant de commande n'est pas dans la base de donnee
     * permet d'obtenir l'identifaint d'un client via l'identifiant de commande
     */


    public int obtenirIdentifiantDunclient(Connection connection, int identifiantDeCommande) throws SQLException {
        String query = "SELECT ClientCommande FROM COMMANDE WHERE numCommande = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiantDeCommande);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getInt("ClientCommande") : -1;
    }

    /**
     * @param connection connexion à la base de donnee
     * @param identifiantDunClient identifiant d'un client
     * @return le int representant le nombre de bon d'achat d'un client encore valide
     * @throws SQLException renvoi 0 si l'identifiant du client n'est pas dans la base de donnee
     * permet d'obtenir le nombre de bon d'achat d'un client via l'identifiant de commande
     */

    public int avoirNombreDeBonValide(Connection connection, int identifiantDunClient) throws SQLException {
        String query = "SELECT COUNT(Raison) FROM bon_d_achat WHERE Beneficiaire = ? AND Utilise = false";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiantDunClient);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getInt(1) : -1;
    }

    /**
     * @param connection connexion à la base de donnee
     * @param identifiantDunClient identifiant d'un client
     * @return le int representant le nombre de bon d'achat d'un client qu'il a recu depuis le debut de son inscription
     * @throws SQLException renvoi -1 si l'identifiant du client n'est pas dans la base de donnee
     * permet d'obtenir le nombre de bon d'achat d'un client via l'identifiant de commande
     */


    public int avoirNombreDeBon(Connection connection, int identifiantDunClient) throws SQLException {
        String query = "SELECT COUNT(Raison) FROM bon_d_achat WHERE Beneficiaire = ? AND Utilise = false";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiantDunClient);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getInt(1) : -1;
    }

    /**
     * @param connection connexion à la base de donnee
     * @param identifiantDeClient identifiant d'un client
     * @return le int representant le nombre de commande d'un client
     * @throws SQLException renvoi -1 si l'identifiant du client n'est pas dans la base de donnee
     * permet d'obtenir le nombre de commande total d'un client via l'identifiant d'un client 
     */
    public int nombreDeCommandeFaitParUnClient(Connection connection, int identifiantDeClient) throws SQLException {
        String query = "SELECT COUNT(numCommande) FROM COMMANDE WHERE ClientCommande = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiantDeClient);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getInt(1) : -1;
    }

    /**
     * @param connection connexion à la base de donnee
     * @param listDeIdentifantDeCommande liste de int representant les identifiant de commande
     * @return une liste de int representant les pizzas rattache a une commande
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * peremt d'obtenir la liste des identifiant de commandes de commande en fonction de l'identifiant d'un livreur
     */


    public List<Integer> obtenirIdentifiantPizzaParListeDeIdentifantCommande(Connection connection, List<Integer> listDeIdentifantDeCommande) throws SQLException {
        List<Integer> listeIdentifiantPizzaAttacheAUneCommande = new ArrayList<>();
        String query = "SELECT PizzaCommande FROM commande_pizza WHERE CommandeEffectue = ?";
        PreparedStatement stmt = connection.prepareStatement(query);

        for (Integer identifantCommande : listDeIdentifantDeCommande) {
            stmt.setInt(1, identifantCommande);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                listeIdentifiantPizzaAttacheAUneCommande.add(rs.getInt("PizzaCommande"));
            }
        }

        return listeIdentifiantPizzaAttacheAUneCommande;
    }

    /**
     * @param connection connexion à la base de donnee
     * @param listDeIdentifantDeCommande liste de int representant les identifiant de commande
     * @return une liste de int representant les produits rattache a une commande
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet d'obtenir l'identifiant d'un produit en fonction d'une liste d'identifiants de commande
     */

    public List<Integer> obtenirIdentifiantProduitParListeDeIdentifantCommande(Connection connection, List<Integer> listDeIdentifantDeCommande) throws SQLException {
        List<Integer> ListDeIdentifantDesProduitrattacheAUneCommande = new ArrayList<>();
        String query = "SELECT ProduitCommande FROM commande_produit WHERE CommandeFait = ?";
        PreparedStatement stmt = connection.prepareStatement(query);

        for (Integer identifantCommande : listDeIdentifantDeCommande) {
            stmt.setInt(1, identifantCommande);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ListDeIdentifantDesProduitrattacheAUneCommande.add(rs.getInt("ProduitCommande"));
            }
        }

        return ListDeIdentifantDesProduitrattacheAUneCommande;
    }

    /**
     * @param connection connexion à la base de donnee
     * @param listDidentifiantDePizza, liste de int representant les identifiant de pizza
     * @return liste de int representant les identifiant d'allergene rattache a une pizza
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet d'obtenir l'identifiant d'un allergene en fonction d'une liste d'identifiants de pizza
     */

    public List<Integer> obtenirIdentifiantallergeneParListDeIdentifantDePizza(Connection connection, List<Integer> listDidentifiantDePizza) throws SQLException {
        List<Integer> listeDesAllergene = new ArrayList<>();
        String query = "SELECT AllergeneContenu FROM possede WHERE PizzaAvecAllergene = ?";
        PreparedStatement stmt = connection.prepareStatement(query);

        for (Integer identifiantDunePizza : listDidentifiantDePizza) {
            stmt.setInt(1, identifiantDunePizza);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                listeDesAllergene.add(rs.getInt("AllergeneContenu"));
            }
        }

        return listeDesAllergene;
    }


    /**
     * @param connection connexion à la base de donnee
     * @param listDidentifiantDeProduit liste de int representant les identifiant de produit
     * @return liste de int representant les identifiant d'allergene rattache a un produit
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet d'obtenir l'identifiant d'un allergene en fonction d'une liste d'identifiants de produit
     */

    public List<Integer> obtenirIdentifiantallergeneParListDeIdentifantDeProduit(Connection connection, List<Integer> listDidentifiantDeProduit) throws SQLException {
        List<Integer> listeDesAllergene = new ArrayList<>();
        String query = "SELECT AllergeneImplique FROM contient WHERE ProduitAvecAllergene = ?";
        PreparedStatement stmt = connection.prepareStatement(query);

        for (Integer identifiantDunProduit : listDidentifiantDeProduit) {
            stmt.setInt(1, identifiantDunProduit);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                listeDesAllergene.add(rs.getInt("AllergeneImplique"));
            }
        }

        return listeDesAllergene;
    }


    /**
     * @param connection connexion à la base de donnee
     * @param listDidentifiantDeCommande liste de int representant les identifiant de commande
     * @return liste de int representant les identifiant d'allergene rattache a une commande
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet d'obtenir l'identifiant d'un allergene en fonction d'une liste d'identifiants de commande
     */

    public List<Integer> obtenirIdentifiantAllergeneParlistDeIdentifantDeCommande(Connection connection, List<Integer> listDidentifiantDeCommande) throws SQLException {
        List<Integer> listeIdentifiantPizzaAttacheAUneCommande = obtenirIdentifiantPizzaParListeDeIdentifantCommande(connection, listDidentifiantDeCommande);
        List<Integer> listeDesProduit = obtenirIdentifiantProduitParListeDeIdentifantCommande(connection, listDidentifiantDeCommande);


        List<Integer> pizzalisteDesAllergene = new ArrayList<>();
        List<Integer> listeDesAllergeneViaListeIdentifiantProduit = new ArrayList<>();

        if (!listeIdentifiantPizzaAttacheAUneCommande.isEmpty()) {
            pizzalisteDesAllergene = obtenirIdentifiantallergeneParListDeIdentifantDePizza(connection, listeIdentifiantPizzaAttacheAUneCommande);
        }

        if (!listeDesProduit.isEmpty()) {
            listeDesAllergeneViaListeIdentifiantProduit = obtenirIdentifiantallergeneParListDeIdentifantDeProduit(connection, listeDesProduit);
        }


        List<Integer> listeDesAllergene = new ArrayList<>();
        listeDesAllergene.addAll(pizzalisteDesAllergene);
        listeDesAllergene.addAll(listeDesAllergene);

        return listeDesAllergene;
    }


    /**
     *
     * ALGORITHME DE TRI GLUTON POUR LA REORGANISATION DES COMMANDES PAR ALLERGENE (critere aucun allergene en commun)
     * @param connection connexion à la base de donnee
     * @param listDeIdentifantDeCommande liste de int representant les identifiant de commande
     * @return une liste de int representant les identifiant de commande nouvellement reorganise
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet de reorganiser la liste des id de commande en fonction du nombre d'allergene en ordre decroissant
     */


    public List<Integer> reorgaParAllergene_glouto(Connection connection, List<Integer> listDeIdentifantDeCommande) throws SQLException {
        List<Integer> nouvelleliste = new ArrayList<>();

        for (int i = 0; i < listDeIdentifantDeCommande.size(); i++) {
            List<Integer> listeDesAllergene1 = obtenirIdentifiantAllergeneParlistDeIdentifantDeCommande(connection, Collections.singletonList(listDeIdentifantDeCommande.get(i)));
            boolean verificationCommun = false;

            for (int j = 0; j < listDeIdentifantDeCommande.size(); j++) {
                if (i != j) {
                    List<Integer> listeDesAllergene2 = obtenirIdentifiantAllergeneParlistDeIdentifantDeCommande(connection, Collections.singletonList(listDeIdentifantDeCommande.get(j)));
                    for (Integer identifiantAllergene : listeDesAllergene1) {
                        if (listeDesAllergene2.contains(identifiantAllergene)) {
                            verificationCommun = true;
                            break;
                        }
                    }
                }
                if (verificationCommun) {
                    break;
                }
            }

            if (!verificationCommun) {
                nouvelleliste.add(listDeIdentifantDeCommande.get(i));
            }
        }

        return nouvelleliste;
    }


    /**
     *
     * ALGORITHME DE TRI GLOUTON POUR LA REORGANISATION DES COMMANDES PAR bon d'achat (critere le client ayant le plus de bon d'achat)
     * @param connection connexion à la base de donnee
     * @param listDeIdentifantDeCommande liste de int representant les identifiant de commande
     * @return une liste de int representant les identifiant de commande nouvellement reorganise
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet de reorganiser la liste des id de commande en fonction du nombre de bon d'achaet en ordre decroissant
     */

    public List<Integer> reorgaParBon_glouto(Connection connection, List<Integer> listDeIdentifantDeCommande) throws SQLException {

        List<Integer> nouvelleliste = new ArrayList<>();

        for (Integer identifiantCommande : listDeIdentifantDeCommande) {

            int identifiantDunClient = obtenirIdentifiantDunclient(connection, identifiantCommande);

            int nombreDeBonValide = avoirNombreDeBonValide(connection, identifiantDunClient);

            nouvelleliste.add(nombreDeBonValide);
        }

        for (int i = 0; i < listDeIdentifantDeCommande.size(); i++) {
            for (int j = i + 1; j > listDeIdentifantDeCommande.size(); j++) {
                if (nouvelleliste.get(i) < nouvelleliste.get(j)) {

                    int temp = listDeIdentifantDeCommande.get(i);
                    listDeIdentifantDeCommande.set(i, listDeIdentifantDeCommande.get(j));
                    listDeIdentifantDeCommande.set(j, temp);


                    int tampon = nouvelleliste.get(i);
                    nouvelleliste.set(i, nouvelleliste.get(j));
                    nouvelleliste.set(j, tampon);
                }
            }
        }

        return nouvelleliste;
    }


    /**
     * ALGORITHME DE TRI GLUTON POUR LA REORGANISATION DES COMMANDES PAR fidelite (critere le client ayant le plus de commande dans la base de donne sera afficher en premier
     * @param connection connexion à la base de donnee
     * @param ListeDeIdentifantCommande liste de int representant les identifiant de commande
     * @return une liste de int representant les identifiant de commande nouvellement reorganise
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet de reorganiser la liste des id de commande en fonction du nombre de commande en ordre decroissant
     * à note que c'est une premiere idee fait en glouton donc non demande mais laisser si besoin
     */
    public List<Integer> reorgaParfidelite_glu(Connection connection, List<Integer> ListeDeIdentifantCommande) throws SQLException {

        List<Integer> nouvelleliste = new ArrayList<>();

        for (Integer identifantCommande : ListeDeIdentifantCommande) {

            int identifiantClient = obtenirIdentifiantDunclient(connection, identifantCommande);

            int nombreDeCommandeFaitParUnClient = nombreDeCommandeFaitParUnClient(connection, identifiantClient);

            nouvelleliste.add(nombreDeCommandeFaitParUnClient);
        }



        for (int i = 0; i < ListeDeIdentifantCommande.size(); i++) {
            for (int j = i + 1; j > ListeDeIdentifantCommande.size(); j++) {
                if (nouvelleliste.get(i) < nouvelleliste.get(j)) {

                    int temporisation = ListeDeIdentifantCommande.get(i);
                    ListeDeIdentifantCommande.set(i, ListeDeIdentifantCommande.get(j));
                    ListeDeIdentifantCommande.set(j, temporisation);


                    int tampon = nouvelleliste.get(i);
                    nouvelleliste.set(i, nouvelleliste.get(j));
                    nouvelleliste.set(j, tampon);
                }
            }
        }
        return nouvelleliste;
    }


    /**
     * ALGORITHME DE TRI MEMOISATION POUR LA REORGANISATION DES COMMANDES PAR FIDELITE (critere le client ayant passé le plus de commandes sera afficher en premier en commun)
     * @param connection connexion à la base de donnee
     * @param ListeDeIdentifantCommande liste de int representant les identifiant de commande
     * @return une liste de int representant les identifiant de commande nouvellement reorganise
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet de reorganiser la liste des id de commande en fonction du nombre de commande en ordre decroissant soit du plus fidele au moins fidele
     * à note que ici vous avez la version demande en memoisation donc
     */
    public List<Integer> reorgaParfidelite_memo(Connection connection, List<Integer> ListeDeIdentifantCommande) throws SQLException {
        List<Integer> nouvelleliste = new ArrayList<>();
        Map<Integer, Integer> memo = new HashMap<>();

        for (Integer identifantCommande : ListeDeIdentifantCommande) {
            int identifiantDunclient = obtenirIdentifiantDunclient(connection, identifantCommande);


            if (memo.containsKey(identifiantDunclient)) {
                nouvelleliste.add(memo.get(identifiantDunclient));
            } else {
                int nombreDeCommandeFaitParUnClient = nombreDeCommandeFaitParUnClient(connection, identifiantDunclient);
                nouvelleliste.add(nombreDeCommandeFaitParUnClient);

                memo.put(identifiantDunclient, nombreDeCommandeFaitParUnClient);
            }
        }


        for (int i = 0; i < ListeDeIdentifantCommande.size(); i++) {
            for (int j = i + 1; j < ListeDeIdentifantCommande.size(); j++) {
                if (nouvelleliste.get(i) < nouvelleliste.get(j)) {

                    int temp = ListeDeIdentifantCommande.get(i);
                    ListeDeIdentifantCommande.set(i, ListeDeIdentifantCommande.get(j));
                    ListeDeIdentifantCommande.set(j, temp);


                    int temporisation2 = nouvelleliste.get(i);
                    nouvelleliste.set(i, nouvelleliste.get(j));
                    nouvelleliste.set(j, temporisation2);
                }
            }
        }
        return nouvelleliste;
    }


    /**
     * @param connection connexion à la base de donnee
     * @param identifiant identifiant d'un individu
     * @return le int representant la capcite d'un livreur
     * @throws SQLException renvoi -1 si l'identifiant de l'individu n'est pas dans la base de donnee
     * permet d'obtenir la capacite d'un livreur en fonction de son id
     */
    public int obtenirLaCapaciteDunLivreur(Connection connection, int identifiant) throws SQLException {
        String query = "SELECT Capacite FROM LIVREUR WHERE IndividuLivreur = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiant);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getInt("Capacite") : -1;
    }

    /**
     * @param connection connexion à la base de donnee
     * @param identifiant int representant l'identifiant d'un individu
     * @return le int representant l'identifiant d'un livreur
     * @throws SQLException renvoi -1 si l'identifiant de l'individu n'est pas dans la base de donnee
     * permet d'obtenir l'identifiant d'un livreur en fonction de l'identifiant d'un individu
     */

    public int obtenirIdentifiantDunLivreur(Connection connection, int identifiant) throws SQLException {
        String query = "SELECT idLivreur FROM LIVREUR WHERE IndividuLivreur = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiant);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getInt("idLivreur") : -1;
    }

    /**
     * @param connection connexion à la base de donnee
     * @param identifiantLivreur int representant l'identifiant d'un livreur
     * @return une liste de int representant les identifiant de commande
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet d'obtenir l'identifiant d'un individu en fonction de l'identifiant d'un livreur
     */

    public List<Integer> obtenirListeDesCommandes(Connection connection, int identifiantLivreur) throws SQLException {
        String query = "SELECT CommandeALivre FROM livre WHERE LivreurCharge = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiantLivreur);
        ResultSet rs = stmt.executeQuery();
        List<Integer> listDeIdentifantDeCommande = new ArrayList<>();
        while (rs.next()) {
            listDeIdentifantDeCommande.add(rs.getInt("CommandeALivre"));
        }
        return listDeIdentifantDeCommande;
    }

    /**
     * @param co connexion à la base de donnee
     * @param listDeIdentifantDeCommande
     * @return une liste de int representant les identifiant de commande dont la livraison n'a pas encore commencer
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet d'obtenir la liste des id de commande qui sont en statut : "Prête pour la livraison"
     */

    public List<Integer> obtenirListeDesCommandesNonCommencer(Connection co, List<Integer> listDeIdentifantDeCommande) throws SQLException {
        List<Integer> listDesCommandesPretePourLivraison = new ArrayList<>();
        String query = "SELECT numCommande, StatutCommande FROM COMMANDE WHERE numCommande = ?";

        for (Integer identifiantCommande : listDeIdentifantDeCommande) {
            PreparedStatement stmt = co.prepareStatement(query);
            stmt.setInt(1, identifiantCommande);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String status = rs.getString("StatutCommande");
                if ("Prête pour livraison".equals(status)) {
                    listDesCommandesPretePourLivraison.add(identifiantCommande);
                }
            }
        }

        return listDesCommandesPretePourLivraison;
    }


    /**
     * @param co connexion à la base de donnee
     * @param listDesCommandes liste de int representant les identifiant de commande
     * @return une liste de int representant les identifiant de commande dont la livraison est en cours
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet d'obtenir la liste des id de commande qui sont en statut : "En cours de livraison"
     */
    public List<Integer> obtenirlistDesCommandesEnCoursDeLivraison(Connection co, List<Integer> listDesCommandes) throws SQLException {
        List<Integer> listDesCommandesEnCoursDeLivraison = new ArrayList<>();
        String query = "SELECT numCommande, StatutCommande FROM COMMANDE WHERE numCommande = ?";

        for (Integer identifiantCommande : listDesCommandes) {
            PreparedStatement stmt = co.prepareStatement(query);
            stmt.setInt(1, identifiantCommande);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String status = rs.getString("StatutCommande");
                if ("En cours de livraison".equals(status)) {
                    listDesCommandesEnCoursDeLivraison.add(identifiantCommande);
                }
            }
        }

        return listDesCommandesEnCoursDeLivraison;
    }


    /**
     * @param connection connexion à la base de donnee
     * @param identifiantCommande int representant l'identifiant d'une commande
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet de mettre à jour le statut d'une commande en fonction de son identifiant en ce  statut suivant : "En cours de livraison"
     */

    public void miseAJourDunStatusVersEnCoursDeLivraison(Connection connection, int identifiantCommande) throws SQLException {
        String query = "UPDATE COMMANDE SET StatutCommande = 'En cours de livraison' WHERE numCommande = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiantCommande);
        stmt.executeUpdate();
    }

    /**
     * @param connection connexion à la base de donnee
     * @param identifiantCommande int representant l'identifiant d'une commande
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet de mettre à jour le statut d'une commande en fonction de son identifiant en ce  statut suivant : "Livree"
     */
    public void miseAJourDunStatusVersLivree(Connection connection, int identifiantCommande) throws SQLException {
        String query = "UPDATE COMMANDE SET StatutCommande = 'Livree' WHERE numCommande = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiantCommande);
        stmt.executeUpdate();
    }

    /**
     * @param connection connexion à la base de donnee
     * @param identifiantCommande int representant l'identifiant d'une commande
     * @return une liste de string representant les details d'une pizza ratache à une commande
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet d'obtenir le ou les pizza.s ratache à une commande en fonction de l'identifiant d'une commande
     */


    public List<String> obtenirDetailDunePizza(Connection connection, int identifiantCommande) throws SQLException {
        String query = "SELECT PIZZA.NomPizza, commande_pizza.QuantitePizza FROM commande_pizza JOIN PIZZA ON commande_pizza.PizzaCommande = PIZZA.idPizza WHERE CommandeEffectue = ? AND StatutPizza = 'Terminee'";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiantCommande);
        ResultSet rs = stmt.executeQuery();
        List<String> pizzaDetails = new ArrayList<>();
        while (rs.next()) {
            pizzaDetails.add(rs.getString("NomPizza") + ": " + rs.getInt("QuantitePizza"));
        }
        return pizzaDetails;
    }

    /**
     * @param connection connexion à la base de donnee
     * @param identifiantDuneCommande int representant l'identifiant d'une commande
     * @return une liste de string representant les details d'un produit ratache à une commande
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet d'obtenir le ou les produit.s ratache à une commande en fonction de l'identifiant d'une commande
     */

    public List<String> obtenirDetailDunProduit(Connection connection, int identifiantDuneCommande) throws SQLException {
        String query = "SELECT PRODUIT.NomProduit, commande_produit.QuantiteProduit FROM commande_produit JOIN PRODUIT ON commande_produit.ProduitCommande = PRODUIT.idProduit WHERE CommandeFait = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiantDuneCommande);
        ResultSet rs = stmt.executeQuery();
        List<String> listeDetailleeDesProduits = new ArrayList<>();
        while (rs.next()) {
            listeDetailleeDesProduits.add(rs.getString("NomProduit") + ": " + rs.getInt("QuantiteProduit"));
        }
        return listeDetailleeDesProduits;
    }

    /**
     * @param connection connexion à la base de donnee
     * @param identifiantLivreur int representant l'identifiant d'un livreur
     * @return une liste de liste de string representant les details des differentes commandes non commencer
     * @throws SQLException indiquera tout probleme sur la console lors de l'execution de la requete
     * permet d'obtenir le contenu de la liste des commandes non commencees en fonction de l'identifiant d'un livreur
     */

    public List<List<String>> obtenirContenuListDesCommandesNonCommencer(Connection connection, int identifiantLivreur) throws SQLException {
        List<Integer> ListDesCommandes = obtenirListeDesCommandes(connection, identifiantLivreur);
        List<Integer> ListDesCommandesNonCommencer = obtenirListeDesCommandesNonCommencer(connection, ListDesCommandes);
        List<List<String>> ListeDetaillee = new ArrayList<>();
        for (int identifiantCommande : ListDesCommandes) {
            List<String> pizzaDetails = obtenirDetailDunePizza(connection, identifiantCommande);
            List<String> listeDetailleeDesProduits = obtenirDetailDunProduit(connection, identifiantCommande);
            List<String> details = new ArrayList<>();
            details.addAll(pizzaDetails);
            details.addAll(listeDetailleeDesProduits);
            ListeDetaillee.add(details);
        }
        return ListeDetaillee;
    }
}


