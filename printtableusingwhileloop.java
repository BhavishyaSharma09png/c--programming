import java.util.*;
public class printtableusingwhileloop {
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of x is :");
        int x=sc.nextInt();
        System.out.println("table of x is :");
        int i=x;
        while(i<=x*10){
            System.out.println(i);
            i=i+x;
        }
    }
    
}
