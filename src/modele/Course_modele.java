package modele;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

/**
 * @author Fanatitra RAKOTOMAVO
 */

public class Course_modele {


    /**
     * @param connection          connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantCommande int servant d'indentifiant de commande
     * @return int representant l'identifiant d'un client a partir de l'identifiant d'une commande
     * @throws SQLException renvoie la valeur -1 si l'identifiant de la commande ne correspond a aucun client
     *                      permet d'obtenir l'identifiant d'un client a partir de l'identifiant d'une commande
     */
    public int obtenirIdentifiantDunClient(Connection connection, int identifiantCommande) throws SQLException {
        String requete = "SELECT ClientCommande FROM COMMANDE WHERE numCommande = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantCommande);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getInt("ClientCommande") : -1;
    }

    /**
     * @param connection         connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantAdresse int servant d'indentifiant d'adresse
     * @param nomDeLaColonne     String representant le nom de la colonne souhaite
     * @return String representant la valeurs a la colonne demande a partir de l'identifiant d'une adresse
     * @throws SQLException renvoie " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne si la valeurs est null dans la base de donne
     *                      permet d'obtenir les detail (la valeurs d'une colonne souhaite)   d'une adresse a partir de l'identifiant d'un client
     *                      ATTENTION : la colonne souhaite doit être de type String (pour les colonnes ayant d'autres types voir les autres methodes obtenirSuffixeDeADRESSE obtenirNomDeLaRueDeADRESSE obtenirComplementDeADRESSE  )
     */


    public String obtenirDetailDeLaTableADRESSE(Connection connection, int identifiantAdresse, String nomDeLaColonne) throws SQLException {
        String requete = "SELECT " + nomDeLaColonne + " FROM ADRESSE WHERE idAdresse = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantAdresse);
        ResultSet rs = stmt.executeQuery();
        String result = rs.next() ? rs.getString(nomDeLaColonne) : "null";
        return result != null ? result : " ";
    }


    /**
     * @param connection          connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantCommande int servant d'indentifiant de commande
     * @param nomDeLaColonne      String representant le nom de la colonne souhaite
     * @return int representant la valeurs a la colonne demande a partir de l'identifiant d'une commande
     * @throws SQLException renvoie la valeur -1 si l'identifiant de la commande ne correspond a aucune commande ou que le nom de la colonne passe en parametre ne correspond a aucune colonne de la table commande
     *                      permet d'obtenir les detail (la valeurs d'une colonne souhaite) d'une commande a partir de l'identifiant d'une commande
     *                      ATTENTION : la colonne souhaite doit être de type int (pour les colonnes ayant d'autres types voir les autres methodes obtenirValeursDeStatutCommandeDeLaTableCommande et obtenirValeurDeDateCommandeDeLaTableCommande)
     */


    public int obtenirDetailDeLaTableCOMMANDE(Connection connection, int identifiantCommande, String nomDeLaColonne) throws SQLException {
        String requete = "SELECT " + nomDeLaColonne + " FROM COMMANDE WHERE numCommande = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantCommande);
        ResultSet rs = stmt.executeQuery();
        int result = rs.next() ? rs.getInt(nomDeLaColonne) : -1;
        return result != -1 ? result : -1;
    }

    /**
     * @param connection connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantCommande int servant d'indentifiant de commande
     * @return java.sql.Date representant la valeurs a la colonne DateCommande a partir de l'identifiant d'une commande
     * @throws SQLException renvoie la valeur null si l'identifiant de la commande ne correspond a aucune commmande
     *                      permet d'obtenir les detail (la valeurs d'une colonne souhaite) d'une commande a partir de l'identifiant d'une commande
     *                      ATTENTION : la colonne souhaite doit être de type java.sql.Date (pour les colonnes ayant d'autres types voir les autres methodes obtenirValeursDeStatutCommandeDeLaTableCommande et obtenirDetailDeLaTableCOMMANDE)
     */


