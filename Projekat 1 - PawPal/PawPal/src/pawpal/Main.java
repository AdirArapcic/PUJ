package pawpal;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Rex", 3, "Mješanac", "U skloništu", "Srednji");

        System.out.println(dog.getName());
        System.out.println(dog.getAge());
        System.out.println(dog.getBreed());
        System.out.println(dog.getStatus());
        System.out.println(dog.getSize());
    }
}
