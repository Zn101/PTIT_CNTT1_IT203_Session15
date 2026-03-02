public class Bai4 {
    public static void main(String[] args) {

        EmergencyQueue emergencyQueue = new EmergencyQueue();

        emergencyQueue.addPatient(new EmergencyPatient("E01", "Lan", 2));
        emergencyQueue.addPatient(new EmergencyPatient("E02", "Hùng", 1));
        emergencyQueue.addPatient(new EmergencyPatient("E03", "Mai", 1));
        emergencyQueue.addPatient(new EmergencyPatient("E04", "Nam", 2));

        System.out.println("Thứ tự gọi khám:");

        while (true) {
            EmergencyPatient next = emergencyQueue.callNextPatient();
            if (next == null) break;
            System.out.println(next);
        }
    }
}
