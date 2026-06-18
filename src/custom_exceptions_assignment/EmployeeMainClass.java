package custom_exceptions_assignment;

public class EmployeeMainClass {
	public static void main(String[] args) 
	{
		Employee[] employees = new Employee[3];
        employees[0] = new Employee("Sung jin woo", 100002, 75000, "Bangalore", "Developer");
        employees[1] = new Employee("Tbate", 100004, 60000, "Hyderabad", "Tester");
        employees[2] = new Employee("ROMHS", 100006, 85000, "Pune", "DBA");
        
        System.out.println("Employees working in Bangalore:");
        for (int i = 0; i < employees.length; i++) 
        {
            if (employees[i].getLocation().equals("Bangalore")) 
            {
                employees[i].display();
            }
        }

        System.out.println("Developers:");
        for (int i = 0; i < employees.length; i++) 
        {
            if (employees[i].getDesignation().equals("Developer")) 
            {
                employees[i].display();
            }
        }

        System.out.println("Employees with salary greater than 60000:");
        for (int i = 0; i < employees.length; i++) 
        {
            if (employees[i].getSalary() > 60000) 
            {
                System.out.println("Name: " + employees[i].getName() + ", Location: " + employees[i].getLocation());
            }
        }
	}

}
