// Person.java
class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

// Employee.java
class Employee extends Person {
    private double annualSalary;
    private int startYear;
    private String nationalInsuranceNumber;

    public Employee(String name, double annualSalary, int startYear, String nationalInsuranceNumber) {
        super(name); // call Person constructor
        this.annualSalary = annualSalary;
        this.startYear = startYear;
        this.nationalInsuranceNumber = nationalInsuranceNumber;
    }

    // Getters
    public double getAnnualSalary() { return annualSalary; }
    public int getStartYear() { return startYear; }
    public String getNationalInsuranceNumber() { return nationalInsuranceNumber; }

    // Setters
    public void setAnnualSalary(double annualSalary) { this.annualSalary = annualSalary; }
    public void setStartYear(int startYear) { this.startYear = startYear; }
    public void setNationalInsuranceNumber(String nationalInsuranceNumber) { this.nationalInsuranceNumber = nationalInsuranceNumber; }
}

// TestEmployee.java
public class Sample2 {
    public static void main(String[] args) {
        Employee e = new Employee("Srinivas", 500000, 2022, "AB12345");

        System.out.println("Name: " + e.getName());
        System.out.println("Annual Salary: " + e.getAnnualSalary());
        System.out.println("Start Year: " + e.getStartYear());
        System.out.println("National Insurance Number: " + e.getNationalInsuranceNumber());
    }
}
