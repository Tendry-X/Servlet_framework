<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="models.Prevision, models.Depense, java.util.List, java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des Dépenses</title>
</head>
<body>
    <h2>Gestion des Dépenses</h2>
    <!-- Formulaire pour ajouter une nouvelle dépense -->
    <h3>Ajouter une Nouvelle Dépense</h3>
    <form action="DepenseServlet" method="post">
        <div class="form-group">
            <label for="libelle">Libellé :</label>
            <input type="text" id="libelle" name="libelle" required>
        </div>
        <div class="form-group">
            <label for="montant">Montant :</label>
            <input type="number" id="montant" name="montant" step="0.01" required>
        </div>
        <div class="form-group">
            <label for="dateDepense">Date de Dépense :</label>
            <input type="date" id="dateDepense" name="dateDepense" required>
        </div>
        <div class="form-group">
            <label for="categorie">Catégorie :</label>
            <input type="text" id="categorie" name="categorie" required>
        </div>
        <div class="form-group">
            <label for="idPrevision">Prévision Associée :</label>
            <select id="idPrevision" name="idPrevision" required>
                <option value="">Sélectionnez une prévision</option>
                <% 
                    List<Prevision> previsions = (List<Prevision>) request.getAttribute("previsions");
                    if (previsions != null) {
                        for (Prevision p : previsions) { 
                %>
                    <option value="<%= p.getIdPrevision() %>"><%= p.getLibelle() %> (Montant: <%= p.getMontant() %> Ar)</option>
                <% 
                        }
                    } 
                %>
            </select>
        </div>
        <button type="submit">Soumettre</button>
    </form>

    <% 
    String message = (String) request.getAttribute("message"); // Changement ici : getAttribute au lieu de getParameter
    if (message != null) { 
%>
    <div class="message success"><%= message %></div>
<% } %>

<% 
    String error = (String) request.getAttribute("error"); // Changement ici : getAttribute au lieu de getParameter
    if (error != null) { 
%>
    <div class="message error"><%= error %></div>
<% } %>
<h1>
    <a href="EtatServlet" class="btn btn-info">Voir l'État des Prévisions</a>

</h1>
    <!-- Liste des dépenses existantes (facultatif, à implémenter si nécessaire) -->

</body>
</html>