<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Page de Connexion</title>

</head>
<body>
    <div class="login-container">
        <h2>Connexion</h2>
        <h1>Nom Utilisateur:servlet</h1>
        <h1>Mot de passe :examen</h1>
        
        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="error-message">
                <%= request.getAttribute("errorMessage") %>
            </div>
        <% } %>
        
        <form action="AuthServlet" method="POST">
            
                <label for="username">Nom d'utilisateur:</label>
                <input type="text" id="username" name="username" required>
          
            <p> <label for="password">Mot de passe:</label>
                <input type="password" id="password" name="password" required></p>
               
            <button type="submit">Se connecter</button>
        </form>
    </div>
</body>
</html>