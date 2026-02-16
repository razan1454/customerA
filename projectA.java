import java.util.Scanner;

public class projectA {
    public static void main(String[] args) throws InterruptedException {

        Scanner inputBuffObj = new Scanner(System.in);
        int maxNoOfFeedback = 5;
        boolean KeepRunning = true;


         String[] customerfeedbacks = new String[maxNoOfFeedback];
         customerfeedbacks[0] = "This is the 1st feedback";
        customerfeedbacks[1] = "This is the 2st feedback";
        customerfeedbacks[2] = "This is the 3st feedback";
        customerfeedbacks[3] = "This is the 4st feedback";
        customerfeedbacks[4] = "This is the 5st feedback";

        System.out.println(customerfeedbacks[0]);
        System.out.println(customerfeedbacks[1]);
        System.out.println(customerfeedbacks[2]);
        System.out.println(customerfeedbacks[3]);
        System.out.println(customerfeedbacks[4]);

        customerfeedbacks[2] = "This is the MODIFIED feedback";
        System.out.println(customerfeedbacks[2]);
       for (int customerNoOfFeedbacks  = 0;customerNoOfFeedbacks <  maxNoOfFeedback; customerNoOfFeedbacks++) {
        System.out.print("please enter you feedback :  ");
        customerfeedbacks[customerNoOfFeedbacks] = inputBuffObj.nextLine();
    }
    }
}