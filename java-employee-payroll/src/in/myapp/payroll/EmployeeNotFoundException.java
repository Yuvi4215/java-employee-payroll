package in.myapp.payroll;


public class EmployeeNotFoundException extends Exception {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public EmployeeNotFoundException(int id) {
        super("Employee with ID " + id + " not found.");
    }
}

