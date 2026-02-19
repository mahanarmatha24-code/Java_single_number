import java.util.Scanner;

class Palindrome_Single{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the Number: ");
        int n=sc.nextInt();
        int a=n;
        int rev=0;

        while(n>0){
            int rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        }

       if(rev==a){
        System.out.println(a + " is a Palindrome Number");
       }
       else{
        System.out.println(a + " is not a Palindrome Number");
       }
    }
}