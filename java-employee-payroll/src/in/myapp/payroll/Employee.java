package in.myapp.payroll;

// Represents a single employee in the payroll system
public class Employee {
	// Unique ID for each employee (cannot be changed once assigned)
	private final int id;

	// Employee's name
	private String name;

	// Employee's current salary
	private double salary;

	// Constructor to initialize employee details
	public Employee(int id, String name, double salary) {
		// Ensure salary value is valid
		if (salary < 0)
			throw new IllegalArgumentException("Salary cannot be negative.");

		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	// Returns employee ID
	public int getId() {
		return id;
	}

	// Returns employee name
	public String getName() {
		return name;
	}

	// Returns current salary
	public double getSalary() {
		return salary;
	}

	// Updates employee name
	public void setName(String name) {
		this.name = name;
	}

	// Updates employee salary with validation
	public void setSalary(double salary) {
		if (salary < 0)
			throw new IllegalArgumentException("Salary cannot be negative.");
		this.salary = salary;
	}

	// Returns formatted employee information
	@Override
	public String toString() {
		return String.format("ID: %d | Name: %s | Salary: %.2f", id, name, salary);
	}
}