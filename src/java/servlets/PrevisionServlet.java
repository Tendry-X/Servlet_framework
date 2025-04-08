package servlets;

import java.io.IOException;
import java.sql.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Prevision;
import java.util.List;

public class PrevisionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Définir l'encodage pour éviter les problèmes de caractères
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // Récupérer les paramètres du formulaire
        String libelle = request.getParameter("libelle");
        double montant = Double.parseDouble(request.getParameter("montant"));
        Date dateDebut = Date.valueOf(request.getParameter("dateDebut"));
        Date dateFin = Date.valueOf(request.getParameter("dateFin"));

        // Créer un nouvel objet Prevision
        Prevision prevision = new Prevision(0, libelle, montant, dateDebut, dateFin); // id=0 car auto-incrémenté

        try {
            // Sauvegarder la prévision dans la base de données
            if (prevision.save()) {
                // Redirection vers depense.jsp avec un paramètre de succès
               response.sendRedirect("DepenseServlet");
            } else {
                // Redirection avec un message d'erreur
                response.sendRedirect("depense.jsp?error=Erreur+lors+de+l'insertion+de+la+prévision.");
            }
        } catch (Exception e) {
            // Redirection avec un message d'erreur en cas d'exception
            response.sendRedirect("depense.jsp?error=Erreur : " + java.net.URLEncoder.encode(e.getMessage(), "UTF-8"));
            e.printStackTrace();
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Pour gérer les requêtes GET (par exemple, affichage initial)
        try {
            List<Prevision> previsions = new Prevision().findAll();
            request.setAttribute("previsions", previsions);
        } catch (Exception e) {
            request.setAttribute("error", "Erreur lors de la récupération des prévisions : " + e.getMessage());
            e.printStackTrace();
        }

        request.getRequestDispatcher("Prevision.jsp").forward(request, response); // Redirige vers Prevision.jsp pour GET
    }
}