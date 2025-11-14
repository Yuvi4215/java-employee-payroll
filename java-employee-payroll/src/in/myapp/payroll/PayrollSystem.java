package in.myapp.payroll;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class PayrollSystem {
	// List to store all employee objects
	private static final ArrayList<Employee> employees = new ArrayList<>();

	// Map to store employee salaries using their ID as key
	private static final HashMap<Integer, Double> salaryMap = new HashMap<>();

	public static void main(String[] args) {
		seedSampleData(); // Load initial demo data
		Scanner sc = new Scanner(System.in);

		// Main loop for the application menu
		while (true) {
			printMenu();
			int choice = readInt(sc, "Enter choice: ");

			switch (choice) {
			case 1 -> addEmployee(sc); // Add new employee
			case 2 -> viewEmployees(); // Display all employees
			case 3 -> updateSalary(sc); // Update employee salary
			case 4 -> deleteEmployee(sc); // Delete employee by ID
			case 5 -> findEmployee(sc); // Search employee by ID
			case 6 -> { // Exit program
				System.out.println("Exiting...");
				sc.close();
				return;
			}
			default -> System.out.println("Invalid choice! Try again.");
			}
		}
	}

	// Prints the main menu options
	private static void printMenu() {
		System.out.println("\n--- Employee Payroll System ---");
		System.out.println("1. Add Employee");
		System.out.println("2. View All Employees");
		System.out.println("3. Update Salary");
		System.out.println("4. Delete Employee");
		System.out.println("5. Find Employee by ID");
		System.out.println("6. Exit");
	}

	// Safely reads an integer from the user
	private static int readInt(Scanner sc, String prompt) {
		while (true) {
			try {
				System.out.print(prompt);
				return Integer.parseInt(sc.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Invalid integer. Please try again.");
			}
		}
	}

	// Safely reads a double value
	private static double readDouble(Scanner sc, String prompt) {
		while (true) {
			try {
				System.out.print(prompt);
				return Double.parseDouble(sc.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Invalid number. Please try again.");
			}
		}
	}

	/* --------- CRUD operations --------- */

	// Adds a new employee to system
	private static void addEmployee(Scanner sc) {
		try {
			int id = readInt(sc, "Enter ID: ");

			// Check if employee ID already exists
			if (salaryMap.containsKey(id)) {
				System.out.println("Employee ID already exists. Use update option.");
				return;
			}

			System.out.print("Enter Name: ");
			String name = sc.nextLine().trim();
			double salary = readDouble(sc, "Enter Salary: ");

			if (salary < 0)
				throw new IllegalArgumentException("Salary cannot be negative!");

			Employee e = new Employee(id, name, salary);
			employees.add(e); // Add to employee list
			salaryMap.put(id, salary); // Store in salary map

			System.out.println("Employee added: " + e);
		} catch (IllegalArgumentException ex) {
			System.out.println("Error: " + ex.getMessage());
		} catch (Exception ex) {
			System.out.println("Unexpected error: " + ex.getMessage());
		}
	}

	// Displays all employees
	private static void viewEmployees() {
		if (employees.isEmpty()) {
			System.out.println("No employees found!");
			return;
		}

		employees.forEach(System.out::println);
	}

	// Updates existing employee salary
	private static void updateSalary(Scanner sc) {
		int id = readInt(sc, "Enter ID to update salary: ");

		if (salaryMap.containsKey(id)) {
			double newSalary = readDouble(sc, "Enter new salary: ");

			if (newSalary < 0) {
				System.out.println("Salary cannot be negative!");
				return;
			}

			salaryMap.put(id, newSalary); // Update in salary map

			// Update in employee list
			for (Employee e : employees) {
				if (e.getId() == id) {
					e.setSalary(newSalary);
					break;
				}
			}

			System.out.println("Salary updated for ID " + id);
		} else {
			System.out.println("Employee ID not found!");
		}
	}

	// Deletes an employee record
	private static void deleteEmployee(Scanner sc) {
		int id = readInt(sc, "Enter ID to delete: ");

		boolean removed = employees.removeIf(e -> e.getId() == id); // Remove from list
		salaryMap.remove(id); // Remove salary entry

		if (removed)
			System.out.println("Employee deleted successfully!");
		else
			System.out.println("Employee not found!");
	}

	// Searches for an employee by ID
	private static void findEmployee(Scanner sc) {
		int id = readInt(sc, "Enter ID to find: ");

		for (Employee e : employees) {
			if (e.getId() == id) {
				System.out.println("Found: " + e);
				return;
			}
		}

		System.out.println("Employee not found!");
	}

	// Adds some example employees for demonstration
	private static void seedSampleData() {
		Employee e1 = new Employee(101, "Ajay", 135000);
		Employee e2 = new Employee(102, "Yuvraj", 22000);

		employees.add(e1);
		employees.add(e2);

		salaryMap.put(e1.getId(), e1.getSalary());
		salaryMap.put(e2.getId(), e2.getSalary());
	}
}