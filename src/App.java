import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        int choice;

        do {

            System.out.println("\n===== Employee Management System =====");

            System.out.println("1. Add Employee");
            System.out.println("2. Show All Employees");
            System.out.println("3. Search Employee ");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("\nEnter Your Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    Employee emp = new Employee(name, dept, salary);

                    dao.addEmployee(emp);

                    break;

                case 2:

                    dao.showEmployees();

                    break;

                case 3:

                    System.out.print("Enter Employee Name to Search: ");
                    String searchName = sc.nextLine();

                    dao.searchEmployee(searchName);

                    break;

                case 4:

                    System.out.print("Enter Employee Name to Update: ");
                    String updateName = sc.nextLine();

                    System.out.print("Enter New Department: ");
                    String newDept = sc.nextLine();

                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    dao.updateEmployee(updateName, newDept, newSalary);

                    break;

                case 5:

                    System.out.print("Enter Employee Name to Delete: ");
                    String deleteName = sc.nextLine();

                    dao.deleteEmployee(deleteName);

                    break;

                case 6:

                    System.out.println("Exiting Program...");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while(choice != 6);

        sc.close();
    }
}