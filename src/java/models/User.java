package com.example.models;
import connect.Connexion;

public class User {
    private String username;
    private String password;
    
    public User() {}
    
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
    
    // Getters et Setters
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    // Méthode pour vérifier les credentials
    public boolean isValid() {
        // En réalité, vous devriez vérifier dans une base de données
        // Ceci est juste pour l'exemple
        return "admin".equals(username) && "admin123".equals(password);
    }
}