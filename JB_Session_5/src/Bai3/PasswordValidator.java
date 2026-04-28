package Bai3;

import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Nhập mật khẩu từ người dùng
        System.out.print("Nhập mật khẩu cần kiểm tra: ");
        String password = scanner.nextLine();

        // 2. Kiểm tra tính hợp lệ
        if (isValidPassword(password)) {
            System.out.println("Mật khẩu hợp lệ");
        } else {
            System.out.println("Mật khẩu không hợp lệ");
        }

        scanner.close();
    }

    /**
     * Phương thức kiểm tra mật khẩu bằng Regex
     */
    public static boolean isValidPassword(String password) {
        // Giải thích Regex:
        // ^                : Bắt đầu chuỗi
        // (?=.*[0-9])       : Phải chứa ít nhất 1 chữ số
        // (?=.*[a-z])       : Phải chứa ít nhất 1 chữ cái viết thường
        // (?=.*[A-Z])       : Phải chứa ít nhất 1 chữ cái viết hoa
        // (?=.*[@#$%!])     : Phải chứa ít nhất 1 ký tự đặc biệt
        // .{8,}             : Độ dài tối thiểu 8 ký tự
        // $                : Kết thúc chuỗi
        String regex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%!]).{8,}$";

        return password.matches(regex);
    }
}
