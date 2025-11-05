// Abstract class - Base class
abstract class Father {
    // Common attributes
    String name;
    int age;

    // Constructor
    public Father(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Abstract method to display details
    abstract void displayDetails();

    // Concrete method to compute a value (e.g., yearly income, or any score)
    public double computeValue(double monthlyIncome) {
        return monthlyIncome * 12; // annual income
    }
}
