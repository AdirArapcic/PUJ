package pawpal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

// Klasa u kojoj se nalazi logika naseg grafickog interfejsa.
// Ovdje odredjujemo sta ce se desiti kada korisnik klikne
// na neko od dugmadi koja smo napravili u GUI designeru.
public class PawPalForm {
    // Glavni panel u kojem se nalaze ostale GUI komponente.
    private JPanel mainPanel;
    // JLabel koristimo za prikazivanje teksta u aplikaciji,
    // kao sto su naziv aplikacije, nazivi polja i statistika.
    private JLabel titleLabel;
    private JLabel JLabelName;
    private JLabel JLabelAge;
    private JLabel JLabelBreed;
    private JLabel JLabelState;
    // Tekstualna polja preko kojih korisnik unosi
    // ime, dob i pasminu psa.
    private JTextField nameField;
    private JTextField ageField;
    private JTextField breedField;
    // ComboBox nam omogucava da korisnik odabere jednu
    // od ponudjenih opcija za status i velicinu psa.
    private JComboBox<String> statusCombo;
    private JComboBox<String> sizeCombo;
    // Dugmad koja smo napravili u GUI designeru.
    // Za svako dugme cemo ispod napraviti logiku
    // sta ce ono raditi kada ga korisnik klikne.
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton exportButton;
    private JButton clearButton;
    private JButton adoptButton;
    // Dodatni panel u kojem se nalaze dugmad i statistika.
    private JPanel buttonPanel;
    // Ove labele koristimo za prikazivanje br. svih pasa,
    // pasa u sklonistu i udomljenih pasa.
    private JLabel totalLabel;
    private JLabel shelterLabel;
    private JLabel adoptedLabel;
    // Tabela u kojoj cemo prikazivati podatke svih pasa iz baze.
    private JTable dogTable;
    // Dugme za ucitavanje podataka odabranog psa.
    private JButton loadButton;
    // 6.1 Preko objekta manager mozemo pristupiti metodama
    // iz klase DogManager za dodavanje, citanje,
    // azuriranje i brisanje pasa iz baze.
    private DogManager manager;
    // Lista u kojoj cuvamo objekte pasa koje smo ucitali iz baze.
    // Redoslijed pasa u listi odgovara redoslijedu u tabeli,
    // tako da mozemo pronaci psa kojeg korisnik odabere.
    private ArrayList<Dog> list;
    // Pamti koji red iz tabele smo prethodno ucitali u polja.
    //8.1 varijable
    private int loadedRow = -1;
    private int adoptRow = -1;
    private int deleteRow = -1;
    private int updateRow = -1;

    // Koristimo -1 jer redovi u tabeli pocinju od 0.
    // Znaci -1 nam predstavlja da jos nismo zapamtili ni jedan red.

