import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailValidator {
    public static void main(String[] args) {
        // 1. Nhập liệu từ bàn phím
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập địa chỉ email: ");
        String input = scanner.nextLine();

        // 2. Xử lý chuỗi: Loại bỏ khoảng trắng thừa ở đầu và cuối
        String email = input.trim();

        // 3. Định nghĩa biểu thức chính quy (Regex)
        // ^ : Bắt đầu chuỗi
        // [a-zA-Z0-9._]+ : Username (chữ, số, chấm, gạch dưới)
        // @ : Ký tự @ bắt buộc
        // [a-zA-Z0-9.]+ : Domain (chữ, số, chấm)
        // \. : Dấu chấm ngăn cách TLD
        // [a-zA-Z]{2,6}$ : TLD từ 2-6 ký tự chữ, kết thúc chuỗi
        String regex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";

        // 4. Kiểm tra và hiển thị kết quả
        if (isValidEmail(email, regex)) {
            System.out.println("Email hợp lệ");
        } else {
            System.out.println("Email không hợp lệ");
        }

        scanner.close();
    }

    /**
     * Phương thức kiểm tra email bằng Regex
     */
    public static boolean isValidEmail(String email, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }
}