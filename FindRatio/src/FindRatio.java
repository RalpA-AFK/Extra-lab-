import java.util.Scanner;
public class FindRatio {
    public static double ratio(int[] a){
        if (a.length < 4){
            System.out.println("invalid array, array must have a length of 4 or longer.")
            return 0;
        }
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for(int i = 0; i < a.length;i++){
            int x = a[i];
            if(x<= min1){
                min2 = min1;
                min1 = x;
            } else if(x <min2){
                min2 = x;
            }
            if(x >= max1){
                max2 = max1;
                max1 = x;
            } else if (x > max2){
                max2 = x;
            }
        }
        return(max1+max2)/(double)(min1+min2);
    }

    public static void main(String[] args) {
        int[] a = {3,5,12,450,1,48,23903};
        double result = ratio(a);
        System.out.println("Ratio = " + result);

    }
}