package models;

public class Veterinarian {
    private String name;
    private String specialization;

    public Veterinarian(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public void displayInfo() {
        System.out.println("\nVeterinarian:");
        System.out.println("Name: " + name);
        System.out.println("Specialty: " + specialization);
    }

    public void examineAnimal(Animal animal) {
        System.out.println("Dr. " + name + " is examining " + animal.getName() + ".");
        animal.setHealthLevel(Math.min(10, animal.getHealthLevel() + 1));
    }
}
