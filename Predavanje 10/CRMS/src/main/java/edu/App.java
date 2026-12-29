
package edu;

import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class App {

    public static void main(String[] args) {

        // povezujemo se sa nasom bazom preko prethodne klase
        MongoDatabase db = MongoDBConnection.getDatabase();

        // dodajemo jedan dokument u kolekciju test da provjerimo radi li baza
        db.getCollection("test").insertOne(new Document("poruka", "Veza radi"));

        // brojimo koliko dokumenata imamo u kolekciji
        long broj = db.getCollection("test").countDocuments();
        System.out.println("Dokumenata u kolekciji 'test': " + broj);

        // ovdje hashiramo lozinku 1234
        String hash = PasswordUtil.hashPassword("1234");
        System.out.println("Hash: " + hash);

        // provjeravamo jednu tacnu i jednu netacnu lozinku
        System.out.println("Tacna lozinka: " + PasswordUtil.checkPassword("1234", hash));
        System.out.println("Netacna lozinka: " + PasswordUtil.checkPassword("4321", hash));

        // brisemo testnu kolekciju i zatvaramo vezu
        db.getCollection("test").drop();
        MongoDBConnection.closeConnection();
    }
}
