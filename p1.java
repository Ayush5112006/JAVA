package practicals;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    private static int employeeCount = 0;

    public Employee() {
        this(0, "Unknown", "General", 0.0);   // constructor chaining
    }


    public Employee(int id, String name) {
        this(id, name, "General", 0.0);       // constructor chaining
    }

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        employeeCount++;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name +
                ", Department: " + department + ", Salary: " + salary);
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }
}

class ContractEmployee extends Employee {
    private int contractDuration;
    public ContractEmployee(int id, String name, String department, double salary, int contractDuration) {
        super(id, name, department, salary);
        this.contractDuration = contractDuration;
    }
    public int getContractDuration() { return contractDuration; }
}

public class p1 {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(101, "Alice");
        Employee e3 = new Employee(102, "Bob", "IT", 50000);
        ContractEmployee e4 = new ContractEmployee(103, "Charlie", "HR", 40000, 12);

        e1.displayInfo();
        e2.displayInfo();
        e3.displayInfo();
        e4.displayInfo();

        System.out.println("Total Employees: " + Employee.getEmployeeCount());

        if (e4 instanceof ContractEmployee) {
            System.out.println(e4.getName() + " is a Contract Employee.");
        }
        if (e3 instanceof Employee) {
            System.out.println(e3.getName() + " is a Permanent Employee.");
        }
    System.out.println("24DCS139 Ayush Thummar" );
    }
}
