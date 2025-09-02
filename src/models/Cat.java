package models;

public class Cat extends Animal {
    private boolean isIndoor;

    public Cat(String name, int age, int healthLevel, int hungerLevel, int moodLevel,
               String favoriteFood, String favoriteActivity, boolean isIndoor) {
        super("Cat", name, age, healthLevel, hungerLevel, moodLevel, favoriteFood, favoriteActivity);
        this.isIndoor = isIndoor;
    }

    public boolean isIndoor() { return isIndoor; }
    public void setIndoor(boolean indoor) { isIndoor = indoor; }


    public void meow() {
        System.out.println(getName() + " says: Meow! Meow!");
    }

    public void purr() {
        System.out.println(getName() + " is purring...");
        setMoodLevel(Math.min(10, getMoodLevel() + 1));
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Indoor cat: " + (isIndoor ? "Yes" : "No"));
        System.out.println("May the paws be with you!");
    }
}