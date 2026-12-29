
package edu.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

public class User {

    // atributi koje svaki korisnik ima
    @BsonId
    private ObjectId id;
    private String username;
    private String passwordHash;
    private String role;
    private boolean active;

    // prazan konstruktor koji je potreban MongoDB-u
    public User() {}

    // konstruktor preko kojeg dodjeljujemo podatke korisniku
    public User(String username, String passwordHash, String role, boolean active) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.active = active;
    }

    // getteri sluze da uzmemo vrijednost atributa
    // setteri sluze da promijenimo vrijednost atributa

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // ovdje vracamo podatke o korisniku kao tekst
    @Override
    public String toString() {
        return "User{id=" + id + ", username='" + username +
                "', role='" + role + "', active=" + active + "}";
    }
}
