package servlets;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Depense;
import models.Prevision;

public class EtatServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Récupérer toutes les prévisions
            List<Prevision> previsions = new Prevision().findAll();
            
            // Créer une map pour stocker le montant total des dépenses pour chaque prévision
            Map<Integer, Double> depensesParPrevision = new HashMap<>();
            
            // Récupérer toutes les dépenses
            List<Depense> depenses = new Depense().findAll();
            
            // Calculer le total des dépenses pour chaque prévision
            for (Depense depense : depenses) {
                int idPrevision = depense.getIdPrevision();
                double montant = depense.getMontant();
                
                // Ajouter le montant au total existant, ou initialiser à ce montant si c'est la première dépense
                depensesParPrevision.put(idPrevision, 
                    depensesParPrevision.getOrDefault(idPrevision, 0.0) + montant);
            }
            
            // Calculer le reste pour chaque prévision
            List<Map<String, Object>> etatPrevisions = new ArrayList<>();
            for (Prevision prevision : previsions) {
                Map<String, Object> etatPrevision = new HashMap<>();
                etatPrevision.put("prevision", prevision);
                
                // Calculer le montant total des dépenses pour cette prévision
                double totalDepenses = depensesParPrevision.getOrDefault(prevision.getIdPrevision(), 0.0);
                etatPrevision.put("totalDepenses", totalDepenses);
                
                // Calculer le reste
                double reste = prevision.getMontant() - totalDepenses;
                etatPrevision.put("reste", reste);
                
                etatPrevisions.add(etatPrevision);
            }
            
            // Placer les données dans la requête
            request.setAttribute("etatPrevisions", etatPrevisions);
            
        } catch (SQLException e) {
            request.setAttribute("error", "Erreur lors de la récupération des données : " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            request.setAttribute("error", "Une erreur inattendue s'est produite : " + e.getMessage());
            e.printStackTrace();
        }
        
        // Rediriger vers la page d'état
        request.getRequestDispatcher("etat.jsp").forward(request, response);
    }
}