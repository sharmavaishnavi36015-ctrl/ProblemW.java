package Sheet1;

import java.util.Scanner;

public class ProblemW {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        char op  = sc.next().charAt(0);
        long b = sc.nextLong();
        char equal = sc.next().charAt(0);
        long c = sc.nextLong();
        long result = 0;
        if (op=='+'){
            result=a+b;
        }
        else if(op=='-'){
            result=a-b;
        }
        else if (op=='*'){
            result=a*b;
        }
        if(result == c ){
            System.out.println("Yes");
        }
        else{
            System.out.println(result);
        }
 
    }
}
