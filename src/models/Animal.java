package models;

public class Animal {
    private String name;
    private int age;
    private int healthLevel;
    private int hungerLevel;
    private int moodLevel;
    private String favoriteFood;
    private String favoriteActivity;
    private String type;

    public Animal(String type, String name, int age, int healthLevel, int hungerLevel,
                  int moodLevel, String favoriteFood, String favoriteActivity) {
        this.type = type;
        this.name = name;
        this.age = age;
        this.healthLevel = healthLevel;
        this.hungerLevel = hungerLevel;
        this.moodLevel = moodLevel;
        this.favoriteFood = favoriteFood;
        this.favoriteActivity = favoriteActivity;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public int getHealthLevel() { return healthLevel; }
    public void setHealthLevel(int healthLevel) { this.healthLevel = healthLevel; }

    public int getHungerLevel() { return hungerLevel; }
    public void setHungerLevel(int hungerLevel) { this.hungerLevel = hungerLevel; }

    public int getMoodLevel() { return moodLevel; }
    public void setMoodLevel(int moodLevel) { this.moodLevel = moodLevel; }

    public String getFavoriteFood() { return favoriteFood; }
    public void setFavoriteFood(String favoriteFood) { this.favoriteFood = favoriteFood; }

    public String getFavoriteActivity() { return favoriteActivity; }
    public void setFavoriteActivity(String favoriteActivity) { this.favoriteActivity = favoriteActivity; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }


    public void eat() {
        System.out.println(name + " is eating.");
        hungerLevel = Math.max(0, hungerLevel - 2);
        moodLevel = Math.min(10, moodLevel + 1);
    }

    public void sleep() {
        System.out.println(name + " is sleeping.");
        healthLevel = Math.min(10, healthLevel + 1);
        moodLevel = Math.min(10, moodLevel + 1);
    }

    public void play() {
        System.out.println(name + " is playing.");
        hungerLevel = Math.min(10, hungerLevel + 1);
        moodLevel = Math.min(10, moodLevel + 2);
    }

    public void displayInfo() {
        System.out.println("\n" + type + " Info:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years old");
        System.out.println("Health: " + healthLevel + "/10");
        System.out.println("Hunger: " + hungerLevel + "/10");
        System.out.println("Mood: " + moodLevel + "/10");
        System.out.println("Favorite Food: " + favoriteFood);
        System.out.println("Favorite Activity: " + favoriteActivity);
    }
}