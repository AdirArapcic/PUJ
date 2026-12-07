package pawpal;

import javax.swing.*;
//6.3
public class Main {
    // Glavna metoda iz koje pokrecemo nasu aplikaciju.
    // Napravljena po primjeru iz finance app vjezbe.
    public static void main(String[] args) {

        // Kreiranje glavnog prozora nase aplikacije
        // i dodavanje naziva PawPal Kartoteka.
        JFrame frame = new JFrame("PawPal Kartoteka");
        // Ovdje kreiramo objekat klase PawPalForm i pomocu
        // getMainPanel uzimamo panel sa svim nasim GUI komponentama
        // i postavljamo ga u prozor aplikacije.
        frame.setContentPane(new PawPalForm().getMainPanel());
        // Kada korisnik zatvori prozor onda se gasi i program.
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Postavljanje sirine i visine prozora aplikacije.
        frame.setSize(700, 600);
        // Prikazivanje prozora nakon sto smo sve postavili.
        frame.setVisible(true);

    }
}
