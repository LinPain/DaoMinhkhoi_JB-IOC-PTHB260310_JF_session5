package Bai6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class StudentManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> studentList = new ArrayList<>();
        int choice;

        while (true) {
            System.out.println("\n********************** MENU **********************");
            System.out.println("1. Thêm tên sinh viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm tên sinh viên chứa từ khóa");
            System.out.println("4. Đếm số sinh viên có tên bắt đầu bằng chữ cái");
            System.out.println("5. Sắp xếp danh sách tên theo thứ tự A-Z");
            System.out.println("6. Thoát");
            System.out.println("**************************************************");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một con số từ 1 đến 6!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhập tên sinh viên mới: ");
                    String name = scanner.nextLine();
                    studentList.add(name);
                    System.out.println("Đã thêm thành công!");
                    break;

                case 2:
                    System.out.println("--- Danh sách sinh viên ---");
                    if (studentList.isEmpty()) {
                        System.out.println("(Danh sách trống)");
                    } else {
                        for (int i = 0; i < studentList.size(); i++) {
                            System.out.println((i + 1) + ". " + studentList.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nhập từ khóa cần tìm: ");
                    String keyword = scanner.nextLine().toLowerCase();
                    System.out.println("Kết quả tìm kiếm:");
                    boolean found = false;
                    for (String s : studentList) {
                        if (s.toLowerCase().contains(keyword)) {
                            System.out.println("- " + s);
                            found = true;
                        }
                    }
                    if (!found) System.out.println("Không tìm thấy sinh viên nào.");
                    break;

                case 4:
                    System.out.print("Nhập chữ cái bắt đầu: ");
                    String inputChar = scanner.nextLine();
                    if (inputChar.isEmpty()) {
                        System.out.println("Chữ cái không được để trống!");
                    } else {
                        char firstChar = inputChar.toLowerCase().charAt(0);
                        long count = studentList.stream()
                                .filter(s -> s.toLowerCase().startsWith(String.valueOf(firstChar)))
                                .count();
                        System.out.println("Có " + count + " sinh viên bắt đầu bằng chữ '" + firstChar + "'");
                    }
                    break;

                case 5:
                    Collections.sort(studentList);
                    System.out.println("Đã sắp xếp danh sách theo thứ tự A-Z.");
                    break;

                case 6:
                    System.out.println("Kết thúc chương trình. Tạm biệt!");
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        }
    }
}
