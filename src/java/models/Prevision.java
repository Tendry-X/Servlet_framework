package models;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import connect.Connexion;

public class Prevision extends BaseObject<Prevision> {

    private int idPrevision;
    private String libelle;
    private double montant;
    private Date dateDebut;
    private Date dateFin;

    public Prevision() {
    }

    public Prevision(int idPrevision, String libelle, double montant, Date dateDebut, Date dateFin) {
        this.idPrevision = idPrevision;
        this.libelle = libelle;
        this.montant = montant;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }

    public int getIdPrevision() {
        return idPrevision;
    }

    public void setIdPrevision(int idPrevision) {
        this.idPrevision = idPrevision;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    // Vérification de la contrainte CHK (date_fin > date_debut) avant sauvegarde
    private boolean isValidDates() {
        if (dateDebut == null || dateFin == null) {
            return false;
        }
        return dateFin.after(dateDebut);
    }

    @Override
    public Boolean save() throws Exception {
        if (!isValidDates()) {
            throw new Exception("La date de fin doit être postérieure à la date de début.");
        }

        try (Connection conn = Connexion.openConnection();
             PreparedStatement pstmt = conn.prepareStatement("INSERT INTO prevision (libelle, montant, date_debut, date_fin) VALUES (?, ?, ?, ?)")) {
            pstmt.setString(1, this.libelle);
            pstmt.setDouble(2, this.montant);
            pstmt.setDate(3, new java.sql.Date(this.dateDebut.getTime()));
            pstmt.setDate(4, new java.sql.Date(this.dateFin.getTime()));
            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;
        } catch (Exception e) {
            throw new Exception("Erreur lors de l'insertion de la prévision : " + e.getMessage());
        }
    }

    @Override
    public List<Prevision> findAll() throws Exception {
        List<Prevision> previsions = new ArrayList<>();
        try (Connection conn = Connexion.openConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM prevision")) {
            while (rs.next()) {
                previsions.add(new Prevision(
                    rs.getInt("id_prevision"),
                    rs.getString("libelle"),
                    rs.getDouble("montant"),
                    rs.getDate("date_debut"),
                    rs.getDate("date_fin")
                ));
            }
        } catch (Exception e) {
            throw new Exception("Erreur lors de la récupération des prévisions : " + e.getMessage());
        }
        return previsions;
    }

    @Override
    public Prevision getById(int idPrevision) throws Exception {
        try (Connection conn = Connexion.openConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM prevision WHERE id_prevision = ?")) {
            pstmt.setInt(1, idPrevision);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Prevision(
                        rs.getInt("id_prevision"),
                        rs.getString("libelle"),
                        rs.getDouble("montant"),
                        rs.getDate("date_debut"),
                        rs.getDate("date_fin")
                    );
                } else {
                    return null;
                }
            }
        } catch (Exception e) {
            throw new Exception("Erreur lors de la récupération de la prévision : " + e.getMessage());
        }
    }

    @Override
    public Boolean update() throws Exception {
        if (!isValidDates()) {
            throw new Exception("La date de fin doit être postérieure à la date de début.");
        }

        try (Connection conn = Connexion.openConnection();
             PreparedStatement pstmt = conn.prepareStatement("UPDATE prevision SET libelle = ?, montant = ?, date_debut = ?, date_fin = ? WHERE id_prevision = ?")) {
            pstmt.setString(1, this.libelle);
            pstmt.setDouble(2, this.montant);
            pstmt.setDate(3, new java.sql.Date(this.dateDebut.getTime()));
            pstmt.setDate(4, new java.sql.Date(this.dateFin.getTime()));
            pstmt.setInt(5, this.idPrevision);
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (Exception e) {
            throw new Exception("Erreur lors de la mise à jour de la prévision : " + e.getMessage());
        }
    }

    @Override
    public Boolean remove() throws Exception {
        try (Connection conn = Connexion.openConnection();
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM prevision WHERE id_prevision = ?")) {
            pstmt.setInt(1, this.idPrevision);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (Exception e) {
            throw new Exception("Erreur lors de la suppression de la prévision : " + e.getMessage());
        }
    }
}