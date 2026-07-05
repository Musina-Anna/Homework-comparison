//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] rack = new int[4];
        rack[0] = 12;
        rack[1] = 9;
        rack[2] = 11;
        rack[3] = 10;
        int[] rack2 = new int[4];
        rack2[0] = 12;
        rack2[1] = 9;
        rack2[2] = 11;
        rack2[3] = 10;
        int sum = 0;
        for (int i = 0; i < rack2.length; i++) {
            sum = sum + rack2[i];
        }
        System.out.println(sum);
        int[] rack3 = {12, 9, 11, 10};
        int suma = 0;

        for (int element : rack3) {
            suma = suma + element;
        }
        System.out.println(suma);

    }

}