    public java.sql.Date obtenirValeurDeDateCommandeDeLaTableCommande(Connection connection, int identifiantCommande) throws SQLException {
        String requete = "SELECT DateCommande FROM COMMANDE WHERE numCommande = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantCommande);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getDate("DateCommande") : null;
    }


    /**
     * @param connection         connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantAdresse int servant d'indentifiant d'adresse
     * @param nomDeLaColonne     String representant le nom de la colonne souhaite
     * @return String representant la valeurs a la colonne demande a partir de l'identifiant d'une commande
     * @throws SQLException renvoie " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     *                      methode complementaire de obtenirDetailDeLaTableCOMMANDE permetant d'obtenir la valeurs de l'attribut "StatutCommande" de la table "COMMANDE" a partir de l'identifiant d'une commande
     */

    public String obtenirValeursDeStatutCommandeDeLaTableCommande(Connection connection, int identifiantAdresse, String nomDeLaColonne) throws SQLException {
        String requete = "SELECT " + nomDeLaColonne + " FROM ADRESSE WHERE idAdresse = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantAdresse);
        ResultSet rs = stmt.executeQuery();
        String result = rs.next() ? rs.getString(nomDeLaColonne) : "null";
        return result != null ? result : " ";
    }

    /**
     * @param connection         connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantAdresse int servant d'indentifiant d'adresse
     * @param nomDeLaColonne     String representant le nom de la colonne souhaite
     * @return String representant la valeurs a la colonne demande a partir de l'identifiant d'une commande
     * @throws SQLException renvoie " " et non null ce qui permet d'obtenir un affichage plus comprehensible dans la vue si la valeurs est null dans la base de donne
     *                      permet d'obtenir les detail (la valeurs d'une colonne souhaite) d'une ville a partir de l'identifiant d'une adresse
     *                      ATTENTION : la colonne souhaite doit être de type String (d'autres methodes sont disponibles pour obtenir les details d'une ville des autre types (int) par exemple : obtenirCodePostalDeVILLE
     */


    public String obtenirDetailDeLaTableVILLE(Connection connection, int identifiantAdresse, String nomDeLaColonne) throws SQLException {
        String requete = "SELECT " + nomDeLaColonne + " FROM VILLE WHERE idVille = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantAdresse);
        ResultSet rs = stmt.executeQuery();
        String result = rs.next() ? rs.getString(nomDeLaColonne) : "null";
        return result != null ? result : " ";
    }


    /**
     * @param connection       connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantVille int servant d'identifiant de ville
     * @return String representant le nom d'une ville a partir de l'identifiant d'une ville ATTENTION si la valeurs est null dans la table la valeur de renvoi " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     * @throws SQLException " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     *                      permet d'obtenir le nom d'une ville a partir de l'identifiant d'une ville
     */

    public String obtenirNomDuneVille(Connection connection, int identifiantVille) throws SQLException {
        String requete = "SELECT NomVille FROM VILLE WHERE idVille = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantVille);
        ResultSet rs = stmt.executeQuery();
        return rs.next() && rs.getString("NomVille") != null ? rs.getString("NomVille") : " ";
    }

    /**
     * @param connection          connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantCommande int servant d'indentifiant de commande
     * @param status              String representant le status vers lequel on souhaite mettre a jour la commande
     * @throws SQLException indiquera dans la console si la requete a echoue
     *                      permet de mettre a jour le status d'une commande a partir de l'identifiant d'une commande
     */

    public void miseAJourDuStatusDeCommande(Connection connection, int identifiantCommande, String status) throws SQLException {
        String requete = "UPDATE COMMANDE SET StatutCommande = ? WHERE numCommande = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setString(1, status);
        stmt.setInt(2, identifiantCommande);
        stmt.executeUpdate();
    }

