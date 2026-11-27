import java.util.ArrayList;
import java.util.List;

public class Business {
    private String name, owner, DEFAULT_OWNER = "ERROR";
    private double funds;
    private static int totalBusinesses = 0;
    public static final double TAX_RATE = 0.1;
    public static final double DEFAULT_STARTING_FUNDS = 0.0;
    private List<Employee> employees;


    public Business(String n) {
        this.name = n; this.owner = "ERROR"; this.funds = 0.0; this.employees = new ArrayList<>(); totalBusinesses++;
    }
    public Business(String n, double f) {
        this.name = n; this.owner = "ERROR"; this.funds = f; this.employees = new ArrayList<>(); totalBusinesses++;
    }
    public Business(String n, String o, double f) {
        name=n; owner=o; funds=f; employees=new ArrayList<>(); totalBusinesses++;

    }

    //Hires employees

    public void hireEmployee(String empName, String role, double salary) {
        employees.add(new Employee(empName, role, salary));
        System.out.println(empName+" hired as a "+role+" at "+name+".");
    }

    //Pays salaries, why does java do stringies like that ew ew ew ew ew

    public void paySalaries() {
        System.out.println("Processing Payroll for " + name);
        for (int i = 0; i < employees.size(); i++) {
            if (funds >= employees.get(i).getSalary()) {
                funds -= employees.get(i).getSalary();
                System.out.print("Paid " + employees.get(i).getName() + " (" + employees.get(i).getRole() + ") their salary of $" + employees.get(i).getSalary() + ".");
            } else {
                System.out.print("Insufficient funds to pay " + employees.get(i).getName() + ". Required: $" + employees.get(i).getSalary() + ", Available: $" + funds + "\n");
            }
        }
    }
    
    //Taxes

    public void payTaxes() {
        funds -= (funds * TAX_RATE);
        System.out.printf("Applied %d%% tax ($%.2f) to %s. New balance: $%.2f%n", 10, (funds * TAX_RATE), name, funds);
    }

    //Idk why this can't be done in BloxburgGame.java god I hate Java with every fiber of my being why is it so talkative

    public void displayStatus() {
        System.out.println("Business: " + name + " | Owner: " + owner + " | Funds: $" + funds + " | Employees: " + employees.size());
    }

    //These get the things ready for BloxburgGame.java to call upon

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }
    public double getFunds() { return funds; }
    public void setFunds(double funds) { this.funds = funds; }
    public static int getTotalBusinesses() { return totalBusinesses; }

    public class Employee {
        public String name, role;
        public double salary;
        public Employee(String n, String r, double s) { name=n; role=r; salary=s; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
        public double getSalary() { return salary; }
        public void setSalary(double salary) { this.salary = salary; }
    }
}

