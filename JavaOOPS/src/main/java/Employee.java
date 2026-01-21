public class Employee {
    private final String name;
    private final int id;
    private double salary;


    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }

    public void giveSalaryHike( double percentage) {
        if (percentage > 0 && percentage <= 50){
            salary += salary * (percentage/100);
            System.out.println("Salary has been set to " + salary);
        }
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Id: " + id);
        System.out.println("salary: " + salary);
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Deepak",19493,45000);
        emp.displayDetails();
        emp.giveSalaryHike(10);

    }


}
