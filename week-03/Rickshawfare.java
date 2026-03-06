import java.util.Scanner;
public class Rickshawfare
{
    public static void main(String[] args)
    {
    Scanner sc = new Scanner(System.in);
    System.out.println("welcome to this rickshaw system \n ;)");
    System.out.println("here the base fare is 25 rs \n");
    int basefare=25;
    int perminute=2;
    int perkm=10;
    System.out.println("how many kms did u ride?");
    int kms=sc.nextInt();
    System.out.println("how long was the ride?");
    int time=sc.nextInt();
    System.out.println("Are u a local member of biratnagar?? (true/false)");
    boolean isLocal = sc.nextBoolean();
     System.out.print("Is the travel during night?");
        boolean isNight = sc.nextBoolean();
    int fare=basefare + (perkm*kms) + (perminute*time);
    double discount=(isLocal && kms>=5) ? fare*0.10:0;
    double surcharge = isNight ? fare * 0.15 : 0;
    double totalFare = fare - discount + surcharge;
    
      System.out.println("Final Fare: Rs. " + totalFare);

        sc.close();
    }
}