package Tasks;

import java.util.Arrays;
import java.util.Scanner;

public class TaskVariant2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        int size = scanner.nextInt();

        int[] massive = new int[size];
        for (int i = 0; i < massive.length; i++) {
            System.out.print("Введите " + (i + 1) + " занчение массива: ");
            massive[i] = scanner.nextInt();

        }
        System.out.println(Arrays.toString(massive));

        MassiveTurnOver(massive);
        MaxAndMinInArray(massive);
        IndexOfMaxAndMin(massive);
        ZeroNumbersCount(massive);
        ChangesElements(massive);
        IncreasindArray(massive);
        System.out.println(Arrays.toString(plusOne(massive)));

        scanner.close();

    }
    // Задача1. переворот массива
    private static void MassiveTurnOver(int[] massive) {
        for (int i = 0; i < massive.length; i++) {
            System.out.print(massive[i] + " ");
        }
        System.out.println();

        for (int i = massive.length - 1; i >= 0; i--) {
            System.out.print(massive[i] + " ");
        }
        System.out.println();
    }


    // Задача 2. Вывод минимального и максимального числа в массиве
    private static void MaxAndMinInArray(int[] massive) {
        int maxNumber = Integer.MIN_VALUE;
        int minNumber = Integer.MAX_VALUE;

        for (int i = 0; i < massive.length; i++) {
            if (massive[i] > maxNumber) {
                maxNumber = massive[i];
            }
        }
        for (int i = 0; i < massive.length; i++) {
            if (massive[i] < minNumber) {
                minNumber = massive[i];
            }
        }
        System.out.println("Максимальное значение массива: " + maxNumber);
        System.out.println("Минимальное значение массива: " + minNumber);
    }
    // Задача 3. Индексы минимальных  и максимальных значений элементов
    private static void IndexOfMaxAndMin(int[] massive) {
        int maxNumber2 = Integer.MIN_VALUE;
        int minNumber2 = Integer.MAX_VALUE;
        int maxNumberIndex = 0;
        int minNumberIndex = 0;

        for (int i = 0; i < massive.length; i++) {
            if (massive[i] > maxNumber2) {
                maxNumber2 = massive[i];
                maxNumberIndex = i;
            }
        }
        for (int i = 0; i < massive.length; i++) {
            if (massive[i] < minNumber2) {
                minNumber2 = massive[i];
                minNumberIndex = i;
            }
        }
        System.out.println("Индекс наибольшего числа в массиве: " + maxNumberIndex);
        System.out.println("Индекс наименьшего числа в массиве: " + minNumberIndex);
    }

    // Задача 4. Вывод нулевых элементов
    private static void ZeroNumbersCount(int[] massive) {
        int zeroNumbers = 0;
        for (int i = 0; i < massive.length; i++) {
            if (massive[i] == 0) {
                zeroNumbers++;
            }
        }
        System.out.println("Количество нулевых лементов массива равно: " + zeroNumbers);
    }

    // Задача 5. Замена элементов местами; 1 с последним, 2 с предпоследним и тд
    private static void ChangesElements(int[] massive) {
        for (int i = 0, j = massive.length - 1; j > i; i++, j--) {
            int temp = massive[j];
            massive[j] = massive[i];
            massive[i] = temp;
        }
        System.out.println("Перевернутый массив " + Arrays.toString(massive));
    }


    // Задача 6. Проверка возрастающего массива
    private static void IncreasindArray(int[] massive) {
        boolean Flag = true;
        for (int i = 0; i < massive.length - 1; i++) {
            if (massive[i] >= massive[i + 1]) {
                Flag = false;
                break;
            }
        }
        if (Flag) {
            System.out.println("Массив с возрастающей последовательностью!");
        } else {
            System.out.println("Массив без возрастающей последоавтельсти!");
        }
    }

// Задача *. Добавить 1 к массиву в числа
        /*boolean done = false;
        for (int i = massive.length - 1; i >= 0; i--){
            if (massive[i] < 9){
                massive[i] ++;
                done = true;
                break;
            }
            massive[i] = 0;
        }
        if (!done){
            int[] newMassive = new int[massive.length +1];
            newMassive[0] = 1;
            massive = newMassive;
        }
        System.out.println(Arrays.toString(massive));*/

    private static int[] plusOne(int[] massivePlusOne){
        for (int i = massivePlusOne.length - 1; i >= 0; i--){
            if (massivePlusOne[i] < 9){
                massivePlusOne[i]++;
                return massivePlusOne;
            }
            massivePlusOne[i] = 0;
        }
        int[] newMassive = new int[massivePlusOne.length + 1];
        newMassive[0] = 1;
        return newMassive;

    }
    // получение рандомного целого числа
    private static int randomize() {
        return (int) (Math.random() * 10);

    }
}