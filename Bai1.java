public class Bai1 {
    public static void main(String[] args) {
        MedicalRecordHistory history = new MedicalRecordHistory();

        history.addEdit(new EditAction("Cập nhật chẩn đoán", "08:00"));
        history.addEdit(new EditAction("Thêm kết quả xét nghiệm", "08:30"));
        history.addEdit(new EditAction("Chỉnh sửa đơn thuốc", "09:00"));

        history.displayHistory();

        System.out.println();
        System.out.println("Chỉnh sửa gần nhất: " + history.getLatestEdit());

        System.out.println();
        System.out.println("Thực hiện Undo...");
        EditAction undone = history.undoEdit();
        System.out.println("Đã hoàn tác: " + undone);

        System.out.println();
        history.displayHistory();
    }
}
