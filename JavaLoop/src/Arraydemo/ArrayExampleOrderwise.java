package Arraydemo;

public class ArrayExampleOrderwise {
    public static void main(String[] args) {
        int[] a = {10, 5, 20, 8, 12};
        int b;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                if (a[i] > a[j]) {
                    b = a[i];
                    a[i] = a[j];
                    a[j] = b;
                }
            }
        }
            System.out.println("The array in ascending order =");
            for (int i = 0; i < a.length; i++) {
                System.out.println(a[i] + "");
            }
            //Code for descending order
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                if (a[i] < a[j]) {
                    b = a[i];
                    a[i] = a[j];
                    a[j] = b;
                }
            }
        }
        System.out.println("The array in Descending order =");
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i] + "");
        }


    }

    }
