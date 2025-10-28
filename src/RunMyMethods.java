import java.util.Scanner;
public class RunMyMethods {
    public static void main(String[] args) 
    {
        RunMyMethods rmm = new RunMyMethods();
        rmm.menu();
    }
    public void menu() {
        Scanner  userinput = new Scanner(System.in); 
        // Scanner will be used to intake the user selection
        MyMethods MyM = new MyMethods(userinput);
        // Create a MyMethods object so user selection can be passed
        int input = 0;
        do {
            System.out.println("--- MENU ---");
            System.out.println();
            System.out.println("(1)... Product No Negatives");
            System.out.println("(2)... Find Twelve");
            System.out.println("(3)... Max Min Avg");
            System.out.println("(4)... Letter Grade");
            System.out.println("(5)... Unit Price Compare");
            System.out.println("(6)... EXIT");
            System.out.println();
            input = userinput.nextInt();
        
        if(input == 1) {
            MyM.productNoNegatives();
        }
        else if(input == 2) {
            MyM.findTwelve();
        }
        else if(input == 3) {
            MyM.minMaxAvg();
        }
        else if(input == 4) {
            MyM.letterGrade();
        }
        else if(input == 5) {
            MyM.customFunction();
        }
        } while(input != 6); 
    }
}

