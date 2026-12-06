package Tasks;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Какая темпеартура на улице: ");
        int temp = scanner.nextInt();

        if (temp > -5) {
            System.out.println("Warm");
        }else if (temp > -20) {
            System.out.println("Normal");
        }else if (temp < -20) {
            System.out.println("Cold");
        }

        scanner.close();
    }
}
