// Main class to run the program
public class MainClass {
    public static void main(String[] args) {
        // Create objects of subclasses
        Mother mother = new Mother("Amina", 35, "Teacher");
        Child child = new Child("Ali", 10, "Primary 5");

        // Display details
        mother.displayDetails();
        child.displayDetails();
    }
}
