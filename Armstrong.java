import java.util.Scanner; 
public class Armstrong { 
    public static void main(String[] args) { 
        System.out.println("Enter a number: "); 
        Scanner sc = new Scanner(System.in); 
        int n = sc.nextInt(); 
        int numb = n; 
        int sum = 0; 
        while(n > 0) { 
            int num = n % 10; 
            sum += num * num * num; 
            n = n / 10; 
        } 
        if(sum == numb) { 
            System.out.println("Given Number is Armstrong Number"); 
        } else { 
            System.out.println("The Given Number is not Armstrong Number"); 
        } 
    } 
} 