    /**
     * @param connection         connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantAdresse int servant d'indentifiant d'adresse
     * @return String (plus precisement un parsage d'un int vers un String) representant le numero d'une adresse a partir de l'identifiant d'une adresse ATTENTION si la valeurs est null dans la table la valeur de renvoi " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     * @throws SQLException " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     *                      permet d'obtenir le numero d'une adresse sous format String a partir de l'identifiant d'une adresse, elle est utile a l'affichage d'une adresse dans la vue car la valeur renvoye "brut" par la requete sql est de type int ce qui ne pourrait pas être ajouter dans une Liste de String servant de moyen de stockage d'une adresse complete
     */

    public String obtenirNumeroDeADRESSE(Connection connection, int identifiantAdresse) throws SQLException {
        String requete = "SELECT Numero FROM ADRESSE WHERE idAdresse = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantAdresse);
        ResultSet rs = stmt.executeQuery();
        return rs.next() && rs.getInt("Numero") != 0 ? String.valueOf(rs.getInt("Numero")) : " ";
    }

    /**
     * @param connection         connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantAdresse int servant d'indentifiant d'adresse
     * @return String representant le suffixe d'une adresse a partir de l'identifiant d'une adresse ATTENTION si la valeurs est null dans la table la valeur de renvoi " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     * @throws SQLException " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     *                      permet d'obtenir le suffixe d'une adresse a partir de l'identifiant d'une adresse,
     */

    public String obtenirSuffixeDeADRESSE(Connection connection, int identifiantAdresse) throws SQLException {
        String requete = "SELECT  SuffixeAdresse  FROM ADRESSE WHERE idAdresse = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantAdresse);
        ResultSet rs = stmt.executeQuery();
        return rs.next() && rs.getString("SuffixeAdresse") != null ? rs.getString("SuffixeAdresse") : " ";
    }

    /**
     * @param connection         connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantAdresse int servant d'indentifiant d'adresse
     * @return String representant le nom de la rue d'une adresse a partir de l'identifiant d'une adresse ATTENTION si la valeurs est null dans la table la valeur de renvoi " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     * @throws SQLException " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     *                      permet d'obtenir le nom de la rue d'une adresse a partir de l'identifiant d'une adresse
     */

    public String obtenirNomDeLaRueDeADRESSE(Connection connection, int identifiantAdresse) throws SQLException {
        String requete = "SELECT  NomRue  FROM ADRESSE WHERE idAdresse = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantAdresse);
        ResultSet rs = stmt.executeQuery();
        return rs.next() && rs.getString("NomRue") != null ? rs.getString("NomRue") : " ";
    }

    /**
     * @param connection         connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantAdresse int servant d'indentifiant d'adresse
     * @return String representant le complement d'une adresse a partir de l'identifiant d'une adresse ATTENTION si la valeurs est null dans la table la valeur de  renvoi " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     * @throws SQLException " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     *                      permet d'obtenir le complement d'une adresse a partir de l'identifiant d'une adresse
     */

    public String obtenirComplementDeADRESSE(Connection connection, int identifiantAdresse) throws SQLException {
        String requete = "SELECT  ComplementAdresse  FROM ADRESSE WHERE idAdresse = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantAdresse);
        ResultSet rs = stmt.executeQuery();
        return rs.next() && rs.getString("ComplementAdresse") != null ? rs.getString("ComplementAdresse") : " ";
    }

    /**
     * @param connection         connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantAdresse int servant d'indentifiant d'adresse
     * @return int representant l'identifiant d'une ville a partir de l'identifiant d'une adresse
     * @throws SQLException renvoie la valeur -1 si l'identifiant de l'adresse ne correspond a aucune adresse
     *                      permet d'obtenir l'identifiant d'une ville a partir de l'identifiant d'une adresse
     */

    public int obtenirIdentifantVILLE(Connection connection, int identifiantAdresse) throws SQLException {
        String requete = "SELECT VilleAdresse FROM ADRESSE WHERE idAdresse = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantAdresse);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getInt("VilleAdresse") : -1;
    }

