import java.util.Scanner;
/**
 * Write a description of class multiplicationTable here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class multiplicationTable
{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = input.nextInt();
        
    for(int i = n; i<=n; i++){
        for(int j = 1; j<=10; j++){
        
        System.out.println(i+"*"+j+"="+i*j);
        }
    }
    
    }
}