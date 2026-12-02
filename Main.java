public class Main {
    static void display() throws Exception {
        throw new Exception("Something went wrong");
    }

    public static void main(String[] args) {
        try {
            display();
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}