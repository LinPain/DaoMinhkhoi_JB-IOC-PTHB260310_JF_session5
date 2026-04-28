package Bai5;

import java.util.Scanner;

public class StringManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = "";
        int choice;

        while (true) {
            System.out.println("\n********************** MENU **********************");
            System.out.println("1. Nhập chuỗi");
            System.out.println("2. Đếm số ký tự thường, hoa, số, đặc biệt");
            System.out.println("3. Đảo ngược chuỗi");
            System.out.println("4. Kiểm tra Palindrome");
            System.out.println("5. Chuẩn hóa chuỗi (xóa khoảng trắng, viết hoa đầu)");
            System.out.println("6. Thoát");
            System.out.println("**************************************************");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Mời bạn nhập chuỗi: ");
                    input = scanner.nextLine();
                    break;

                case 2:
                    if (input.isEmpty()) {
                        System.out.println("Vui lòng nhập chuỗi trước (Lựa chọn 1)!");
                    } else {
                        countCharacters(input);
                    }
                    break;

                case 3:
                    String reversed = new StringBuilder(input).reverse().toString();
                    System.out.println("Chuỗi đảo ngược: " + reversed);
                    break;

                case 4:
                    if (isPalindrome(input)) {
                        System.out.println("Chuỗi \"" + input + "\" là chuỗi Palindrome.");
                    } else {
                        System.out.println("Chuỗi không phải là Palindrome.");
                    }
                    break;

                case 5:
                    input = normalizeString(input);
                    System.out.println("Chuỗi sau khi chuẩn hóa: " + input);
                    break;

                case 6:
                    System.out.println("Tạm biệt!");
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    // --- CÁC PHƯƠNG THỨC XỬ LÝ ---

    public static void countCharacters(String s) {
        int upper = 0, lower = 0, digits = 0, special = 0;
        for (char ch : s.toCharArray()) {
            if (Character.isUpperCase(ch)) upper++;
            else if (Character.isLowerCase(ch)) lower++;
            else if (Character.isDigit(ch)) digits++;
            else special++;
        }
        System.out.println("- Chữ hoa: " + upper);
        System.out.println("- Chữ thường: " + lower);
        System.out.println("- Chữ số: " + digits);
        System.out.println("- Ký tự đặc biệt: " + special);
    }

    public static boolean isPalindrome(String s) {
        String clean = s.replaceAll("\\s+", "").toLowerCase();
        String reversed = new StringBuilder(clean).reverse().toString();
        return clean.equals(reversed);
    }

    public static String normalizeString(String s) {
        if (s == null || s.isEmpty()) return s;

        // Xóa khoảng trắng thừa ở đầu/cuối và thay thế nhiều khoảng trắng giữa bằng 1
        String trimmed = s.trim().replaceAll("\\s+", " ");

        // Viết hoa chữ cái đầu, các chữ sau giữ nguyên theo yêu cầu
        return trimmed.substring(0, 1).toUpperCase() + trimmed.substring(1);
    }
}
