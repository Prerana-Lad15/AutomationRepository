package Arraydemo;

public class ArrayExample {
public static void main(String[] args){

    //Find the largest number
    int[] a={10,5,20,8,12};
    int m=a[0];//consider first element as the maximum
    for(int i=-0; i<a.length; i++){
        if(a[i]>m){
            m=a[i];

        }
    }
    System.out.println("Largest number from the array is = " +m);

    //Find the second largest number
    int sm=a[0];
    for(int i=-0; i<a.length; i++){
        if(a[i] > sm && a[i] != m){
            sm=a[i];
        }

    }
    System.out.println("Second largest number from the array is = " +sm);
    //Find the second largest number
    int lm=a[0];
    for(int i=0; i<a.length; i++){
        if(a[i]<lm){
            lm=a[i];

        }
    }
System.out.println("Smallest number is = "+lm);
}}


