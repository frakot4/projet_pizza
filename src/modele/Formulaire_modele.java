package modele;

import java.sql.*;

/**
 * @author Fanatitra RAKOTOMAVO
 */

public class Formulaire_modele {

    /**
     * @param connection connexion à la base de donnee
     * @param courierElectronique  String representant l'adresse de courrier electronique ecrit par l'utilisateur
     * @return le int representant l'identifiant d'un individu
     * @throws SQLException renvoi -1 si l'adresse de courrier electronique n'est pas dans la base de donnee
     * permet d'obtenir l'identifiant d'un individu à partir de son adresse de courrier electronique
     */

    public int verificationMail(Connection connection, String courierElectronique) throws SQLException {
        String query = "SELECT idIndividu FROM INDIVIDU WHERE AdresseMail = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setString(1, courierElectronique);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getInt("idIndividu") : -1;
    }

    /**
     * @param connection connexion à la base de donnee
     * @param identifiant int representant l'identifiant d'un individu
     * @return true si l'individu est un livreur, false sinon
     * @throws SQLException renvoi -1 si l'identifiant n'est pas dans la base de donnee
     * permet de verifier si un individu est un livreur à partir de son identifiant
     */

    public boolean verificationLivreur(Connection connection, int identifiant) throws SQLException {
        String query = "SELECT IndividuLivreur FROM LIVREUR WHERE IndividuLivreur = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiant);
        ResultSet rs = stmt.executeQuery();
        return rs.next();
    }

    /**
     * @param connection connexion à la base de donnee
     * @param identifiant int representant l'identifiant d'un individu
     * @return true si le livreur est disponible, false sinon
     * @throws SQLException renvoi -1 si l'identifiant n'est pas dans la base de donnee
     * permet de verifier si un livreur est disponible à partir de son identifiant
     */

    public boolean verificationDisponibilite(Connection connection, int identifiant) throws SQLException {
        String query = "SELECT DisponibiliteLivreur FROM LIVREUR WHERE IndividuLivreur = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, identifiant);
        ResultSet rs = stmt.executeQuery();
        return rs.next() && rs.getString("DisponibiliteLivreur").equals("Disponible");
    }

    /**
     * @param connection connexion à la base de donnee
     * @param courierElectronique String representant l'adresse de courrier electronique ecrit par l'utilisateur
     * @param motDePasse String representant le mot de ecrit par l'utilisateur
     * @return true si le mot de passe est correct, false sinon
     * @throws SQLException renvoi -1 si le mot de passe n'est pas celui correspondant à l'adresse de courrier electronique
     * permet de verifier si le mot de passe entre par l'utilisateur est correct
     */

    public boolean validationMdp(Connection connection, String courierElectronique, String motDePasse) throws SQLException {
        String query = "SELECT MotDePasse FROM INDIVIDU WHERE AdresseMail = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setString(1, courierElectronique);
        ResultSet rs = stmt.executeQuery();
        return rs.next() && rs.getString("MotDePasse").equals(motDePasse);
    }
}