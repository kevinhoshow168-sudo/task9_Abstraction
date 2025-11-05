// Subclass that extends Father
class Child extends Father {
    // Unique attribute
    String schoolLevel;

    // Constructor
    public Child(String name, int age, String schoolLevel) {
        super(name, age);
        this.schoolLevel = schoolLevel;
    }

    // Implement abstract method
    @Override
    void displayDetails() {
        System.out.println("Child's Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("School Level: " + schoolLevel);
        System.out.println("Expected Annual Allowance: " + computeValue(100)); // monthly allowance
        System.out.println("----------------------------------");
        System.out.println("The project has done.");
    }


}
