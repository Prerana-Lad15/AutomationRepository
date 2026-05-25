package Arraydemo;

public class ArrayExampleDuplicateNumber {
    public static void main(String[] args){
        int[] a={10,5,20,8,12,12,6,8};
        System.out.println("Duplicate numbers from the array=");
        for(int i=0; i<a.length; i++){
            for(int j=i+1; j<a.length; j++){
                if(a[i]==a[j])
                {
                    System.out.print(a[i]);
                    break;
                }
            }

        }
    }
}
