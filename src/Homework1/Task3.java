package Homework1;

public class Task3 {
    public static void main(String[] args) {

        int n = 265;
        int a = n / 100;
        int b = (n - 100 * a) / 10;
        int c = (n - 100 * a - 10 * b);
        int sum = a + b + c;

        System.out.println(sum);
    }
}
