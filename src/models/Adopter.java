package models;

public class Adopter {
    private String name;
    private double money;

    public Adopter(String name, double money) {
        this.name = name;
        this.money = money;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getMoney() { return money; }
    public void setMoney(double money) { this.money = money; }

    public void displayInfo() {
        System.out.println("\nAdopter:");
        System.out.println("Name: " + name);
        System.out.println("Money: " + money + "Ron");
    }

    public void adoptAnimal(Animal animal) {
        System.out.println(name + " has adopted " + animal.getName() + "!");
    }
}