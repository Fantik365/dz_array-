import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // 11.138

 /*       int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int date1 = 0;
        int date2 = 0;


        int[] arr = new int[30];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(-20, 35);
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max1 && max1 <= max2) {
                max1 = arr[i];
                if (i == 0) date1 = i + 1;
                else date1 = i;
            } else if (arr[i] > max2 && max2 <= max1) {
                max2 = arr[i];
                date2 = i;
            }
        }
        System.out.println(date1 + " " + date2);
        for (int a : arr) {
            System.out.print(a + " ");
        }


        // 11.139


        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        int floor1 = 0;
        int floor2 = 0;


        int[] arr = new int[15];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(20, 100);
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min1 && min1 >= min2) {
                min1 = arr[i];
                if (i == 0) floor1 = i + 1;
                else floor1 = i;
            } else if (arr[i] < min2 && min2 >= min1) {
                min2 = arr[i];
                floor2 = i;
            }
        }
        System.out.println(floor2 + " " + floor1);
        for (int a : arr) {
            System.out.print(a + " ");
        }


        // 11.125
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(0, 100);
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
            if (arr[i] < min) min = arr[i];
        }
        System.out.println(max - min <= 25 ? "а) Верно " : "a) Неверно ");
        System.out.println(max / 2 > min ? "b) Верно " : "b) Неверно");
        for (int a : arr) {
            System.out.print(a + " ");
        }


        // 11.124


        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(0, 10);
        }
        System.out.print("Номера с max: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            } else if (arr[i] == max) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        System.out.print("Номера с min: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
            else if (arr[i] == min) {
                System.out.print(i + " ");
            }
        }


        // 11.71

        int counter = 0;
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(2, 6);
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 4 || arr[i] == 5) counter++;
        }
        System.out.println(counter);
        for (int a : arr) {
            System.out.print(a + " ");
        }


        // 11.72


        int counterPositive = 0;
        int counterNegative = 0;
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(-100, 100);
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 0) counterPositive++;
            if (arr[i] < 0) counterNegative++;
        }
        System.out.println("Positive: " + counterPositive);
        System.out.println("Negative: " + counterNegative);
        for (int a : arr) {
            System.out.print(a + " ");
        }


        // 11.76

        int counter = 0;
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(-100, 100);
        }
        for (int i = 0; i < arr.length; i += 2) {
            if (arr[i] % 2 == 0 && arr[i + 1] % 2 == 0) counter++;
        }
        System.out.println(counter);


        // 11.77

        int counter = 0;
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(-100, 100);
        }
        for (int i = 0; i < arr.length; i += 2) {
            if (arr[i] % 10 == 0 && arr[i + 1] % 10 == 0) counter++;
        }
        System.out.println(counter);*/














    }
}