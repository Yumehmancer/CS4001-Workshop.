import java.util.Scanner;

public class gradeevaluator
{
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter your grade");
        int grades = sc.nextInt();
        
    String results= (grades>= 40) ? "passed" : "failed";
     System.out.println("so you:" + results);
     sc.close();
    }
}