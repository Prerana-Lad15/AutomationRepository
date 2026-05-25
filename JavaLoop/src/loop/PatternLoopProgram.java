package loop;

public class PatternLoopProgram {
    public static void main(String[] args){
        //first pattern program for descending stars
        for(int i=1; i<6; i++){
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

    }



}
