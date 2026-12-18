package Tasks;

import java.util.Arrays;
import java.util.Scanner;

public class TaskPRO {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число n: ");
        int n = scanner.nextInt();
        System.out.print("Введите число m: ");
        int m = scanner.nextInt();

        int newMassive[][] = new int[n][m];
        int counter = 0;

        for (int i = 0; i < newMassive.length; i++){
            if (i % 2 == 0){
                for (int j = 0; j < newMassive[i].length; j++){
                    newMassive[i][j] = counter;
                    counter++;
                }
                System.out.println(Arrays.toString(newMassive[i]));
            }else{
                for (int j = newMassive[i].length - 1; j >= 0; j--){
                    newMassive[i][j] = counter;
                    counter++;
                }
                System.out.println(Arrays.toString(newMassive[i]));
            }
        }

    }
}
