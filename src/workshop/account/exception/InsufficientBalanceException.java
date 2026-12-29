package workshop.account.exception;
/*
    *Account 클래스에서 출금액이 잔액보다 큰 경우 발생시키는 exception 클래스    
*/
public class InsufficientBalanceException {
    // 현재 잔액
    private int currentBalance;

    public InsufficientBalanceException(String errorMessage, int currentBalance) {
        this.currentBalance = currentBalance;
    }
}
