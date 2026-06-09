import java.time.LocalDate;
import java.util.*;
class Employee {
    String empName;
    int EmpID;
    LocalDate date;
    Employee(String empName, int EmpID, LocalDate date) {
        this.empName = empName;
        this.EmpID = EmpID;
        this.date = date;
    }
    public String toString() {
        return "ID: " + EmpID + " | Name: " + empName + " | Last Salary Date: " + date;
    }
}
public class EmployeeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employee> list1 = new ArrayList<>();
        int n;
        do {
            System.out.println("\n1.Add Employee\n2.Remove Inactive Employee\n3.search Employee ID\n4.List all Employees\n5.exit");
            System.out.print("Choose an option: ");
            n = sc.nextInt();
            switch (n) {
                case 1:
                    System.out.println("Enter Employee Name:");
                    String s = sc.next();
                    System.out.println("Enter the Employee ID:");
                    int i = sc.nextInt();
                    System.out.println("Enter the Last SalaryDate: (YYYY-MM-DD)");
                    String dateIp = sc.next();
                    LocalDate salaryDate = LocalDate.parse(dateIp);
                    list1.add(new Employee(s, i, salaryDate));
                    break; 
                case 2:
                    System.out.println("Enter the Employee ID to verify/remove:");
                    int id = sc.nextInt();
                    LocalDate threeMonthsAgo = LocalDate.now().minusMonths(3);
                    boolean removed = false;
                    Iterator<Employee> emp1 = list1.iterator(); 
                    while (emp1.hasNext()) {
                        Employee emp2 = emp1.next();
                        if (emp2.EmpID == id) {
                            if (emp2.date.isBefore(threeMonthsAgo)) {
                                emp1.remove();
                                System.out.println("Employee " + id + " was inactive and has been removed.");
                            } else {
                                System.out.println("Employee is active (received salary within 3 months). Cannot remove.");
                            }
                            removed = true;
                            break;
                        }
                    }
                    if (!removed) {
                        System.out.println("Employee ID not found.");
                    }
                    break;

                case 3:
                    boolean found = false;
                    System.out.println("Enter to Search EmployeeId:");
                    int searchId = sc.nextInt();
                    for (Employee emp3 : list1) {
                        if (emp3.EmpID == searchId) {
                            System.out.println(searchId + " Employee Found Details -> " + emp3);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println(searchId + " Employee Not Found");
                    }
                    break;

                case 4:
                    if (list1.isEmpty()) {
                        System.out.println("No Employees are Registered");
                    } else {
                        for (Employee emp : list1) {
                            System.out.println(emp);
                        }
                    }
                    break;
            }
        } while (n != 5);
        sc.close();
    }
}