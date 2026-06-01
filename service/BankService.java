package Session14.BTVN.b3.service;

import Session14.BTVN.b3.exception.InsufficientFundsException;
import Session14.BTVN.b3.exception.InvalidAmountException;

public class BankService {
    private double balance = 1000000;
    private final double min_balance = 50000;
    private double balance_remain;

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void withdraw(String inputAmount) throws InsufficientFundsException, InvalidAmountException,NumberFormatException {
        double amount;
        try{
            amount = Double.parseDouble(inputAmount);
        } catch (NumberFormatException e) {
            throw new InvalidAmountException("Lỗi: Vui lòng nhập một số hợp lệ!");
        }
        if (amount <= 0) throw new InvalidAmountException("Lỗi: Vui lòng nhập một số hợp lệ!");
        balance_remain = balance - amount;
        if (balance_remain<0) throw new InsufficientFundsException("Lỗi: Số tiền rút vượt quá số dư!");
        if (balance_remain<min_balance) throw new InsufficientFundsException("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");
        balance = balance_remain;
    }
}

