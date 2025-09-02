package models;

public class Activity {
    private String name;

    public Activity(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public void displayInfo() {
        System.out.println("Activity: " + name);
    }

    public void performActivity(Animal animal) {
        System.out.println(animal.getName() + " is " + name.toLowerCase() + "!");
        animal.setMoodLevel(Math.min(10, animal.getMoodLevel() + 2));
    }
}