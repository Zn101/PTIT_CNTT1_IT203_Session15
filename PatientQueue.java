import javax.swing.plaf.synth.SynthTextAreaUI;
import java.util.LinkedList;
import java.util.Queue;

public class PatientQueue {
    private Queue<Patient> queue;

    public PatientQueue() {
        queue = new LinkedList<>();
    }

    public void addPatient(Patient p) {
        queue.add(p);
    }

    public Patient callNextPatient() {
        if (!queue.isEmpty()) {
            return queue.poll();
        }
        return null;
    }

    public Patient peekNextPatient() {
        if (!queue.isEmpty()) {
            return queue.peek();
        }
        return null;
    }
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Khong co benh nhan dang cho");
        }
        System.out.println("Danh sach benh nhan dang cho: ");
        for (Patient p : queue) {
            System.out.println(p);
        }
    }
}
