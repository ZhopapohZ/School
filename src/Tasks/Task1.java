package Tasks;

import java.util.Arrays;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args){
        int[][] startMas = new int[5][5];
        System.out.println("Массив выглядит так:");

        for (int i = 0; i < startMas.length; i++){
            for(int j = 0; j < startMas[i].length; j++){
                startMas[i][j] = randomize();
            }
            System.out.println(Arrays.toString(startMas[i]));
        }

        plusNumberAndSumm(startMas);
    }
    private static void plusNumberAndSumm(int startMas[][]){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число которое хотите добавть ко всем элементам массива: ");
        int numberForPlus = scanner.nextInt();
        int sum = 0;
        System.out.println("Новый массив выглядит вот так: ");

        for (int i = 0; i < startMas.length; i++){
            for(int j = 0; j < startMas[i].length; j++){
                startMas[i][j] += numberForPlus;
                sum += startMas[i][j];
            }
            System.out.println(Arrays.toString(startMas[i]));
        }
        System.out.println("Сумма всех элементов нового массива: " + sum);
    }

    private static int randomize() {
        return (int) (Math.random() * 5);
    }
}
