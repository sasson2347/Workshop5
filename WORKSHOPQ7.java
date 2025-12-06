import java.util.Scanner;
/**
 * Write a description of class WORKSHOPQ7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WORKSHOPQ7
{
 public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    boolean choice = true;
    while (choice){
    System.out.println("Enter a number");
    int a = input.nextInt();
    
    System.out.println("Enter another number");
    int b = input.nextInt();
    
    System.out.println("Enter your chosen arithmentic operation(+, -, *, /)");
    String arith = input.next();
    
    switch(arith){
    
        case "+":
         int operation = a + b;
         System.out.println("Output = "+operation);
            break;
        case "-":
            operation = a - b;
             System.out.println("Output = "+operation);
            break;
        case "*":
            operation = a * b;
             System.out.println("Output = "+operation);
            break;
        case "/":
            if(b != 0){
            operation = a / b;
            System.out.println("Output = "+operation);
        }
        else{
        System.out.println("Cannot divide by zero");
        }
             
            break;
        default:
            System.out.println("Invalid Operator");
        

    }
    
    System.out.println("Do you want to continue? (True/False)");
    choice = input.nextBoolean();
    }
    }   
}