import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] inputArray1 = {100, 200, 300, 400, 500};
        float[] outputArray1 = new float[4];
        int sum = 0;
        int maxSum = inputArray1[0];
        int minSum = inputArray1[0];
        for (int sumOne : inputArray1) {
            sum += sumOne;
            if (sumOne < minSum) {
                minSum = sumOne;
            }
            if (sumOne > maxSum) {
                maxSum = sumOne;
            }
        }
        float averageSum = (float) sum / inputArray1.length;
        outputArray1[0] = sum;
        outputArray1[1] = maxSum;
        outputArray1[2] = minSum;
        outputArray1[3] = averageSum;
        System.out.println(Arrays.toString(inputArray1));
        System.out.println(Arrays.toString(outputArray1));
        System.out.println("Задача 2");

        int[] inputArray2 = {10_000, 20_000, 30_000, 40_000, 50_000};
        float[] outputArray2 = new float[inputArray2.length];
        float premium = 0.13f;
        int a = 0;
        for (int total : inputArray2) {
            outputArray2[a] = total * premium;
            a++;
        }
        System.out.println(Arrays.toString(inputArray2));
        System.out.println(Arrays.toString(outputArray2));

        System.out.println("Задача 3");
        int[] inputArray3 = {3_000, 4_000, 5_000, 6_000, 7_000};
        boolean[] outputArray3 = new boolean[inputArray3.length];
        int x = 0;
        for (int bonus : inputArray3) {
            outputArray3[x] = bonus > 5_000;
            x++;
        }
        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArray3));


        System.out.println("Задача 4");
        int[] inputArray4 = {2300, 5600, 1700, -3500, 12_500};
        boolean[] outputArray4 = new boolean[5];
        outputArray4[0] = true;
        for (int balance : inputArray4) {
            if (balance < 0) {
                outputArray4[0] = false;
                break;
            }
        }
        System.out.println("inputArray4: " + Arrays.toString(inputArray4));
        System.out.println("outputArray4: " + Arrays.toString(outputArray4));

        System.out.println("Задача 5");
        int[] inputArray5 = {100, 200, 300, 400, 500};
        int[] outputArray5 = new int[inputArray5.length];
        int count = 0;

        for (
                int profit : inputArray5) {
            if (profit > 0) {
                count++;
            }
        }
        outputArray5[0] = count;
        System.out.println("Количество прибыльных месяцев " + count);
        System.out.println(Arrays.toString(inputArray5));
        System.out.println(Arrays.toString(outputArray5));


    }


}















