public class Bai6 {
    public static void main(String[] args) {

        // ==============================
        // 1. BỆNH NHÂN CHỜ KHÁM (Queue)
        // ==============================

        System.out.println("=== BỆNH NHÂN CHỜ KHÁM ===");

        PatientWaitingQueue waitingQueue = new PatientWaitingQueue();

        waitingQueue.addPatient(new Patient("BN01", "Lan", 30, "Nữ"));
        waitingQueue.addPatient(new Patient("BN02", "Hùng", 45, "Nam"));
        waitingQueue.addPatient(new Patient("BN03", "Mai", 25, "Nữ"));

        System.out.println("Tổng bệnh nhân đang chờ: " + waitingQueue.getTotalPatients());

        System.out.println("Gọi khám: " + waitingQueue.callNextPatient());
        System.out.println("Còn lại: " + waitingQueue.getTotalPatients());



        // ===================================
        // 2. LỊCH SỬ CHỈNH SỬA (Stack - LIFO)
        // ===================================

        System.out.println("\n=== LỊCH SỬ CHỈNH SỬA ===");

        MedicalRecordHistory history = new MedicalRecordHistory("REC01");

        history.addEdit(new EditAction("Cập nhật chẩn đoán", "BS An", "08:00"));
        history.addEdit(new EditAction("Thêm kết quả xét nghiệm", "BS An", "08:15"));
        history.addEdit(new EditAction("Chỉnh sửa đơn thuốc", "BS Bình", "08:30"));

        System.out.println("Undo chỉnh sửa gần nhất: " + history.undoEdit());



        // ===================================
        // 3. HỆ THỐNG GỌI SỐ (Queue)
        // ===================================

        System.out.println("\n=== HỆ THỐNG GỌI SỐ ===");

        TicketSystem ticketSystem = new TicketSystem();

        ticketSystem.issueTicket("09:00");
        ticketSystem.issueTicket("09:05");
        ticketSystem.issueTicket("09:10");

        System.out.println("Gọi số: " + ticketSystem.callNextTicket());
        System.out.println("Gọi số: " + ticketSystem.callNextTicket());



        // ===================================
        // 4. UNDO NHẬP LIỆU (Stack)
        // ===================================

        System.out.println("\n=== UNDO NHẬP LIỆU ===");

        UndoManager undoManager = new UndoManager(3);

        undoManager.addAction(new InputAction("Tên bệnh nhân", "Lan", "Lan Anh", "09:30"));
        undoManager.addAction(new InputAction("Tuổi", "30", "31", "09:31"));
        undoManager.addAction(new InputAction("Địa chỉ", "HN", "Hà Nội", "09:32"));

        System.out.println("Undo thao tác: " + undoManager.undo());

    }
}
