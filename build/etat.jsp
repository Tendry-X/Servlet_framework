<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="models.Prevision, java.util.List, java.util.Map" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>État Financier</title>
</head>
<body>
    <h2>État Financier</h2>

    <% 
        String error = (String) request.getAttribute("error");
        if (error != null) { 
    %>
        <p><%= error %></p>
    <% } %>

    <!-- Tableau des prévisions et montants restants -->
    <h3>Liste des Prévisions et Montants Restants</h3>
    <%
        List<Map<String, Object>> etatPrevisions = (List<Map<String, Object>>) request.getAttribute("etatPrevisions");
        if (etatPrevisions != null && !etatPrevisions.isEmpty()) {
    %>
        <table border="1">
            <tr>
                <th>Libellé</th>
                <th>Montant Prévu</th>
                <th>Total Dépensé</th>
                <th>Montant Restant</th>
            </tr>
            <% 
                for (Map<String, Object> etat : etatPrevisions) {
                    Prevision prevision = (Prevision) etat.get("prevision");
                    double totalDepenses = (Double) etat.get("totalDepenses");
                    double reste = (Double) etat.get("reste");
            %>
                <tr>
                    <td><%= prevision.getLibelle() %></td>
                    <td><%= prevision.getMontant() %> Ar</td>
                    <td><%= totalDepenses %> Ar</td>
                    <td><%= reste %> Ar</td>
                </tr>
            <% } %>
        </table>
    <% } else { %>
        <p>Aucune prévision trouvée.</p>
    <% } %>
</body>
</html>