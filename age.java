import java.util.Scanner;
public class age{
    public static void main(String[] Args){
        Scanner userInput = new Scanner(System.in);
        Boolean isRunning = true;
        int security = 444;
        Boolean rightCode = false;
         do{
            System.out.println("What us your name?");
            String userName = userInput.next();
            System.out.println("How old are you? (In numbers)");
            int age = userInput.nextInt();
            ageChecker(age, isRunning);
            System.out.println("What is the security code?");
            int code = userInput.nextInt();
            if(!isRunning) break;
            securityCheck(security, rightCode, code, rightCode);

            }while (isRunning);


    }
    static int ageChecker(int age, boolean isRunning){
        if (age < 18){
            System.out.println("You are not old enough to access this program. Good bye.");
            isRunning = false;
        }else{
            if (age > 65){
                System.out.println("You are too old to access this program. Good bye");
                isRunning = false;
            }else{
                System.out.println("Welcome. You are old enough to access our program");
            }
        }
        
        return age;

    }
    static void securityCheck(int security, boolean rightCode, int code, Boolean isRunning){
        if(code == security){
            rightCode = true;
        }else{
            rightCode = false;
            System.out.println("Incorrecct code. Access Denied!");

        }
        if (rightCode){
            System.out.println("Code is correct. Access Granted");
            System.out.println("Artificial Intelligence (AI) is the simulation of human intelligence in machines.");
            System.out.println("AI systems can perform tasks such as learning, reasoning, problem-solving, and decision-making.");
            System.out.println("Machine Learning (ML) is a subset of AI that focuses on systems learning from data without explicit programming.");
            System.out.println("ML algorithms can be supervised, unsupervised, or reinforcement-based.");
            System.out.println("Applications of AI and ML include self-driving cars, natural language processing, recommendation systems, and image recognition.");
            System.out.println("Deep Learning is a type of ML that uses neural networks with multiple layers to model complex patterns.");
            System.out.println("Ethics and bias are important considerations when developing AI systems.");
            System.out.println("AI continues to evolve, impacting industries from healthcare to finance and beyond.");
        }else{
            System.out.println("Goodbye");
            isRunning = false;
        }
    }
}