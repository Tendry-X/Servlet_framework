package servlets;

import java.io.IOException;
import java.sql.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Depense;
import models.Prevision;

public class DepenseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Récupérer toutes les prévisions pour la liste déroulante
        try {
            List<Prevision> previsions = new Prevision().findAll();
            request.setAttribute("previsions", previsions);

            // Récupérer toutes les dépenses pour l'affichage
            List<Depense> depenses = new Depense().findAll();
            request.setAttribute("depenses", depenses);
        } catch (Exception e) {
            request.setAttribute("error", "Erreur lors de la récupération des données : " + e.getMessage());
            e.printStackTrace();
        }

        request.getRequestDispatcher("depense.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // Récupérer les paramètres du formulaire
        String libelle = request.getParameter("libelle");
        double montant = Double.parseDouble(request.getParameter("montant"));
        Date dateDepense = Date.valueOf(request.getParameter("dateDepense"));
        String categorie = request.getParameter("categorie");
        int idPrevision = Integer.parseInt(request.getParameter("idPrevision"));

        // Vérifier le montant de la prévision
        try {
            Prevision prevision = new Prevision().getById(idPrevision);
            if (prevision == null) {
                request.setAttribute("error", "Aucune prévision trouvée avec cet ID.");
            } else if (montant > prevision.getMontant()) {
                request.setAttribute("error", "Le montant de la dépense dépasse le montant prévu (" + prevision.getMontant() + " Ar).");
            } else {
                // Créer une nouvelle dépense
                Depense depense = new Depense(0, idPrevision, libelle, montant, dateDepense, categorie);

                // Sauvegarder la dépense
                if (depense.save()) {
                    request.setAttribute("message", "Dépense insérée avec succès !");
                } else {
                    request.setAttribute("error", "Erreur lors de l'insertion de la dépense.");
                }
            }
        } catch (Exception e) {
            request.setAttribute("error", "Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        // Récupérer toutes les prévisions et dépenses pour mise à jour
        try {
            List<Prevision> previsions = new Prevision().findAll();
            request.setAttribute("previsions", previsions);

            List<Depense> depenses = new Depense().findAll();
            request.setAttribute("depenses", depenses);
        } catch (Exception e) {
            request.setAttribute("error", "Erreur lors de la récupération des données : " + e.getMessage());
            e.printStackTrace();
        }

        // Rediriger vers depense.jsp
        request.getRequestDispatcher("depense.jsp").forward(request, response);
    }
}