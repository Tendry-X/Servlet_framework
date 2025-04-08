package models;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import connect.Connexion;


public class Depense extends BaseObject<Depense> {

    private int idDepense;
    private int idPrevision;
    private String libelle;
    private double montant;
    private Date dateDepense;
    private String categorie;

    public Depense() {
    }

    public Depense(int idDepense, int idPrevision, String libelle, double montant, Date dateDepense, String categorie) {
        this.idDepense = idDepense;
        this.idPrevision = idPrevision;
        this.libelle = libelle;
        this.montant = montant;
        this.dateDepense = dateDepense;
        this.categorie = categorie;
    }

    public int getIdDepense() {
        return idDepense;
    }

    public void setIdDepense(int idDepense) {
        this.idDepense = idDepense;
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

    public Date getDateDepense() {
        return dateDepense;
    }

    public void setDateDepense(Date dateDepense) {
        this.dateDepense = dateDepense;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    @Override
    public Boolean save() throws Exception {
        try (Connection conn = Connexion.openConnection();
             PreparedStatement pstmt = conn.prepareStatement("INSERT INTO depense (id_prevision, libelle, montant, date_depense, categorie) VALUES (?, ?, ?, ?, ?)")) {
            pstmt.setInt(1, this.idPrevision);
            pstmt.setString(2, this.libelle);
            pstmt.setDouble(3, this.montant);
            pstmt.setDate(4, new java.sql.Date(this.dateDepense.getTime()));
            pstmt.setString(5, this.categorie);
            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;
        } catch (Exception e) {
            throw new Exception("Erreur lors de l'insertion de la dépense : " + e.getMessage());
        }
    }

    @Override
    public List<Depense> findAll() throws Exception {
        List<Depense> depenses = new ArrayList<>();
        try (Connection conn = Connexion.openConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM depense")) {
            while (rs.next()) {
                depenses.add(new Depense(
                    rs.getInt("id_depense"),
                    rs.getInt("id_prevision"),
                    rs.getString("libelle"),
                    rs.getDouble("montant"),
                    rs.getDate("date_depense"),
                    rs.getString("categorie")
                ));
            }
        } catch (Exception e) {
            throw new Exception("Erreur lors de la récupération des dépenses : " + e.getMessage());
        }
        return depenses;
    }

    @Override
    public Depense getById(int idDepense) throws Exception {
        try (Connection conn = Connexion.openConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM depense WHERE id_depense = ?")) {
            pstmt.setInt(1, idDepense);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Depense(
                        rs.getInt("id_depense"),
                        rs.getInt("id_prevision"),
                        rs.getString("libelle"),
                        rs.getDouble("montant"),
                        rs.getDate("date_depense"),
                        rs.getString("categorie")
                    );
                } else {
                    return null;
                }
            }
        } catch (Exception e) {
            throw new Exception("Erreur lors de la récupération de la dépense : " + e.getMessage());
        }
    }

    @Override
    public Boolean update() throws Exception {
        try (Connection conn = Connexion.openConnection();
             PreparedStatement pstmt = conn.prepareStatement("UPDATE depense SET id_prevision = ?, libelle = ?, montant = ?, date_depense = ?, categorie = ? WHERE id_depense = ?")) {
            pstmt.setInt(1, this.idPrevision);
            pstmt.setString(2, this.libelle);
            pstmt.setDouble(3, this.montant);
            pstmt.setDate(4, new java.sql.Date(this.dateDepense.getTime()));
            pstmt.setString(5, this.categorie);
            pstmt.setInt(6, this.idDepense);
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (Exception e) {
            throw new Exception("Erreur lors de la mise à jour de la dépense : " + e.getMessage());
        }
    }

    @Override
    public Boolean remove() throws Exception {
        try (Connection conn = Connexion.openConnection();
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM depense WHERE id_depense = ?")) {
            pstmt.setInt(1, this.idDepense);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (Exception e) {
            throw new Exception("Erreur lors de la suppression de la dépense : " + e.getMessage());
        }
    }
}