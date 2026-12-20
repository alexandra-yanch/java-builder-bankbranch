import java.math.BigDecimal;

public class CashDesk {

  private int deskNum;
  private CashDeskStatus status;
  private BigDecimal balance;

  public CashDesk(int deskNum, CashDeskStatus status, BigDecimal balance) {
    this.deskNum = deskNum;
    this.status = status;
    this.balance = balance;
  }

  public int getDeskNum() { return deskNum; }
  public void setDeskNumber(int newDeskNum) { deskNum = newDeskNum; }

  public CashDeskStatus getStatus() { return status; }

  public BigDecimal getBalance() { return balance; }
  public void setBalance(BigDecimal newBalance) { balance = newBalance; }

  public void openCashDesk() { this.status = CashDeskStatus.OPENED; }
  public void closeCashDesk() { this.status = CashDeskStatus.CLOSED; }
  public BigDecimal withdrawMoney(BigDecimal summ) {
    if (summ != null && summ.compareTo(BigDecimal.ZERO) > 0 &&
        this.status == CashDeskStatus.OPENED &&
        this.balance.compareTo(summ) >= 0) {
      this.balance = this.balance.subtract(summ);
    } else {
      return BigDecimal.ZERO;
    }
    return balance;
  }
}