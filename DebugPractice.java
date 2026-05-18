import java.util.Scanner;
import java.util.Random;

public class DebugPractice {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];
        String[] names = new String[5];

        System.out.println("Enter 5 names:");
        getNames(names, sc);

        System.out.println("Enter 5 marks:");
        getMarks(marks, sc);

        System.out.println("Menu:");
        System.out.println("1. Search");
        System.out.println("2. Sort");
        System.out.println("3. Max");

        int choice = sc.nextInt();

        if(choice == 1){
            System.out.println("Enter name to search:");
            String target = sc.nextLine();

            int index = linearSearch(names, target);

            if(index == -1){
                System.out.println("Not found");
            } else {
                System.out.println("Found at index: " + index);
            }

        } else if(choice == 2){
            bubbleSort(marks);
            printArray(marks);

        } else if(choice == 3){
            int max = getMax(marks, 0);
            System.out.println("Max: " + max);
        }

    }

    public static void getNames(String[] names, Scanner sc){
        for(int i = 0; i <= names.length; i++){
            System.out.println("Enter name:");
            names[i] = sc.nextLine();
        }
    }

    public static void getMarks(int[] marks, Scanner sc){
        for(int i = 0; i < marks.length; i++){
            System.out.println("Enter mark:");
            marks[i] = sc.nextInt();
        }
    }

    public static int linearSearch(String[] arr, String target){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                
            }
        }
        return i;   
    }

    public static void bubbleSort(int[] arr){
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length - i; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = arr[j];
                }
            }
        }
    }

    public static int getMax(int[] arr, int max){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println("Done"); //line was underneath the return statement
        return max;
        
    }

    public static void printArray(int[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}