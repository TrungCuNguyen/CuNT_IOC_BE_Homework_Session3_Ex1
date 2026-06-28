package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=========Nhập thông tin hóa đơn===========");
        System.out.println("Nhập tên khách hàng: ");
        String name = sc.nextLine();
        System.out.println("Nhập tên sản phẩm: ");
        String product = sc.nextLine();
        System.out.println("Nhập giá sản phẩm: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.println("Nhập số lượng mua: ");
        int quantity = Integer.parseInt(sc.nextLine());
        System.out.println("Khách có thẻ thành viên không? (true/false): ");
        boolean isMember = sc.nextBoolean();

        double amount = price * quantity;
        double saleAmount = 0.00;

        if (isMember) {
            saleAmount = 0.1 * amount;
        }

        double tax = amount * 0.08;
        double amountFinal = amount - saleAmount - tax;

        System.out.println("=============Hóa đơn================");
        System.out.printf("Khách hàng: %s\n", name);
        System.out.printf("Sản phẩm: %s\n", product);
        System.out.printf("Số lượng: %d\n", quantity);
        System.out.printf("Đơn giá: %,.2f VND\n", price);
        System.out.printf("Thành tiền: %,.2f VND\n", amount);
        System.out.printf("Giảm giá thành viên (10%%): %,.2f VND\n", saleAmount);
        System.out.printf("Tiền VAT (8%%): %,.2f VND\n", tax);
        System.out.printf("Tổng thanh toán: %,.2f VND\n", amountFinal);
        System.out.println("=====================================");
    }
}