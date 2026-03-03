import java.util.Scanner; 
public class ElectricityBill { 
    public static void main(String[] args) { 
        System.out.println("Enter a Units Consumed: "); 
        Scanner sc = new Scanner(System.in); 
        int UnitsConsumed = sc.nextInt(); 
 
        if(UnitsConsumed > 0 && UnitsConsumed < 201) { 
            int ChargePerUnit = 0; 
            System.out.println("Electricity Bill: " + UnitsConsumed * ChargePerUnit); 
        } else if(UnitsConsumed >= 201 && UnitsConsumed < 401) { 
            int ChargePerUnit = 5; 
            System.out.println("Electricity Bill: " + UnitsConsumed * ChargePerUnit); 
        } else if(UnitsConsumed >= 401 && UnitsConsumed < 601) { 
            int ChargePerUnit = 7; 
            System.out.println("Electricity Bill: " + UnitsConsumed * ChargePerUnit); 
        } else if(UnitsConsumed >= 601 && UnitsConsumed < 801) { 
            int ChargePerUnit = 9; 
            System.out.println("Electricity Bill: " + UnitsConsumed * ChargePerUnit); 
        } else if(UnitsConsumed >= 801) { 
            int ChargePerUnit = 11; 
            System.out.println("Electricity Bill: " + UnitsConsumed * ChargePerUnit); 
} 
} 
} 

