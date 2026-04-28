package Bai4;

import java.util.Scanner;
import java.util.Random;

public class RandomStringGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Nhập độ dài n
        System.out.print("Nhập độ dài n (1 <= n <= 1000): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Vui lòng nhập một số nguyên!");
            return;
        }

        int n = scanner.nextInt();

        // 2. Kiểm tra điều kiện n
        if (n < 1 || n > 1000) {
            System.out.println("Độ dài n phải nằm trong khoảng từ 1 đến 1000.");
        } else {
            // 3. Tạo và hiển thị chuỗi ngẫu nhiên
            String result = generateRandomString(n);
            System.out.println("Chuỗi ngẫu nhiên được tạo ra là:");
            System.out.println(result);
            System.out.println("Độ dài thực tế: " + result.length());
        }

        scanner.close();
    }

    /**
     * Phương thức tạo chuỗi ngẫu nhiên
     */
    public static String generateRandomString(int n) {
        // Khai báo kho ký tự bao gồm chữ hoa, chữ thường và số
        String charset = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" +
                "abcdefghijklmnopqrstuvwxyz" +
                "0123456789";

        StringBuilder sb = new StringBuilder(n);
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            // Lấy một chỉ số ngẫu nhiên từ 0 đến charset.length() - 1
            int randomIndex = random.nextInt(charset.length());

            // Lấy ký tự tại chỉ số đó và thêm vào chuỗi
            char randomChar = charset.charAt(randomIndex);
            sb.append(randomChar);
        }

        return sb.toString();
    }
}
