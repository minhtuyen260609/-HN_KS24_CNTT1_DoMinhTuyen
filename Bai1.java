import java.util.Scanner;

public class Bai1 {
    static Scanner sc = new Scanner(System.in);
    static Student[] students;
    static int n = 0;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("===== QUẢN LÝ ĐIỂM SINH VIÊN =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. Hiển thị danh sách sinh viên");
            System.out.println("3. Tìm kiếm sinh viên theo Học lực");
            System.out.println("4. Sắp xếp theo học lực giảm dần");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    inputStudents();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchByRank();
                    break;
                case 4:
                    sortByScoreDesc();
                    System.out.println("Đã sắp xếp xong!");
                    break;
                case 5:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Chọn sai!");
            }
        } while (choice != 5);
    }

    static void inputStudents() {
        System.out.print("Nhập số lượng sinh viên: ");
        n = Integer.parseInt(sc.nextLine());
        students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Sinh viên thứ " + (i + 1));

            String id;
            while (true) {
                System.out.print("Nhập mã SV (SVxxx): ");
                id = sc.nextLine();
                if (id.startsWith("SV") && id.length() == 5 && isNumber(id.substring(2))) {
                    break;
                }
                System.out.println("Mã SV không hợp lệ!");
            }

            System.out.print("Nhập họ tên: ");
            String name = sc.nextLine();

            System.out.print("Nhập điểm TB: ");
            double score = Double.parseDouble(sc.nextLine());

            students[i] = new Student(id, name, score);
        }
    }

    static boolean isNumber(String s) {
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    static void displayStudents() {
        if (students == null || n == 0) {
            System.out.println("Danh sách trống!");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    static void searchByRank() {}

    static void sortByScoreDesc() {
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (students[i].getScore() < students[j].getScore()) {
                    Student temp = students[i];
                    students[i] = students[j];
                    students[j] = temp;
                }
            }
        }
    }
}

class Student {
    private String id;
    private String name;
    private double score;

    public Student() {
    }

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public String getRank() {
        if (score >= 8.0) return "Gioi";
        if (score >= 6.5) return "Kha";
        return "Trung Binh";
    }

    public String toString() {
        return "--------------------------------"+
                "\nMa SV: " + id +
                "\nTen: " + name +
                "\nDiem: " + score +
                "\nHoc luc: " + getRank();
    }
}
