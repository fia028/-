import java.util.Scanner;

public class number {
    public static void main(String[] args) {}
        Scanner input = new Scanner(System.in);
        
        int count = 0;      
        int sum = 0;    
        int max = Integer.MIN_VALUE; 
        int min = Integer.MAX_VALUE;
        int evenCount = 0;
        int oddCount = 0;

                System.out.print("กรุณาป้อนตัวเลข(-1 เพื่อหยุด): ");
        int number = scanner.nextInt();

        while (number != -1) {
            sum += number;
            count++;
            if (number < min) min = number;
            if (number > max) max = number;
            if (number % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
}  

}