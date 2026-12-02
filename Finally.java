public class Finally {
    public static void main(String[] args) {
        try {
            System.out.println("Opening operation");
            int ans = 10 / 2;
            System.out.println(ans);
        } catch (ArithmeticException e) {
            System.out.println("Calculation failed");
        } finally {
            System.out.println("Cleanup step");
        }
    }

}
