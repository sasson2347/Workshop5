import java.util.Scanner;
/**
 * Write a description of class reverse here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class reverse
{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.println("Enter a number");
    int n = input.nextInt();
    int r = 0;
    while(n != 0){
    int s = n % 10;
    r = r * 10 + s;
    n = n / 10;
    
    }
    System.out.println("Reverse of no. = "+ r);
    
    }
}