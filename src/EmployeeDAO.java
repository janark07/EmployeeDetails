import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO {

    Connection con;

    public EmployeeDAO() {
        con = DBConnection.getConnection();
    }

    
    public void addEmployee(Employee emp) {

        String query = "INSERT INTO employee(name, department, salary) VALUES(?,?,?)";

        try {

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, emp.getName());
            pst.setString(2, emp.getDepartment());
            pst.setDouble(3, emp.getSalary());

            int rows = pst.executeUpdate();

            if(rows > 0) {
                System.out.println("Employee Added Successfully");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

        
    public void showEmployees() {

        String query = "SELECT * FROM employee";

        try {

            PreparedStatement pst = con.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            System.out.println("\nEmployee Details");
            System.out.println("--------------------------------");

            while(rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("id") +
                    " | Name: " + rs.getString("name") +
                    " | Department: " + rs.getString("department") +
                    " | Salary: " + rs.getDouble("salary")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
        

    public void searchEmployee(String name) {

        String query = "SELECT * FROM employee WHERE name = ?";

        try {

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, name);

            ResultSet rs = pst.executeQuery();

            boolean found = false;

            while(rs.next()) {

                found = true;

                System.out.println("\nEmployee Found");
                System.out.println("----------------------");

                System.out.println(
                    "ID: " + rs.getInt("id") +
                    " | Name: " + rs.getString("name") +
                    " | Department: " + rs.getString("department") +
                    " | Salary: " + rs.getDouble("salary")
                );
            }

            if(!found) {
                System.out.println("Employee Not Found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

        
    public void updateEmployee(String name, String newDepartment, double newSalary) {

        String query = "UPDATE employee SET department = ?, salary = ? WHERE name = ?";

        try {

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, newDepartment);
            pst.setDouble(2, newSalary);
            pst.setString(3, name);

            int rows = pst.executeUpdate();

            if(rows > 0) {

                System.out.println("Employee Updated Successfully");

            } else {

                System.out.println("Employee Not Found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

       
    public void deleteEmployee(String name) {

        String query = "DELETE FROM employee WHERE name = ?";

        try {

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, name);

            int rows = pst.executeUpdate();

            if(rows > 0) {

                System.out.println("Employee Deleted Successfully");

            } else {

                System.out.println("Employee Not Found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    
}