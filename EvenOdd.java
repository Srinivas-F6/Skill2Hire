import java.util.*;
public class EvenOdd{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the input: ");
        int n = sc.nextInt();
        if((n&1)==0){
            System.out.println("The given number "+n+" is a Even number");
        }
        else if ((n&1)==1) {
            System.out.println("The given number "+n+" is Odd number");
        }
    }
}