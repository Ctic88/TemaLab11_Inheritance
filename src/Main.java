import models.Animal;
import models.Dog;
import models.Cat;
import models.Adopter;
import models.Food;
import models.Activity;
import models.Veterinarian;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Dark Side! We have Cookies!");
        System.out.println("Our animals, adopt you must!");


        Dog myDog = new Dog("Luke SkyBarker", 10, 8, 2, 8,
                "Cookies", "Playing with lightsabers", "Jedi Shepherd");

        Cat myCat = new Cat("Chewbacca", 2, 9, 5, 8,
                "Tuna", "Chasing laser", true);


        Adopter person = new Adopter("Darth Vader", 99999.99);


        Food dogFood = new Food("Dog Food", 15.99, 10, true);
        Food catFood = new Food("Cat Food", 8.99, 0, false);


        Activity saberActivity = new Activity("Playing with lightsabers");
        Activity bowcasterActivity = new Activity("Launching explosive energy bolts");


        Veterinarian vet = new Veterinarian("Minch Yoda", "Dogs & Cats");


        myDog.displayInfo();
        myCat.displayInfo();


        myDog.bark();
        myCat.meow();
        myCat.purr();

        System.out.println("\nAfter playing:");
        myDog.play();
        myDog.displayInfo();


        person.displayInfo();
        person.adoptAnimal(myDog);

        System.out.println("\nFood Options:");
        dogFood.displayInfo();
        catFood.displayInfo();

        System.out.println("\nFavorite Activities:");
        saberActivity.displayInfo();
        bowcasterActivity.displayInfo();

        saberActivity.performActivity(myDog);
        bowcasterActivity.performActivity(myCat);

        vet.displayInfo();
        vet.examineAnimal(myDog);
        vet.examineAnimal(myCat);


        System.out.println("\nAfter activities and examination:");
        myDog.displayInfo();
        myCat.displayInfo();
    }
}