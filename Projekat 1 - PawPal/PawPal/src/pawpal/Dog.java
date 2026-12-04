package pawpal;
import org.bson.Document;

public class Dog {
    private String name;
    private int age;
    private String breed;
    private String status;
    private String size;

    public Dog(String name, int age, String breed, String status, String size) {
        this.name = name;
        this.age = age;
        this.breed = breed;
        this.status = status;
        this.size = size;
    }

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


public Document toDocument() {
    return new Document("name", name)
            .append("age", age)
            .append("breed", breed)
            .append("status", status)
            .append("size", size);
}
}