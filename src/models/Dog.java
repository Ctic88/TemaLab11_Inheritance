package models;

public class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, int healthLevel, int hungerLevel, int moodLevel,
               String favoriteFood, String favoriteActivity, String breed) {
        super("Dog", name, age, healthLevel, hungerLevel, moodLevel, favoriteFood, favoriteActivity);
        this.breed = breed;
    }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    // Dog-specific behavior
    public void bark() {
        System.out.println(getName() + " says: Woof! Woof!");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Breed: " + breed);
        System.out.println("May the paws be with you!");
    }
}