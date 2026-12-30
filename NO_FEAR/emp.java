class Employee1 {
	
    int id;
    String name;
    double basic_salary;

    void displayEmployeeDetails() {
    	
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        
    }
    

    double calculateSalary() {
    	
        return basic_salary;
        
    }
    
}

class Manager extends Employee1 {
	
    String department;
    double bonus;
    double allowances;

    double calculateSalary() {
    	
        double total_salary = basic_salary + bonus + allowances;
        return total_salary;
        
    }

    void displayManagerDetails() {
    	
        displayEmployeeDetails();
        System.out.println("Basic Salary: " + basic_salary);
        System.out.println("Department: " + department);
        System.out.println("Bonus: " + bonus);
        System.out.println("Allowances: " + allowances);
        System.out.println("Total Salary: " + calculateSalary());
        
    }
    
}


public class emp {
	
    public static void main(String[] args) {
    	
        Manager m = new Manager();
 
        m.id = 101;
        m.name = "Jordan";
        m.basic_salary = 250000;
        
        m.department = "IT";
        m.bonus = 50000;
        m.allowances = 50000;

        m.displayManagerDetails();
        
    }
    
}