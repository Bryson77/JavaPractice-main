import java.util.Scanner;

public class practicce{
    public static void main(String[] args){
        Scanner userInput = new Scanner(System.in);
        String[] names = new String[10];
        int id;
        int[] marks = new int[10];
        boolean isRunning = true;

        do{
            System.out.println("************************");
            System.out.println("Hi there! Please add the student Names! 10 only btw");
            System.out.println("************************");
            getNames(names, userInput);
            System.out.println("************************");
            System.out.println("Enter the student's marks (according to the name twinski)");
            System.out.println("************************");
            getMarks(marks, userInput);
            System.out.println("************************");
            System.out.println("Choose an option from below: ");
            System.out.println("************************");
            printmenu();

            int option = userInput.nextInt();
            switch(option){
                case 1:
                    sort(marks);
                break;
                case 2: 
                    max(marks, option);
                break;
                case 3:
                    stop(isRunning);
                break;
                default:
                System.out.println("Goodbye.");
        }

        }
            
        
        while(isRunning);

        
    }
    public static void getNames(String[] names, Scanner userInput){
        for(int i = 0; i < 10; i++){
            names[i] = userInput.nextLine();
            System.out.println("Enter the next Student's name: ");
        }
        System.out.println("Done! Thank You!");
    }
    public static void getMarks(int[] marks, Scanner userInput){
        for(int a = 0; a < 10; a++){
            marks[a] = userInput.nextInt();
            System.out.println("Enter the next student's marks: ");
        }

    }
    public static void printmenu(){
        System.out.println("1. Sort the marks from lowest to highest");
        System.out.println("2. Look for the highest");
        System.out.println("3. Exit");
        System.out.println("************************");
        System.out.println("Enter Choice Here: ");

        
    }
    public static int max(int[] marks, int highest){
        highest = marks[0];
        for(int k = 0; k < 10; k++){
            if(highest < marks[k]){
                highest = marks[k];
            }
        }
        System.out.println("The highest mark is: " + highest);
        return highest;
    }
    public static boolean stop(boolean isRunning){
        isRunning = false;
        System.out.println("Okay, bye nigga");
        return isRunning;
    }
    public static void sort(int[] marks){
        for(int i = 0; i < 10 - 1; i++){
            for(int j = 0; j < 10 - i - 1; j++){
                if(marks[j] > marks[j + 1]){
                    int temp = marks[j];
                    marks[j + 1] = marks[j];
                    temp = marks[j + 1];
                }
            }
        }
        for(int u = 0; u < 10; u++){
            System.out.println(marks[u]);
        }
    

    }
    
}

