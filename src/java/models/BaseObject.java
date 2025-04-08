package models;

import java.util.List;
import connect.Connexion;

public abstract class BaseObject<T> {
    // public int id;

    public abstract Boolean save() throws Exception;
    public abstract List<T> findAll() throws Exception; 
    public abstract Boolean update() throws Exception;
    public abstract Boolean remove() throws Exception;
    public abstract T getById(int id) throws Exception; 
}