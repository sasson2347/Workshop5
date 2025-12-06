
/**
 * Write a description of class WORKSHOPQ3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WORKSHOPQ3
{
    public static void main(String[] args){
        int n = 1;
        int sum = 0;
        do{
            int sq = n*n;
        sum = sum+sq; 
        n++;
        }while(n <= 10);
        System.out.println("sum is: "+sum);
    }
}