public class Employee {

  private String fullName;
  private int age;
  private String position;
  private int experience;
  private boolean currEmployed;

  public Employee(String fullName, int age, String position, int experience) {
    this.fullName = fullName;
    this.age = age;
    this.position = position;
    this.experience = experience;
    this.currEmployed = true;
  }

  public String getFullName() { return fullName; }
  public void setFullName(String newFullName) { fullName = newFullName; }

  public int getAge() { return age; }
  public void setAge(int newAge) { age = newAge; }

  public String getPosition() { return position; }
  public void setPosition(String newPosition) { position = newPosition; }

  public int getExperience() { return experience; }
  public void setExperience(int newExperience) { experience = newExperience; }

  public boolean isCurrEmployed() { return currEmployed; }

  public void resign() { currEmployed = false; }
  public void promote(String newPosition) { position = newPosition; }
  public void writeApplication() {}
}