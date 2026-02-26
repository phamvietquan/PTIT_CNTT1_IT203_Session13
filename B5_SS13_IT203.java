import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class B5_SS13_IT203 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Patient> list = new ArrayList<>();

    static Patient findById(String id) {
        for (Patient p : list) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    static void addPatient() {
        System.out.print("Nhập ID: ");
        String id = sc.nextLine();

        if (findById(id) != null) {
            System.out.println("ID đã tồn tại!");
            return;
        }

        System.out.print("Nhập tên: ");
        String name = sc.nextLine();

        System.out.print("Nhập tuổi: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập chẩn đoán: ");
        String diagnosis = sc.nextLine();

        list.add(new Patient(id, name, age, diagnosis));
        System.out.println("Thêm bệnh nhân thành công!");
    }

    static void updateDiagnosis() {
        System.out.print("Nhập ID cần cập nhật: ");
        String id = sc.nextLine();

        Patient p = findById(id);

        if (p == null) {
            System.out.println("Không tìm thấy bệnh nhân!");
            return;
        }

        System.out.print("Nhập chẩn đoán mới: ");
        String newDiagnosis = sc.nextLine();
        p.setDiagnosis(newDiagnosis);

        System.out.println("Cập nhật thành công!");
    }

    static void discharge() {
        System.out.print("Nhập ID cần xóa: ");
        String id = sc.nextLine();

        Patient p = findById(id);

        if (p == null) {
            System.out.println("Không tìm thấy bệnh nhân!");
            return;
        }

        list.remove(p);
        System.out.println("Đã xuất viện bệnh nhân!");
    }

    static void sortPatients() {
        Collections.sort(list, new Comparator<Patient>() {
            @Override
            public int compare(Patient a, Patient b) {
                if (b.getAge() != a.getAge())
                    return b.getAge() - a.getAge(); // tuổi giảm dần
                return a.getFullName().compareToIgnoreCase(b.getFullName()); // tên A-Z
            }
        });

        System.out.println("\nDanh sách sau khi sắp xếp:");
        for (Patient p : list) {
            p.display();
        }
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== QUẢN LÝ BỆNH NHÂN =====");
            System.out.println("1. Tiếp nhận bệnh nhân");
            System.out.println("2. Cập nhật chẩn đoán");
            System.out.println("3. Xuất viện");
            System.out.println("4. Sắp xếp danh sách");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    updateDiagnosis();
                    break;
                case 3:
                    discharge();
                    break;
                case 4:
                    sortPatients();
                    break;
                case 5:
                    System.out.println("Thoát chương trình!");
                    return;
                default:
                    System.out.println("Chọn sai!");
            }
        }
    }
}
