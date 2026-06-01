package Session14.BTVN.b3.view;

import Session14.BTVN.b3.exception.InsufficientFundsException;
import Session14.BTVN.b3.exception.InvalidAmountException;
import Session14.BTVN.b3.service.BankService;

import java.util.Scanner;

public class BankView {
    Scanner sc = new Scanner(System.in);

    public void run() {
        BankService bankService = new BankService();
        System.out.println("--- HỆ THỐNG NGÂN HÀNG ---");
        while (true) {
            System.out.print("Nhập số tiền (VNĐ) muốn rút  (hoặc 'exit' để thoát): ");
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("exit")) break;
            try {
                bankService.withdraw(input);
                System.out.println("Rút tiền thành công! Số dư còn lại: " + bankService.getBalance());
            } catch (InvalidAmountException | InsufficientFundsException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    public static void main(String[] args) {
        BankView view = new BankView();
        view.run();
    }
}
