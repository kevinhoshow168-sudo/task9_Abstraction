// Subclass that extends Father
class Mother extends Father {
    // Unique attribute
    String occupation;

    // Constructor
    public Mother(String name, int age, String occupation) {
        super(name, age);
        this.occupation = occupation;
    }

    // Implement abstract method
    @Override
    void displayDetails() {
        System.out.println("Mother's Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Occupation: " + occupation);
        System.out.println("Annual Income: " + computeValue(1000)); // example monthly income
        System.out.println("----------------------------------");
    }
}
