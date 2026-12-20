import java.time.LocalDate;

public class Client {

  private String fullName;
  private LocalDate birthDate;
  private String phoneNumber;
  private int clientID;

  public Client(String fullName, LocalDate birthDate, String phoneNumber,
                int clientID) {
    this.fullName = fullName;
    this.birthDate = birthDate;
    this.phoneNumber = phoneNumber;
    this.clientID = clientID;
  }

  public String getFullName() { return fullName; }
  public void setFullName(String newFullName) { fullName = newFullName; }

  public LocalDate getBirthDate() { return birthDate; }
  public void setBirthDate(LocalDate newBirthDate) { birthDate = newBirthDate; }

  public String getPhoneNumber() { return phoneNumber; }
  public void setPhoneNumber(String newPhoneNumber) {
    phoneNumber = newPhoneNumber;
  }

  public int getClientID() { return clientID; }
  public void setClientID(int newClientID) { clientID = newClientID; }

  public void openAccount() {}
  public void deposit() {}
  public void withdraw() {}
}