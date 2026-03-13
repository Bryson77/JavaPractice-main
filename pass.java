import java.util.Scanner;
public class pass {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        int count = 15;
        String[] grades = new String[15];
        String grade;
        int passCount = 0;
        int failCount = 0;
        int absentCount = 0;
        int studnum = 1;
        for(int i = 0; i < count;i++){
            System.out.println("Enter the grade for student number" + studnum +". Only enter P/F/A");
            grade = input.next();

            if(!grade.equalsIgnoreCase("P") && !grade.equalsIgnoreCase("F") && !grade.equalsIgnoreCase("A")){
            System.out.println("Invalid Output. Try again");
            i--;
            }else{
                if (grade.equalsIgnoreCase("P")) {
                    passCount++;
                    studnum++;
                    grades[i] = grade;
                }else if(grade.equalsIgnoreCase("F")){
                     failCount++;
                     studnum++;
                    grades[i] = grade;
                }else if(grade.equalsIgnoreCase("A")){
                     absentCount++;
                     studnum++;
                    grades[i] = grade;
                }
            }

        }
        double totalPassed = ((passCount / count) * 100);
        double totalFailed = ((failCount / count) * 100);
        double totalAbsent = ((absentCount / count) * 100);
        System.out.println("Here are the final Results: ");
        System.out.println("Total Passed / Percentage of Passes " + passCount + " `/ " + totalPassed);
        System.out.println("Total Failed / Percentage of Fails " + failCount + "/" + totalFailed);
        System.out.println("Total Absent / Percentage of Absences " + absentCount + "/" + totalAbsent);
        System.out.println("Results: ");
        for(int j = 0; j < grades.length; j++){
            System.out.println(grades[j]);
        }


    }
}
