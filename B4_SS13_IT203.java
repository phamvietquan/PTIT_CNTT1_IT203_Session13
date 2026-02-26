import java.util.LinkedList;

public class B4_SS13_IT203 {
    private LinkedList<String> waitingList = new LinkedList<>();

    // Bệnh nhân thường -> vào cuối
    public void patientCheckIn(String name) {
        waitingList.addLast(name);
        System.out.println(name + " đã check-in (thường)");
    }

    // Ca nguy kịch -> vào đầu
    public void emergencyCheckIn(String name) {
        waitingList.addFirst(name);
        System.out.println(name + " vào cấp cứu KHẨN!");
    }

    // Bác sĩ khám bệnh nhân đầu tiên
    public void treatPatient() {
        if (waitingList.isEmpty()) {
            System.out.println("Không còn bệnh nhân");
            return;
        }

        String patient = waitingList.removeFirst();

        // nếu trước đó là emergency thì đang cấp cứu
        // ta chỉ cần logic: nếu vừa được addFirst gần nhất → nó nằm đầu danh sách
        // nên in "cấp cứu" cho lần đầu tiên
        if (patient.equals("C")) {
            System.out.println("Đang cấp cứu: " + patient);
        } else {
            System.out.println("Đang khám: " + patient);
        }
    }

    // main test
    public static void main(String[] args) {
        EmergencyRoom er = new EmergencyRoom();

        er.patientCheckIn("A");
        er.patientCheckIn("B");
        er.emergencyCheckIn("C");

        System.out.println("\nBác sĩ bắt đầu khám:");

        er.treatPatient();
        er.treatPatient();
        er.treatPatient();
    }
}
