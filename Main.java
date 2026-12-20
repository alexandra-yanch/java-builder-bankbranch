import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
  public static void main(String[] args) {

    Employee employee1 = new Employee("Johnny Utah", 25, "Manager", 2);
    Employee employee2 =
        new Employee("Angelo Pappas", 45, "Department Head", 21);
    Employee employee3 = new Employee("Tyler Endiscott", 24, "Cashier", 3);

    List<Employee> employees = new ArrayList<>();
    employees.add(employee1);
    employees.add(employee2);
    employees.add(employee3);

    Department department = new Department("Operations Department",
                                           "Customer Service", 2, employees);

    List<Department> departments = new ArrayList<>();
    departments.add(department);

    BankBranch branch =
        new BankBranch.Builder("Point break Bank", "Los Angeles")
            .departments(departments)
            .build();

    CashDesk cashDesk =
        new CashDesk(1, CashDeskStatus.OPENED, new BigDecimal("100000.0"));

    Client client =
        new Client("Bodhi", LocalDate.of(1968, 1, 1), "+123456789", 101);

    System.out.println("BANK BRANCH");
    System.out.println("name: " + branch.getName());
    System.out.println("address: " + branch.getAddress());
    System.out.println("num. of departments: " + branch.getDepartmentCount());

    System.out.println("\nDEPARTMENT");
    System.out.println("name: " + department.getName());
    System.out.println("specialization: " + department.getSpecialization());
    System.out.println("floor: " + department.getFloor());
    System.out.println("num. of employyes: " + department.getEmployeeCount());

    System.out.println("\nEMPLOYEES");
    for (Employee employee : department.getEmployees()) {
      System.out.println(employee.getFullName() + "-" + employee.getPosition());
    };

    employee1.promote("Senior Manager");
    System.out.println("Johnny's promotion: " + employee1.getPosition());

    System.out.println("\nCASH DESK");
    System.out.println("number: " + cashDesk.getDeskNum());
    System.out.println("status: " + cashDesk.getStatus());
    System.out.println("balance before withdrawal: " + cashDesk.getBalance());
    cashDesk.withdrawMoney(new BigDecimal("1500.24"));
    System.out.println("balance after withdrawal: " + cashDesk.getBalance());

    System.out.println("\nCLIENT");
    System.out.println("name: " + client.getFullName());
    System.out.println("birth date: " + client.getBirthDate());
    System.out.println("phone num.: " + client.getPhoneNumber());
    System.out.println("client id: " + client.getClientID());
  }
}