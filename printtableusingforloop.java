import java.util.*;
public class printtableusingforloop {
    public static void main(){
        Scanner sc = new Scanner(System.in );
        System.out.println("enter the value of x is :");
        int x =sc.nextInt();
        System.out.println("Table of x is :");
        for(int i=x;i<=x*10;i=i+x){
            System.out.println(i);
        }
    }
    
}
