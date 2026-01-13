import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class TestEmployee {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Employee> listEmployee = new ArrayList<>();
    public static void main(String[] args){

        int choice = 0;
        while (choice != 6){
            System.out.println("1. Add Employees");
            System.out.println("2. Display All Employee");
            System.out.println("3. Search Employees By Id");
            System.out.println("4. Update Employees Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.println("Enter You Option: ");

            choice = scanner.nextInt();

            switch (choice){
                case 1:
                    addEmployee();
                    break;
                case 2:
                    displayEmployees();
                    break;
                case 3:
                    searchEmployee();
                    break;
                case 4:
                    updateEmployee();
                    break;
                case 5:
                    deleteEmployee();
                    break;
                case 6:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Invalid Option");
            }
        }
    }
    private static void addEmployee() {
        System.out.println("Enter Employee Id: ");
        int id = scanner.nextInt();

        System.out.println("Enter name: ");
        String name = scanner.next();

        System.out.println("Enter Department: ");
        String dep = scanner.next();

        System.out.println("Enter Salary: ");
        double sal = scanner.nextDouble();

        Employee employee = new Employee(id, name, dep, sal);

        listEmployee.add(employee);
        System.out.println("successfully added employee");
    }
    private static void displayEmployees() {
        if(listEmployee.isEmpty()){
            System.out.println("no employee found");
        }
        for (Employee employee : listEmployee){
            employee.displayEmployee();
        }
    }
    private static void searchEmployee() {
        System.out.print("Enter Employee ID to search: ");
        int id = scanner.nextInt();

        for (Employee emp : listEmployee) {
            if (emp.getId() == id) {
                emp.displayEmployee();
                return;
            }
        }

        System.out.println("Employee not found.");
    }
    private static void updateEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();

        for (Employee emp : listEmployee) {
            if (emp.getId() == id) {
                System.out.print("Enter new salary: ");
                double salary = scanner.nextDouble();
                emp.setSalary(salary);
                System.out.println("Salary updated successfully");
                return;
            }
        }
        System.out.println("Employee not found.");
    }
    private static void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        int id = scanner.nextInt();

        for (Employee emp : listEmployee) {
            if (emp.getId() == id) {
                listEmployee.remove(emp);
                System.out.println("Employee deleted successfully");
                return;
            }
        }

        System.out.println("Employee not found.");
    }
}

