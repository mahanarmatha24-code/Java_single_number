import java.util.Scanner;

 class Prime_Single{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int count=0;

        for(int i=2; i<n; i++){
            if(n%i==0){
                count++;
                break;
            }
        }

        if(count==0){
            System.out.println(n + " is a Prime Number");
        }
        else{
            System.out.println(n + " is not a Prime Number");
        }
    }
}