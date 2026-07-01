package regex;

import java.util.Scanner;
import java.util.regex.Pattern;

public class demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Giá sản phẩm: số nguyên gồm đúng 4 chữ số
        String productPriceRegex = "[1-9]\\d{3}";

        // 2. Tên sinh viên: từ 6 - 50 ký tự, gồm chữ cái và khoảng trắng
        String studentNameRegex = "[a-zA-Z ]{6,50}";

        // 3. Email
        String emailRegex = "\\w{3,}@\\w{3,}\\.[a-z]{2,3}";

        // 4. Số điện thoại
        String phoneRegex = "(090|091|098|035)\\d{7}";

        String productPrice;
        String studentName;
        String email;
        String phone;

        // Nhập giá sản phẩm
        do {
            System.out.print("Nhập vào giá sản phẩm: ");
            productPrice = sc.nextLine();

            if (Pattern.matches(productPriceRegex, productPrice)) {
                System.out.println("Giá hợp lệ!");
                break;
            } else {
                System.err.println("Giá không hợp lệ, vui lòng nhập lại!");
            }
        } while (true);

        // Nhập tên sinh viên
        do {
            System.out.print("Nhập vào tên sinh viên: ");
            studentName = sc.nextLine();

            if (Pattern.matches(studentNameRegex, studentName)) {
                System.out.println("Tên hợp lệ!");
                break;
            } else {
                System.err.println("Tên không hợp lệ, vui lòng nhập lại!");
            }
        } while (true);

        // Nhập email
        do {
            System.out.print("Nhập vào email: ");
            email = sc.nextLine();

            if (Pattern.matches(emailRegex, email)) {
                System.out.println("Email hợp lệ!");
                break;
            } else {
                System.err.println("Email không hợp lệ, vui lòng nhập lại!");
            }
        } while (true);

        // Nhập số điện thoại
        do {
            System.out.print("Nhập vào số điện thoại: ");
            phone = sc.nextLine();

            if (Pattern.matches(phoneRegex, phone)) {
                System.out.println("Số điện thoại hợp lệ!");
                break;
            } else {
                System.err.println("Số điện thoại không hợp lệ, vui lòng nhập lại!");
            }
        } while (true);

        System.out.println("\n===== THÔNG TIN HỢP LỆ =====");
        System.out.println("Giá sản phẩm: " + productPrice);
        System.out.println("Tên sinh viên: " + studentName);
        System.out.println("Email: " + email);
        System.out.println("Số điện thoại: " + phone);
    }
}