    // 6.4 Kreiranje konstruktora forme po principu iz finance app.
    // Prilikom pokretanja forme pristupamo bazi,
    // ucitavamo sve pse u tabelu i prikazujemo statistiku.
    public PawPalForm() {
        // Kreiramo objekat DogManager i tako se poziva njegov konstruktor
        // koji pristupa bazi i provjerava da li imamo pocetne pse.
        manager = new DogManager();

        // Pozivamo nase metode za ucitavanje pasa u tabelu
        // i brojanje pasa odmah nakon pokretanja aplikacije.
        loadDataIntoTable();
        updateSummary();
//
        // 7.1 Ovdje pravimo logiku za dugme Upisi psa.
        // Kod unutar ovog ActionListenera ce se izvrsavati
        // svaki put kada korisnik klikne na to dugme.
        addButton.addActionListener(e -> {
            // Ponistavamo prethodne potvrde drugih dugmadi
            // jer korisnik sada zeli dodati novog psa.
            deleteRow = -1;
            updateRow = -1;
            adoptRow = -1;
            // 7.2 Koristimo try jer postoji mogucnost da korisnik
            // unese tekst umjesto broja u polje za dob psa.
            try {
                // Pomocu getText uzimamo podatke koje je korisnik unio.
                // Za dob koristimo parseInt jer nam getText vraca String,
                // a dob psa treba da bude int.
                // Pomocu getSelectedItem uzimamo status i velicinu iz ComboBoxa.
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String breed = breedField.getText();
                String status = (String) statusCombo.getSelectedItem();
                String size = (String) sizeCombo.getSelectedItem();

                // 7.3 Ovdje provjeravamo da li je ime ili pasmina prazna.
                // Koristimo || jer je dovoljno da je samo jedno polje prazno.
                // Ako je uslov ispunjen prikazujemo poruku i pomocu return
                // prekidamo dalje izvrsavanje ovog dugmeta.
                if (name.isEmpty() || breed.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Ime i pasmina ne mogu biti prazni!");
                    return;
                }

                // Jos jedna provjera gdje ne dozvoljavamo korisniku
                // da unese negativnu dob psa.
                if (age < 0) {
                    JOptionPane.showMessageDialog(null,
                            "Dob ne moze biti negativna!");
                    return;
                }

                // 7.4 Nakon sto smo provjerili podatke kreiramo objekat psa.
                // Ovdje pozivamo konstruktor iz klase Dog i saljemo mu
                // sve podatke koje je korisnik prethodno unio.
                Dog d = new Dog(name, age, breed, status, size);

                // 7.5 Objekat psa kojeg smo upravo napravili saljemo metodi
                // addDog iz klase DogManager koja ce ga pretvoriti
                // u dokument i spremiti u nasu mongodb bazu.
                manager.addDog(d);

                // 7.6 Posto sada imamo novog psa u bazi moramo ponovo
                // ucitati tabelu i izracunati statistiku da bi se
                // novi pas odmah prikazao korisniku.
                loadDataIntoTable();
                updateSummary();

                // 7.7 Praznimo tekstualna polja nakon dodavanja psa
                // da bi korisnik mogao unijeti podatke za sljedeceg psa.
                nameField.setText("");
                ageField.setText("");
                breedField.setText("");

            // 7.8.Ako parseInt ne moze pretvoriti uneseni tekst u broj
            // onda dolazimo do ovog catch bloka i prikazujemo gresku.
            // Isti princip kao u finance app vjezbi.
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Dob mora biti cijeli broj!");
            }
        });
        // 8.7 Dugme koje koristimo za ciscenje trenutnog unosa
        // ili ako korisnik zeli odustati od neke operacije.
        clearButton.addActionListener(e -> {
            // Sve prethodno zapamcene potvrde vracamo na -1
            // tako da vise nisu aktivne.
            deleteRow = -1;
            updateRow = -1;
            adoptRow = -1;
            // Pomocu setText postavljamo prazan tekst u polja
            // za ime, dob i pasminu psa.
            nameField.setText("");
            ageField.setText("");
            breedField.setText("");
            // Ponistavamo prethodno ucitani red jer smo ocistili
            // podatke psa iz tekstualnih polja.
            loadedRow = -1;
        });
        // 8.2 Ovo dugme nam sluzi da podatke psa kojeg odaberemo
        // u tabeli prebacimo u polja za unos da bi ih mogli mijenjati.
        loadButton.addActionListener(e -> {
            // Ponistavamo prethodne potvrde jer ucitavamo podatke psa.
            deleteRow = -1;
            updateRow = -1;
            adoptRow = -1;

            // Pomocu getSelectedRow uzimamo broj reda koji je korisnik
            // odabrao u tabeli i spremamo ga u varijablu row.
            // Ako korisnik nije odabrao ni jedan red onda dobijamo -1.
            int row = dogTable.getSelectedRow();

            // 8.3 Provjera da li je korisnik uopste odabrao psa.
            // Ako nije onda prikazujemo poruku i ne nastavljamo dalje.
            if (row == -1) {
                JOptionPane.showMessageDialog(null,
                        "Prvo odaberite psa!");
                return;
            }

            // 8.4 Posto su psi u listi istim redoslijedom kao u tabeli,
            // pomocu get(row) uzimamo objekat psa koji se nalazi
            // na tom mjestu u listi i spremamo ga u d.
            Dog d = list.get(row);

            // 8.5 Pomocu getter metoda iz Dog klase uzimamo podatke psa,
            // a pomocu setText ih prikazujemo u tekstualnim poljima.
            // Kod dobi dodajemo "" jer setText prima String, a ne int.
            nameField.setText(d.getName());
            ageField.setText("" + d.getAge());
            breedField.setText(d.getBreed());
            // Ovdje postavljamo status i velicinu ucitanog psa
            // u odgovarajuce ComboBoxove.
            statusCombo.setSelectedItem(d.getStatus());
            sizeCombo.setSelectedItem(d.getSize());

            // 8.6 Pamtimo koji smo red ucitali da bi kasnije prilikom
            // azuriranja provjerili da li mijenjamo istog psa.
            loadedRow = row;
        });

        // 9.5Dugme za mijenjanje postojecih podataka psa.
        // Prvo moramo ucitati psa, promijeniti podatke koje zelimo
        // i onda potvrditi azuriranje.
        updateButton.addActionListener(e -> {
            // Ponistavamo potvrde brisanja i udomljavanja,
            // zatim uzimamo trenutno odabrani red iz tabele.
            deleteRow = -1;
            adoptRow = -1;
            int row = dogTable.getSelectedRow();

            // Provjeravamo da li je pas odabran i da li je to isti
            // pas kojeg smo prethodno ucitali u polja.
            // Ovo radimo da ne bi slucajno ucitali jednog psa,
            // a zatim azurirali drugog njegovim podacima.
            if (row == -1 || row != loadedRow) {
                updateRow = -1;
                JOptionPane.showMessageDialog(null,
                        "Prvo odaberite i ucitajte psa!");
                return;
            }

            // 9.6 Kao i kod dodavanja psa uzimamo podatke iz polja,
            // samo sto sada ove podatke koristimo za mijenjanje
            // vec postojeceg psa u bazi.
            try {
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String breed = breedField.getText();
                String status = (String) statusCombo.getSelectedItem();
                String size = (String) sizeCombo.getSelectedItem();

                // Koristimo iste provjere kao kod dodavanja psa
                // da ne bi mogli azurirati psa sa praznim imenom,
                // praznom pasminom ili negativnom dobi.
                if (name.isEmpty() || breed.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Ime i pasmina ne mogu biti prazni!");
                    return;
                }

                if (age < 0) {
                    JOptionPane.showMessageDialog(null,
                            "Dob ne moze biti negativna!");
                    return;
                }

                // 9.7 Uzimamo postojeci objekat psa iz liste jer nam
                // je potreban njegov ID za pronalazak dokumenta u bazi.
                Dog d = list.get(row);

                // 9.8 Pri prvom kliku updateRow nije jednak odabranom redu.
                // Tada pamtimo taj red, prikazujemo poruku i pomocu return
                // prekidamo izvrsavanje prije nego sto promijenimo bazu.
                // Kada korisnik ponovo klikne na istom redu uslov vise
                // nije ispunjen i program nastavlja sa azuriranjem.
                if (updateRow != row) {
                    updateRow = row;
                    JOptionPane.showMessageDialog(null,
                            "Ponovo kliknite Azuriraj za potvrdu!");
                    return;
                }

                // 9.9 Nakon potvrde vracamo updateRow na -1
                // da bi za sljedece azuriranje opet trebala potvrda.
                updateRow = -1;
                // 9.10Pozivamo updateDog metodu iz DogManager klase.
                // Saljemo ID postojeceg psa i sve nove podatke iz polja.
                // Metoda nam vraca true ili false sto spremamo u updated.
                boolean updated = manager.updateDog(
                        d.getId(), name, age, breed, status, size);

                // Ako je metoda vratila true znaci da je dokument
                // psa pronadjen, pa ponovo ucitavamo tabelu i statistiku.
                if (updated) {
                    loadDataIntoTable();
                    updateSummary();

                    // Nakon azuriranja praznimo tekstualna polja
                    // i prikazujemo poruku korisniku da je pas azuriran.
                    nameField.setText("");
                    ageField.setText("");
                    breedField.setText("");

                    JOptionPane.showMessageDialog(null,
                            "Pas uspjesno azuriran!");
                // 9.11 Ako je metoda vratila false znaci da dokument
                // sa trazenim ID-em nije pronadjen u bazi.
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Pas nije pronadjen!");
                }

            // Ako korisnik pokusa unijeti neispravnu dob
            // prikazujemo poruku kao i kod dodavanja psa.
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Dob mora biti cijeli broj!");
            }
        });

        // 10.4 Dugme za uklanjanje postojeceg psa iz baze.
        // Prije brisanja trazimo potvrdu od korisnika.
        deleteButton.addActionListener(e -> {
            // Ponistavamo potvrde drugih operacija i uzimamo
            // red psa kojeg korisnik zeli obrisati.
            updateRow = -1;
            adoptRow = -1;
            int row = dogTable.getSelectedRow();

            // Ako ni jedan pas nije odabran nemamo sta obrisati,
            // tako da prikazujemo poruku i prekidamo izvrsavanje.
            if (row == -1) {
                JOptionPane.showMessageDialog(null,
                        "Prvo odaberite psa!");
                return;
            }

            // Isti princip potvrde kao kod azuriranja.
            // Prvi klik pamti red psa i prikazuje poruku,
            // a tek ponovnim klikom na istom redu nastavljamo
            // do metode koja ce obrisati psa iz baze.
            if (deleteRow != row) {
                deleteRow = row;
                JOptionPane.showMessageDialog(null,
                        "Jeste li sigurni da zx`elite izbrisati ovaj karton? Ponovo kliknite Brisi za potvrdu ili Ocisti za odustajanje.");
                return;
            }

            // Ponistavamo zapamcenu potvrdu nakon drugog klika.
            deleteRow = -1;
            // Uzimamo objekat psa iz liste prema odabranom redu.
            // Pomocu getId uzimamo njegov ID i saljemo ga metodi
            // deleteDog koja brise njegov dokument iz baze.
            // Rezultat te metode spremamo u boolean deleted.
            Dog d = list.get(row);
            boolean deleted = manager.deleteDog(d.getId());

            // Ako je deleteDog vratila true znaci da je pas obrisan.
            // Ponovo ucitavamo tabelu da se taj pas vise ne prikazuje
            // i izracunavamo novi broj pasa u statistici.
            if (deleted) {
                loadDataIntoTable();
                updateSummary();

                // Praznimo polja u slucaju da su u njima bili podaci
                // obrisanog psa i prikazujemo poruku korisniku.
                nameField.setText("");
                ageField.setText("");
                breedField.setText("");

                JOptionPane.showMessageDialog(null,
                        "Pas uspjesno obrisan!");
            // Ako je deleted false onda dokument psa nije obrisan
            // jer nije pronadjen prema zadatom ID-u.
            } else {
                JOptionPane.showMessageDialog(null,
                        "Pas nije pronadjen!");
            }
        });
        // Dugme za udomljavanje psa gdje necemo brisati psa
        // iz baze nego cemo mu samo promijeniti status u Udomljen.
        adoptButton.addActionListener(e -> {
            // Ponistavamo potvrde brisanja i azuriranja
            // i uzimamo odabrani red iz tabele.
            deleteRow = -1;
            updateRow = -1;

            int row = dogTable.getSelectedRow();

            // Provjera da li je korisnik odabrao psa kojeg zeli udomiti.
            if (row == -1) {
                JOptionPane.showMessageDialog(null,
                        "Prvo odaberite psa!");
                return;
            }

            // Uzimamo objekat odabranog psa iz nase liste
            // da bi mogli pristupiti njegovim podacima.
            Dog d = list.get(row);

            // Pomocu getStatus uzimamo trenutni status psa
            // i pomocu equals provjeravamo da li je vec udomljen.
            // Ako jeste onda nema potrebe da ga opet udomljavamo.
            if (d.getStatus().equals("Udomljen")) {
                adoptRow = -1;
                JOptionPane.showMessageDialog(null,
                        "Pas je vec udomljen!");
                return;
            }

            // Kao kod brisanja i azuriranja koristimo dva klika.
            // Prvi klik pamti red psa i trazi potvrdu od korisnika,
            // a drugi klik na istom redu nastavlja sa operacijom.
            if (adoptRow != row) {
                adoptRow = row;

                JOptionPane.showMessageDialog(null,
                        "Ponovo kliknite Udomi psa za potvrdu!");
                return;
            }

            // Ponistavamo potvrdu za sljedece udomljavanje.
            adoptRow = -1;
            // Ovdje koristimo vec postojecu metodu updateDog
            // jer nam nije potrebna posebna metoda za udomljavanje.
            // Saljemo iste podatke psa koje vec imamo preko gettera,
            // jedino sto mijenjamo jeste status u Udomljen.
            boolean updated = manager.updateDog(
                    d.getId(),
                    d.getName(),
                    d.getAge(),
                    d.getBreed(),
                    "Udomljen",
                    d.getSize()
            );

            // Ako je dokument psa pronadjen za azuriranje
            // ponovo ucitavamo podatke iz baze i statistiku
            // da bi se vidjelo da je pas sada udomljen.
            if (updated) {
                loadDataIntoTable();
                updateSummary();

                // Praznimo tekstualna polja i zavisno od rezultata
                // prikazujemo poruku da li je pas udomljen
                // ili nije pronadjen u bazi.
                nameField.setText("");
                ageField.setText("");
                breedField.setText("");

                JOptionPane.showMessageDialog(null,
                        "Pas uspjesno udomljen!");
            } else {
                JOptionPane.showMessageDialog(null,
                        "Pas nije pronadjen!");
            }
        });
        // Dugme za kreiranje izvjestaja o psima koje imamo u bazi.
        // U izvjestaju prikazujemo br. pasa prema statusu i velicini
        // i spremamo ga kao TXT datoteku.
        exportButton.addActionListener(e -> {

            // Kreiranje brojaca za ukupan br. pasa, pasa u sklonistu,
            // udomljenih pasa i pasa koji se nalaze na lijecenju.
            // Svaki put kada kliknemo export brojanje pocinje od 0.
            int total = 0;
            int shelter = 0;
            int adopted = 0;
            int treatment = 0;

            // Dodatni brojaci gdje cemo brojati pse
            // prema njihovoj velicini (mali, srednji i veliki).
            int small = 0;
            int medium = 0;
            int large = 0;

            // Pozivamo getAllDogs iz DogManager klase da dobijemo
            // trenutno stanje svih pasa iz baze prije brojanja.
            ArrayList<Dog> list = manager.getAllDogs();

            // For each petlja koja prolazi kroz svakog psa iz liste.
            // Svakim prolaskom povecavamo ukupan br. pasa za 1.
            for (Dog d : list) {
                    total = total + 1;

                // Za svakog psa provjeravamo njegov trenutni status.
                // Ako je status jednak nekom od ponudjenih statusa,
                // povecavamo odgovarajuci brojac za 1.
                // Slican princip kao kod racunanja prihoda i rashoda
                // u finance app vjezbi.
                if (d.getStatus().equals("U sklonistu")) {
                    shelter = shelter + 1;
                }

                if (d.getStatus().equals("Udomljen")) {
                    adopted  = adopted + 1;
                }

                if (d.getStatus().equals("Na lijecenju")) {
                    treatment = treatment + 1;
                }

                // Isti princip koristimo i za velicinu psa,
                // samo sto sada pomocu getSize provjeravamo
                // da li je pas mali, srednji ili veliki.
                if (d.getSize().equals("Mali")) {
                    small  = small + 1;
                }

                if (d.getSize().equals("Srednji")) {
                    medium  = medium + 1;
                }

                if (d.getSize().equals("Veliki")) {
                    large = large + 1;
                }
            }

            // Nakon sto smo prebrojali sve pse kreiramo tekst izvjestaja.
            // Spajamo tekst sa vrijednostima nasih brojaca,
            // a pomocu \n prelazimo u novi red da bi izvjestaj bio citljiv.
            String report = "Ukupno pasa: " + total + "\n"
                    + "U sklonistu: " + shelter + "\n"
                    + "Udomljeni: " + adopted + "\n"
                    + "Na lijecenju: " + treatment + "\n\n"
                    + "Po veličini:\n"
                    + "Mali: " + small + "\n"
                    + "Srednji: " + medium + "\n"
                    + "Veliki: " + large;

            // Naziv datoteke u koju cemo spremiti nas izvjestaj.
            // Posto nismo zadali posebnu putanju, datoteka ce biti
            // spremljena u trenutni radni folder programa.
            String filePath = "PawPal_izvjestaj.txt";

            // FileWriter koristimo za kreiranje ili otvaranje TXT datoteke.
            // Ovaj dio je iz dodatnog video tutorijala.
            // Datoteka se automatski zatvara nakon zavrsetka try bloka.
            try (FileWriter writer = new FileWriter(filePath)) {
                // Pomocu write zapisujemo sav tekst iz varijable report
                // u datoteku koju smo gore zadali.
                // Prilikom ponovnog exporta prethodni izvjestaj se zamjenjuje.
                writer.write(report);

            // Ako dodje do greske prilikom kreiranja ili pisanja
            // u datoteku prikazujemo poruku i prekidamo izvrsavanje.
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null,
                        "Greska pri pisanju datoteke!");
                return;
            }

            // Ako nije doslo do greske prikazujemo poruku korisniku
            // da je njegov izvjestaj uspjesno spremljen.
            JOptionPane.showMessageDialog(null,
                    "Izvjestaj uspjesno spremljen!");
        });
    }

    // 6.6.1 Metoda za ucitavanje svih pasa u nasu tabelu.
    // Napravljena po primjeru iz finance app vjezbe.
    // Pozivamo je pri pokretanju programa i nakon izmjena u bazi.
    private void loadDataIntoTable() {
        // Prije ponovnog ucitavanja tabele ponistavamo sve
        // zapamcene redove jer se redoslijed pasa moze promijeniti
        // nakon dodavanja ili brisanja psa.
        loadedRow = -1;
        deleteRow = -1;
        updateRow = -1;
        adoptRow = -1;
        // 6.6.2Pozivamo getAllDogs da bi dobili novu listu pasa
        // koja odgovara trenutnom stanju nase baze.
        list = manager.getAllDogs();

        // 6.6.3Kreiramo novi model tabele u koji cemo dodavati
        // kolone i podatke o psima.
        DefaultTableModel model = new DefaultTableModel();

        // Pomocu addColumn dodajemo nazive kolona
        // koje ce se prikazivati u nasoj tabeli.
        model.addColumn("Ime");
        model.addColumn("Dob");
        model.addColumn("Pasmina");
        model.addColumn("Status");
        model.addColumn("Velicina");

        // 6.6.4 Prolazimo kroz listu svih pasa i za svakog psa
        // dodajemo novi red u model tabele.
        for (Dog d : list) {
            // Pomocu getter metoda uzimamo sve potrebne podatke psa.
            // Koristimo Object niz jer u jednom redu imamo
            // razlicite tipove podataka (String i int).
            // ID ne prikazujemo korisniku ali ga i dalje imamo u objektu psa.
            model.addRow(new Object[]{
                    d.getName(),
                    d.getAge(),
                    d.getBreed(),
                    d.getStatus(),
                    d.getSize()
            });
        }

        // 6.6.5. Kada smo zavrsili sa dodavanjem svih pasa u model,
        // postavljamo taj model na nasu JTable komponentu
        // da bi se podaci prikazali korisniku.
        dogTable.setModel(model);
    }
    // 6.7.1 Metoda za brojanje pasa i prikazivanje statistike.
    // Isti princip kao kod exporta, samo sto ovdje
    // rezultate prikazujemo u aplikaciji umjesto u datoteci.
    private void updateSummary() {
        // 6.7.1 Uzimamo trenutno stanje svih pasa iz nase baze
        // da bi statistika odgovarala stvarnom stanju.
        ArrayList<Dog> list = manager.getAllDogs();

        // 6.7.2 Kreiramo 3 brojaca za ukupan br. pasa,
        // pse u sklonistu i udomljene pse.
        int total = 0;
        int shelter = 0;
        int adopted = 0;

        // 6.7.3 For petlja prolazi kroz svakog psa iz liste
        // i povecava ukupan br. pasa za 1.
        for (Dog d : list) {
            total++;

            // Provjeravamo status svakog psa pomocu equals.
            // Zavisno od njegovog statusa povecavamo
            // shelter ili adopted brojac za 1.
            if (d.getStatus().equals("U sklonistu")) {
                shelter++;
            }

            if (d.getStatus().equals("Udomljen")) {
                adopted++;
            }
        }

        // 6.7.4. Nakon zavrsenog brojanja pomocu setText prikazujemo
        // izracunate brojeve u nasim JLabel komponentama.
        // Ovdje ne mijenjamo podatke u bazi nego samo njihov prikaz.
        totalLabel.setText("Ukupno pasa: " + total);
        shelterLabel.setText("U sklonistu: " + shelter);
        adoptedLabel.setText("Udomljeno: " + adopted);
    }
    // 6.2 Getter metoda koja vraca glavni panel nase forme.
    // Pozivamo je u Main klasi da bi sve GUI komponente
    // koje se nalaze u panelu mogli prikazati u JFrame prozoru.
    public JPanel getMainPanel() {
        return mainPanel;
    }

    // Metoda za dodatno kreiranje GUI komponenti.
    // Trenutno nemamo nikakav kod unutar ove metode.
    private void createUIComponents() {
    }
}
