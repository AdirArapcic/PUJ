
package pawpal;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        DogManager manager = new DogManager();

        Dog dog = new Dog("Test", 3, "Mješanac",
                "U skloništu", "Srednji");

        manager.addDog(dog);

        ArrayList<Dog> list = manager.getAllDogs();

        for (Dog d : list) {
            System.out.println(d.getName());
            System.out.println(d.getAge());
            System.out.println(d.getBreed());
            System.out.println(d.getStatus());
            System.out.println(d.getSize());
        }
    }
}
