
package edu;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    // ovdje hashiramo lozinku da se ona ne cuva kao obican tekst u bazi
    public static String hashPassword(String plainTextPassword) {
        return BCrypt.hashpw(plainTextPassword, BCrypt.gensalt(12));
    }

    // provjeravamo da li je unesena lozinka tacna
    public static boolean checkPassword(String plainTextPassword, String hashedPassword) {
        try {
            return BCrypt.checkpw(plainTextPassword, hashedPassword);
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid hashed password: " + e.getMessage());
            return false;
        }
    }
}
