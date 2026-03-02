public class Bai2 {
    public static void main(String[] args) {

        PatientQueue patientQueue = new PatientQueue();

        patientQueue.addPatient(new Patient("BN01", "Nguyễn Văn A", 30));
        patientQueue.addPatient(new Patient("BN02", "Trần Thị B", 25));
        patientQueue.addPatient(new Patient("BN03", "Lê Văn C", 40));

        patientQueue.displayQueue();

        System.out.println();
        System.out.println("Bệnh nhân tiếp theo sẽ được khám:");
        System.out.println(patientQueue.peekNextPatient());

        System.out.println();
        System.out.println("Bác sĩ gọi khám:");
        Patient next = patientQueue.callNextPatient();
        System.out.println("Đang khám: " + next);

        System.out.println();
        patientQueue.displayQueue();
    }
}
