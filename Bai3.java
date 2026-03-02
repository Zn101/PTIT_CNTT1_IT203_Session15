public class Bai3 {
    public static void main(String[] args) {

        MedicationProcessChecker checker = new MedicationProcessChecker();

        String[] case1 = {"PUSH", "PUSH", "POP", "POP"};
        String[] case2 = {"PUSH", "POP", "POP"};
        String[] case3 = {"PUSH", "PUSH", "POP"};

        System.out.println("Ca trực 1 hợp lệ? " + checker.checkProcess(case1));
        checker.reset();

        System.out.println("Ca trực 2 hợp lệ? " + checker.checkProcess(case2));
        checker.reset();

        System.out.println("Ca trực 3 hợp lệ? " + checker.checkProcess(case3));
        checker.reset();
    }
}
