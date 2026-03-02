public class Bai5 {
    public static void main(String[] args) {

        EmergencyCaseQueue queue = new EmergencyCaseQueue();

        EmergencyCase case1 = new EmergencyCase(new Patient2("BN01", "Lan"));
        EmergencyCase case2 = new EmergencyCase(new Patient2("BN02", "Hùng"));

        queue.addCase(case1);
        queue.addCase(case2);

        // Xử lý ca đầu tiên
        EmergencyCase currentCase = queue.getNextCase();

        System.out.println("Đang xử lý: " + currentCase.getPatient());

        currentCase.addStep(new TreatmentStep("Tiếp nhận", "08:00"));
        currentCase.addStep(new TreatmentStep("Chẩn đoán", "08:10"));
        currentCase.addStep(new TreatmentStep("Điều trị", "08:20"));

        currentCase.displaySteps();

        System.out.println();
        System.out.println("Undo bước gần nhất...");
        currentCase.undoStep();

        currentCase.displaySteps();
    }
}
