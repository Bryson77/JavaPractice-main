import java.util.Scanner;
public class MarksAnalysis {
    public static void main(String[] args){
        Scanner userInput =  new Scanner(System.in);
        String[] names = new String[4];
        int[] marks = new int[4];
        int sum = 0;
        String[] ratings = new String[4];

        System.out.println("*****************************");
        System.out.println("What is the name of the subject? : ");
        String subject = userInput.nextLine();
        
        for(int i = 0; i < names.length; i++){
            System.out.println("Enter a student's name: ");
            names[i] = userInput.nextLine();
        }
        System.out.println("*****************************");
        for(int i = 0; i < marks.length; i++){
            System.out.println("Enter a student's mark:  ");
            marks[i] = userInput.nextInt();
        }
        System.out.println("*****************************");
        //Calculate average:
        for(int i = 0; i < marks.length; i++){
            sum =+ marks[i];
        }
        double avr = (double) sum / marks.length;
        //Ratings perhaps?
        for(int i = 0; i < marks.length; i++){
            if(marks[i] <= 30){
                ratings[i] = "BAD";
            }else if(marks[i] <= 50){
                ratings[i] = "OKAY";
            }else if(marks[i] <= 70){
                ratings [i] = "GOOD";
            }else if (marks[i] <= 80) {
                ratings[i] = "Excellent";
            }
        }
        



        //Print name and mark and rating
        System.out.println("*****************************");
        System.out.println("Marks are ready for: " + subject);
        System.out.println("The class average is: " + avr);
        System.out.println("*****************************");
        for(int i = 0; i < marks.length; i++){
            System.out.println(names[i] + ": " + marks[i] + " Rating: " + ratings[i]);
        }
        
        System.out.println("Thank you for using my program chat!");
        System.out.println("*****************************");

    }
}
