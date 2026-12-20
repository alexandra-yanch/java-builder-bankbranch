import java.util.ArrayList;
import java.util.List;

public class Department {

  private String name;
  private String specialization;
  private int floor;
  private List<Employee> employees;

  public Department(String name, String specialization, int floor,
                    List<Employee> employees) {
    this.name = name;
    this.specialization = specialization;
    this.floor = floor;
    if (employees != null) {
      this.employees = employees;
    } else {
      this.employees = new ArrayList<>();
    }
  }

  public String getName() { return name; }
  public void setName(String newName) { name = newName; }

  public String getSpecialization() { return specialization; }
  public void setSpecialization(String newSpecialization) {
    specialization = newSpecialization;
  }

  public int getFloor() { return floor; }
  public void setFloor(int newFloor) { floor = newFloor; }

  public List<Employee> getEmployees() { return employees; }
  public void setEmployees(List<Employee> newEmployees) {
    employees = newEmployees;
  }

  public void addEmployee(Employee employee) { employees.add(employee); }
  public boolean removeEmployee(Employee employee) {
    if (employees.contains(employee)) {
      employees.remove(employee);
      return true;
    } else {
      return false;
    }
  }
  public int getEmployeeCount() { return employees.size(); }
}