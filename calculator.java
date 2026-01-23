import java.util.*;
public class calculator {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of a is :");
        int a = sc.nextInt();
        
        System.out.println("enter the value of b is :");
        int b = sc.nextInt(); 

        switch(a){
            case 1: System.out.println("the value of addition  is a+b :" +(a+b));
            break;
            case 2: System.out.println("the value of subtraction is a-b :" +(a-b));
            break;
            case 3: System.out.println("the value of multiple is a*b :"+(a*b));
            break;
            case 4: System.out.println("the value of modulo is :"+(a%b));
            break;
            case 5: System.out.println("the value of divide is :"+(a/b));
            break;
            default: System.out.println("Invalid");

        }




    }
    
}
