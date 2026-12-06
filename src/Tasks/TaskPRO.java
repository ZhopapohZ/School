package Tasks;

import java.util.Scanner;

public class TaskPRO {
    public static void main(String[] args){

        int start_number = 1;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое положительное число: ");
        int number = scanner.nextInt();

        int sum = 0;

        if (number < start_number){
            System.out.println("Число не подходит");
        }else{
            int counter = start_number;
            while (number >= counter) {
                sum += counter;
                counter++;
            }
        }
        System.out.println("Сумма чисел от " + start_number + " до " + number + " равна " + sum);

        scanner.close();
    }
}
