import java.util.Comparator;
import java.util.PriorityQueue;

public class EmergencyQueue {

    private PriorityQueue<EmergencyPatient> queue;
    private long sequence; // đếm thứ tự đến

    public EmergencyQueue() {

        sequence = 0;

        queue = new PriorityQueue<>(new Comparator<EmergencyPatient>() {
            @Override
            public int compare(EmergencyPatient p1, EmergencyPatient p2) {

                // So sánh priority trước
                if (p1.getPriority() != p2.getPriority()) {
                    return p1.getPriority() - p2.getPriority();
                }

                // Nếu cùng priority -> FIFO theo arrivalOrder
                return Long.compare(p1.getArrivalOrder(), p2.getArrivalOrder());
            }
        });
    }

    public void addPatient(EmergencyPatient p) {
        p.setArrivalOrder(sequence++);
        queue.add(p);
    }

    public EmergencyPatient callNextPatient() {
        return queue.poll(); // tự động lấy đúng người ưu tiên
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân.");
            return;
        }

        System.out.println("Danh sách đang chờ:");
        for (EmergencyPatient p : queue) {
            System.out.println(p);
        }
    }
}