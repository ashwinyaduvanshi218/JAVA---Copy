package ASHWIN;


import java.util.Scanner;
public class even{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter you number ");
        int num=sc.nextInt();
        System.out.println("Even numbers up to " + num + " are:");
       
        for(int i=0;i<=num;i+=2){
            
            System.out.print( i+" ," );
                
            
            
             

            


        }


        sc.close();
    }

}
