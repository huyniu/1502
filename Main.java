package bai1502;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static SubjectManager<Subject> manager = new SubjectManager<>();
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- QUẢN LÝ MÔN HỌC ---");
            System.out.println("1. Hiển thị danh sách môn học");
            System.out.println("2. Thêm môn học");
            System.out.println("3. Xóa môn học");
            System.out.println("4. Tìm kiếm môn học theo tên");
            System.out.println("5. Lọc môn học theo tín chỉ (> 3)");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            String choiceStr = scanner.nextLine();
            int choice = -1;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số!");
                continue;
            }

            switch (choice) {
                case 1:
                    manager.displayAll();
                    break;
                case 2:
                    addSubjectProcess();
                    break;
                case 3:
                    removeSubjectProcess();
                    break;
                case 4:
                    searchSubjectProcess();
                    break;
                case 5:
                    filterSubjectProcess();
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình.");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    private static void addSubjectProcess() {
        System.out.print("Nhập mã môn học (code): ");
        String code = scanner.nextLine();

        System.out.print("Nhập tên môn học (name): ");
        String name = scanner.nextLine();

        int credits = 0;
        while (true) {
            System.out.print("Nhập số tín chỉ (credits): ");
            try {
                credits = Integer.parseInt(scanner.nextLine());
                // Ném ngoại lệ tự định nghĩa nếu số tín chỉ không hợp lệ
                if (credits <= 0 || credits > 10) {
                    throw new InvalidCreditException("Số tín chỉ phải lớn hơn 0 và nhỏ hơn hoặc bằng 10.");
                }
                break; // Thoát vòng lặp nếu nhập đúng
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Số tín chỉ phải là một số nguyên.");
            } catch (InvalidCreditException e) {
                System.out.println("Lỗi nghiệp vụ: " + e.getMessage());
            }
        }

        LocalDate startDate = null;
        while (startDate == null) {
            System.out.print("Nhập ngày bắt đầu (dd-MM-yyyy): ");
            String dateStr = scanner.nextLine();
            try {
                startDate = LocalDate.parse(dateStr, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Lỗi: Ngày bắt đầu không đúng định dạng. Vui lòng nhập lại (VD: 20-05-2024).");
            }
        }

        Subject newSubject = new Subject(code, name, credits, startDate);
        manager.addSubject(newSubject);
        System.out.println("Thêm môn học thành công!");
    }

    private static void removeSubjectProcess() {
        System.out.print("Nhập mã môn học cần xóa: ");
        String code = scanner.nextLine();
        boolean isRemoved = manager.removeSubjectByCode(code);
        if (isRemoved) {
            System.out.println("Đã xóa môn học thành công.");
        } else {
            System.out.println("Không tìm thấy môn học với mã: " + code);
        }
    }

    private static void searchSubjectProcess() {
        System.out.print("Nhập tên môn học cần tìm: ");
        String name = scanner.nextLine();

        Optional<Subject> result = manager.searchByName(name);

        if (result.isPresent()) {
            System.out.println("Kết quả: " + result.get());
        } else {
            System.out.println("Không có môn học phù hợp.");
        }
    }

    private static void filterSubjectProcess() {
        System.out.println("Danh sách các môn học có số tín chỉ > 3:");
        List<Subject> filteredList = manager.filterByCreditsGreaterThan(3);

        if (filteredList.isEmpty()) {
            System.out.println("Không có môn học nào thỏa mãn điều kiện.");
        } else {
            filteredList.forEach(subject -> System.out.println(subject));
        }
    }
}