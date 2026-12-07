package pawpal;
import org.bson.Document;
import org.bson.types.ObjectId;

// 1.1 Privatni atributi u kojima cuvamo podatke o svakom psu.
// Svaki objekat klase Dog ima svoje vrijednosti ovih atributa.
public class Dog {
    private ObjectId id;
    private String name;
    private int age;
    private String breed;
    private String status;
    private String size;

    // 1.2 Kreiranje konstruktora "Dog" tako da ce on primiti podatke prilikom kreiranja
    // novog objekta i dodjeljuje ih atributima klase Dog.
    public Dog(String name, int age, String breed, String status, String size) {
        this.name = name;
        this.age = age;
        this.breed = breed;
        this.status = status;
        this.size = size;
    }
// 1.3. Getter metode za prikupljanje pod./atributa o psu (ime, dob, pasminu...)
// Atributi gore u klasi Dog su private i dodajemo getter metode da bi mogli prisutpiti iz druge klase
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getBreed() {
        return breed;
    }

    public String getStatus() {
        return status;
    }

    public String getSize() {
        return size;
    }
    // 4.5 Getter za ID po principu iz EMS i DB vjezbe.
    // Vraca ID koji smo prethodno spremili u objekat psa
    // da bi ga kasnije mogli koristiti za brisanje i azuriranje.
    public ObjectId getId() { return id; }
//Postavlja ID psa koji smo procitali iz MongoDB dokumenta.
    public void setId(ObjectId id) {
        this.id = id; }

// 3.1 Ovdje kreiramo metodu koja ce pretvoriti objekat psa
// u dokument da bi ga mogli spremiti u mongodb bazu.
// Ovaj princip smo koristili u finance app vjezbi.
public Document toDocument() {
    // 3.2 Kreiramo novi dokument gdje prvo dodajemo ime psa,
    // a pomocu append dodajemo i ostale njegove atribute.
    // Prvi podatak je naziv polja u bazi, a drugi je vrijednost.
    return new Document("name", name)
            .append("age", age) //apend sluzi za dodavanje atributa psa kao pojedinacinh linija dokumenta
            .append("breed", breed)
            .append("status", status)
            .append("size", size);
}
}