    /**
     * @param connection        connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantClient int servant d'identifiant de client
     * @return int representant l'identifiant d'une adresse a partir de l'identifiant d'un client
     * @throws SQLException renvoie la valeur -1 si l'identifiant du client ne correspond a aucun client
     *                      permet d'obtenir l'identifiant d'une adresse a partir de l'identifiant d'un client
     */

    public int obtenirIdentifantAdresseDeLaTableClient(Connection connection, int identifiantClient) throws SQLException {
        String requete = "SELECT AdresseClient FROM CLIENT WHERE idClient = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantClient);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getInt("AdresseClient") : -1;
    }


    /**
     * @param connection       connexion avec la base de donne (ici elle sera ouverte dans le main et transmise soit par constructeur soit par une methode de transition)
     * @param identifiantVille int servant d'identifiant de ville
     * @return String representant le code postal d'une ville a partir de l'identifiant d'une ville, ATTENTION si la valeurs est null dans la table la valeur de  renvoi " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     * @throws SQLException " " et non null ce qui permet d'obtenir un affichage plus comprehensible  dans la vue si la valeurs est null dans la base de donne
     *                      permet d'obtenir le code postal d'une ville en format String a partir de l'identifiant d'une ville, elle est utile a l'affichage d'une adresse dans la vue car la valeur renvoye "brut" par la requete sql est de type int ce qui ne pourrait pas être ajouter dans une Liste de String servant de moyen de stockage d'une adresse complete
     */
    public String obtenirCodePostalDeVILLE(Connection connection, int identifiantVille) throws SQLException {
        String requete = "SELECT CodePostal FROM VILLE WHERE idVille = ?";
        PreparedStatement stmt = connection.prepareStatement(requete);
        stmt.setInt(1, identifiantVille);
        ResultSet rs = stmt.executeQuery();
        return rs.next() && rs.getInt("CodePostal") != 0 ? String.valueOf(rs.getInt("CodePostal")) : " ";
    }

    /**
     * ALGORITHME DE TRI MEMOISATION (avec le critères suivant : tri par ordre alphabetique des villes pour placer toutes les commandes dans les même ville ensemble)
     *
     * @param connection                 connexion avec la base de donnee
     * @param listDeIdentifantDeCommande liste de int representant d'identifiant de commande
     * @return List<Integer> representant la liste des identifiant de commande triee par ordre alphabetique des villes
     * @throws SQLException indiguera dans la console si la requete a echoue
     */


    public List<Integer> reorgaParEssence_memo(Connection connection, List<Integer> listDeIdentifantDeCommande) throws SQLException {
        Course_modele courseModele = new Course_modele();
        Map<String, List<Integer>> bibliotheque = new HashMap<>();

        for (Integer identifiantDeCommande : listDeIdentifantDeCommande) {
            int identifiantDunClient = courseModele.obtenirIdentifiantDunClient(connection, identifiantDeCommande);
            int identifiantDuneAdresse = courseModele.obtenirIdentifantAdresseDeLaTableClient(connection, identifiantDunClient);
            int identifantVILLE = courseModele.obtenirIdentifantVILLE(connection, identifiantDuneAdresse);
            String nomdDeLaVille = courseModele.obtenirNomDuneVille(connection, identifantVILLE);


            // ici l'approche "memoisation" est utilisee pour
            if (!bibliotheque.containsKey(nomdDeLaVille)) {
                bibliotheque.put(nomdDeLaVille, new ArrayList<>());
            }
            bibliotheque.get(nomdDeLaVille).add(identifiantDeCommande);
        }

        List<String> nouvelleListe = new ArrayList<>(bibliotheque.keySet());
        Collections.sort(nouvelleListe);

        List<Integer> nouvelleListeDeIdentifantDeCommandee = new ArrayList<>();
        for (String nomdDeLaVille : nouvelleListe) {
            nouvelleListeDeIdentifantDeCommandee.addAll(bibliotheque.get(nomdDeLaVille));
        }

        return nouvelleListeDeIdentifantDeCommandee;
    }


}

