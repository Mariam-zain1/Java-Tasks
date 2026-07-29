package session5;

public class task3 {
    public static void main(String[] args) {
        try {
            int a = 15;
            int b = 0;
            System.out.println(a / b);
        } catch
        (ArithmeticException e) {
            System.out.println("cannot divide by zero");
        }
    }
}
