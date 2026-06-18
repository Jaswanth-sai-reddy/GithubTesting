package custom_exceptions_assignment;

public class Employee {
	
	private String name;
    private int id;
    private int salary;
    private String location;
    private String designation;

    public Employee(String name, int id, int salary, String location, String designation) 
    {
        
        if (!validateName(name)) 
        {
        	NameMismatchException e = new NameMismatchException();
        	throw e;
        }
        else 
        {
        	this.name = name;
        }
        if (!validateID(id)) 
        {
        	IDOutofBoundsException e = new IDOutofBoundsException();
        	throw e;
        }
        else
        {
        	this.id = id;
        }
        if (!validateSalary(salary)) 
        {
        	SalaryOutofRangeException e = new SalaryOutofRangeException();
        	throw e;
        }
        else
        {
        	this.salary = salary;
        }
        if (!validateLocation(location)) 
        {
        	InvalidLocationException e = new InvalidLocationException();
        	throw e;
        }
        else
        {
        	this.location = location;
        }
        if (!validateDesignation(designation)) 
        {
        	InvalidDesignationException e = new InvalidDesignationException();
            throw e ;
        }
        else
        {
            this.designation = designation;
        }
    }

    private boolean validateName(String name) 
    {
        return name.split(" ").length == 2;
    }

    private boolean validateID(int id) 
    {
        return (id >= 100000 && id <= 999999) && (id % 2 == 0);
    }

    private boolean validateSalary(double salary) 
    {
        return salary >= 25000 && salary <= 100000;
    }

    private boolean validateLocation(String location) 
    {
        return location.equals("Bangalore") || location.equals("Hyderabad") || location.equals("Pune");
    }

    private boolean validateDesignation(String designation) 
    {
        return designation.equals("Developer") || designation.equals("Tester") || designation.equals("DBA");
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
        System.out.println("Location: " + location);
        System.out.println("Designation: " + designation);
        System.out.println("-------------------------------");
    }
    public int getId() {
    	return id;
    }
    public String getLocation() {
        return location;
    }

    public String getDesignation() {
        return designation;
    }

    public int getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }


}
