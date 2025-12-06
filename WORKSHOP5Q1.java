
/**
 * Write a description of class WORKSHOP5Q1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WORKSHOP5Q1
{
    public static void main (String[] args){
    int i = 1;
    int j = 1;
    int k = 1;
    for (i = 1; i <= 20; i++){
    if (i%2 == 0){
    System.out.println(i);
    }
    }
    while(j <= 20){
       if(j%2 == 0){
        System.out.println(j);
        }
        j++;
    }
    
    do {
        if (k%2 == 0){
    System.out.println(k);
}
k++;
    }while(k <= 20);
    }
}