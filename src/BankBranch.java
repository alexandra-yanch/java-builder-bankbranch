import java.util.List;

public class BankBranch {

  private String name;
  private String address;
  private List<Department> departments;

  private BankBranch(Builder builder) {
    this.name = builder.name;
    this.address = builder.address;
    this.departments = builder.departments;
  }

  public String getName() { return name; }

  public void setName(String name) { this.name = name; }

  public String getAddress() { return address; }

  public void setAddress(String address) { this.address = address; }

  public List<Department> getDepartments() { return departments; }

  public void setDepartments(List<Department> departments) {
    this.departments = departments;
  }

  public void addDepartment(Department department) {
    departments.add(department);
  }

  public boolean removeDepartment(Department department) {
    return departments.remove(department);
  }

  public int getDepartmentCount() { return departments.size(); }

  public Department getDepartmentByName(String name) {
    for (Department department : departments) {
      if (department.getName().equals(name)) {
        return department;
      }
    }
    return null;
  }

  public static class Builder {

    private String name;
    private String address;
    private List<Department> departments;

    public Builder(String name, String address) {
      this.name = name;
      this.address = address;
      this.departments = new java.util.ArrayList<>();
    }

    public Builder departments(List<Department> value) {
      this.departments = value;
      return this;
    }

    public BankBranch build() {
      if (this.name == null || this.name.isBlank()) {
        throw new IllegalArgumentException("Name must be filled");
      }

      if (this.address == null || this.address.isBlank()) {
        throw new IllegalArgumentException("Address must be filled");
      }

      if (this.departments == null) {
        throw new IllegalArgumentException("Departments cannot be null");
      }

      return new BankBranch(this);
    }
  }
}