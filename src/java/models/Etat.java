package models;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import connect.Connexion;
// import connect.BaseObject;

public class Etat extends BaseObject<Etat> {

    private int idEtat;
    private int mois;
    private int annee;
    private double totalPrevu;
    private double totalDepense;
    private double solde; // Généré automatiquement dans la base, mais inclus ici pour lisibilité

    public Etat() {
    }

    public Etat(int idEtat, int mois, int annee, double totalPrevu, double totalDepense) {
        this.idEtat = idEtat;
        this.mois = mois;
        this.annee = annee;
        this.totalPrevu = totalPrevu;
        this.totalDepense = totalDepense;
        this.solde = totalPrevu - totalDepense; // Calculé comme dans la table
    }

    public int getIdEtat() {
        return idEtat;
    }

    public void setIdEtat(int idEtat) {
        this.idEtat = idEtat;
    }

    public int getMois() {
        return mois;
    }

    public void setMois(int mois) {
        this.mois = mois;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public double getTotalPrevu() {
        return totalPrevu;
    }

    public void setTotalPrevu(double totalPrevu) {
        this.totalPrevu = totalPrevu;
        this.solde = this.totalPrevu - this.totalDepense; // Mettre à jour le solde
    }

    public double getTotalDepense() {
        return totalDepense;
    }

    public void setTotalDepense(double totalDepense) {
        this.totalDepense = totalDepense;
        this.solde = this.totalPrevu - this.totalDepense; // Mettre à jour le solde
    }

    public double getSolde() {
        return solde;
    }

    @Override
    public Boolean save() throws Exception {
        try (Connection conn = Connexion.openConnection();
             PreparedStatement pstmt = conn.prepareStatement("INSERT INTO etat (mois, annee, total_prevu, total_depense) VALUES (?, ?, ?, ?)")) {
            pstmt.setInt(1, this.mois);
            pstmt.setInt(2, this.annee);
            pstmt.setDouble(3, this.totalPrevu);
            pstmt.setDouble(4, this.totalDepense);
            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;
        } catch (Exception e) {
            throw new Exception("Erreur lors de l'insertion de l'état : " + e.getMessage());
        }
    }

    @Override
    public List<Etat> findAll() throws Exception {
        List<Etat> etats = new ArrayList<>();
        try (Connection conn = Connexion.openConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM etat")) {
            while (rs.next()) {
                etats.add(new Etat(
                    rs.getInt("id_etat"),
                    rs.getInt("mois"),
                    rs.getInt("annee"),
                    rs.getDouble("total_prevu"),
                    rs.getDouble("total_depense")
                ));
            }
        } catch (Exception e) {
            throw new Exception("Erreur lors de la récupération des états : " + e.getMessage());
        }
        return etats;
    }

    @Override
    public Etat getById(int idEtat) throws Exception {
        try (Connection conn = Connexion.openConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM etat WHERE id_etat = ?")) {
            pstmt.setInt(1, idEtat);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Etat(
                        rs.getInt("id_etat"),
                        rs.getInt("mois"),
                        rs.getInt("annee"),
                        rs.getDouble("total_prevu"),
                        rs.getDouble("total_depense")
                    );
                } else {
                    return null;
                }
            }
        } catch (Exception e) {
            throw new Exception("Erreur lors de la récupération de l'état : " + e.getMessage());
        }
    }

    @Override
    public Boolean update() throws Exception {
        try (Connection conn = Connexion.openConnection();
             PreparedStatement pstmt = conn.prepareStatement("UPDATE etat SET mois = ?, annee = ?, total_prevu = ?, total_depense = ? WHERE id_etat = ?")) {
            pstmt.setInt(1, this.mois);
            pstmt.setInt(2, this.annee);
            pstmt.setDouble(3, this.totalPrevu);
            pstmt.setDouble(4, this.totalDepense);
            pstmt.setInt(5, this.idEtat);
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (Exception e) {
            throw new Exception("Erreur lors de la mise à jour de l'état : " + e.getMessage());
        }
    }

    @Override
    public Boolean remove() throws Exception {
        try (Connection conn = Connexion.openConnection();
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM etat WHERE id_etat = ?")) {
            pstmt.setInt(1, this.idEtat);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (Exception e) {
            throw new Exception("Erreur lors de la suppression de l'état : " + e.getMessage());
        }
    }
}