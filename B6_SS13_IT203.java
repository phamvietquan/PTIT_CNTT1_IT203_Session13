import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class B6_SS13_IT203 {
    static Scanner sc = new Scanner(System.in);
    static List<Medicine> list = new ArrayList<>();

    static Medicine findById(String id) {
        for (Medicine m : list) {
            if (m.getDrugId().equalsIgnoreCase(id))
                return m;
        }
        return null;
    }

    static void addMedicine() {
        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();

        Medicine exist = findById(id);

        if (exist != null) {
            System.out.print("Thuốc đã có, nhập số lượng thêm: ");
            int addQty = Integer.parseInt(sc.nextLine());
            exist.setQuantity(exist.getQuantity() + addQty);
            System.out.println("Đã cộng thêm số lượng!");
            return;
        }

        System.out.print("Tên thuốc: ");
        String name = sc.nextLine();

        System.out.print("Giá: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Số lượng: ");
        int qty = Integer.parseInt(sc.nextLine());

        list.add(new Medicine(id, name, price, qty));
        System.out.println("Đã thêm thuốc!");
    }

    static void updateQuantity() {
        while (true) {
            System.out.print("Nhập mã thuốc: ");
            String id = sc.nextLine();

            Medicine m = findById(id);
            if (m == null) {
                System.out.println("Không tìm thấy thuốc, nhập lại!");
                continue;
            }

            System.out.print("Nhập số lượng mới: ");
            int newQty = Integer.parseInt(sc.nextLine());

            if (newQty == 0) {
                list.remove(m);
                System.out.println("Đã xóa thuốc khỏi đơn!");
            } else {
                m.setQuantity(newQty);
                System.out.println("Cập nhật thành công!");
            }
            break;
        }
    }

    static void deleteMedicine() {
        System.out.print("Nhập mã thuốc cần xóa: ");
        String id = sc.nextLine();

        Medicine m = findById(id);

        if (m == null) {
            System.out.println("Thuốc không tồn tại!");
            return;
        }

        list.remove(m);
        System.out.println("Đã xóa!");
    }

    static void printBill() {
        if (list.isEmpty()) {
            System.out.println("Đơn thuốc trống!");
            return;
        }

        double sum = 0;

        System.out.println("\n===== HÓA ĐƠN =====");
        System.out.printf("%-10s %-20s %-10s %-10s %-12s\n",
                "Mã", "Tên", "Giá", "SL", "Thành tiền");

        for (Medicine m : list) {
            double total = m.getTotal();
            sum += total;
            System.out.printf("%-10s %-20s %-10.0f %-10d %-12.0f\n",
                    m.getDrugId(), m.getDrugName(),
                    m.getUnitPrice(), m.getQuantity(), total);
        }

        System.out.println("----------------------------------------------");
        System.out.printf("TỔNG TIỀN: %.0f VNĐ\n", sum);

        // xóa đơn sau khi in
        list.clear();
    }

    static void cheapMedicine() {
        System.out.println("Thuốc dưới 50.000:");
        for (Medicine m : list) {
            if (m.getUnitPrice() < 50000) {
                System.out.println(m.getDrugId() + " - " + m.getDrugName());
            }
        }
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== KÊ ĐƠN THUỐC =====");
            System.out.println("1. Thêm thuốc");
            System.out.println("2. Điều chỉnh số lượng");
            System.out.println("3. Xóa thuốc");
            System.out.println("4. In hóa đơn");
            System.out.println("5. Tìm thuốc giá rẻ");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");

            int c = Integer.parseInt(sc.nextLine());

            switch (c) {
                case 1:
                    addMedicine();
                    break;
                case 2:
                    updateQuantity();
                    break;
                case 3:
                    deleteMedicine();
                    break;
                case 4:
                    printBill();
                    break;
                case 5:
                    cheapMedicine();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Chọn sai!");
            }
        }
    }
}

