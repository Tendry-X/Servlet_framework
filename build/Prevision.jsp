<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="models.Prevision, java.util.List, java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Gestion des Prévisions</title>
</head>
<body>
    <h2>Gestion des Prévisions</h2>

    <!-- Formulaire pour ajouter une nouvelle prévision -->
    <h3>Ajouter une Nouvelle Prévision</h3>
    <form action="PrevisionServlet" method="post">
        <p>
        Libellé: <input type="text" name="libelle" required>

        </p>
        <p>
        Montant: <input type="number" name="montant" step="0.01" required>

        </p>
        <p>
        Date de Début: <input type="date" name="dateDebut" required>

        </p>
        <p>
        Date de Fin: <input type="date" name="dateFin" required>

        </p>
        <button type="submit">Soumettre</button>
    </form>

    <% 
        String message = (String) request.getAttribute("message");
        if (message != null) { 
    %>
        <p><%= message %></p>
    <% } %>

    <% 
        String error = (String) request.getAttribute("error");
        if (error != null) { 
    %>
        <p><%= error %></p>
    <% } %>

    <!-- Liste des prévisions existantes -->
    <h3>Liste des Prévisions</h3>
    <%
        List<Prevision> previsions = (List<Prevision>) request.getAttribute("previsions");
        if (previsions != null && !previsions.isEmpty()) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    %>
      
    <% } else { %>
        <p>Aucune prévision trouvée.</p>
    <% } %>
</body>
</html>