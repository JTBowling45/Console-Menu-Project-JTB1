import java.util.Scanner;
public class MyMethods {

    private Scanner userIn;

    public MyMethods(Scanner userIn) { //Constructor
        this.userIn = userIn; //Local Assignment
    }

    public void productNoNegatives() {
        System.out.println("Running: productNoNegatives");
        System.out.println("Enter integer values for calculations. Enter any non-integer to stop");

        int finalProduct = 1; // 0 * anything is 0. Therefore, this must start at 1
        boolean allNeg = true;
        while(userIn.hasNextInt()) {
            int value = userIn.nextInt();
            if(value >= 0) {
                finalProduct = finalProduct * value;
                allNeg = false;
            }
        }
        userIn.next();
        if(allNeg){
            System.out.println("Stop Character Detected");
            System.out.println("All values entered are negative. Product is: 0");
        }
        else{
            System.out.println("Stop Character Detected");
            System.out.println("Calculated product of all non-negative values: " + finalProduct);
            
        }
    }
    public void findTwelve() {System.out.println("Running: findTwelve");
    System.out.println("Enter integer values for calculations. Enter any non-integer to stop");
    int position = 0;
    int first_Twelve = -1;
    int last_Twelve = -1;

    while(userIn.hasNextInt()) {
        position = position + 1; 
        int value = userIn.nextInt();
        if(value == 12 && first_Twelve == -1 && last_Twelve == -1) {
            first_Twelve = position;
            last_Twelve = position;
        }
        if(value == 12 && first_Twelve > 0) {
            last_Twelve = position;
        }
    }
    userIn.next();

    if(first_Twelve == -1) {
        System.out.println("Stop Character Detected");
        System.out.println("No 12s detected in values entered");
    }
    else{
        System.out.println("12 is first detected at position: " + first_Twelve);
        System.out.println(" 12 is last detected at position: " + last_Twelve);
    }
}
    public void minMaxAvg() {
        System.out.println("Running: minMaxAvg");
        System.out.println("Enter integer values for calculations. Enter any non-integer to stop");
        int min = 0;
        int max = 0;
        int avg = 0;
        int sum = 0;
        int position = 0;

        while(userIn.hasNextInt()) {
        int value = userIn.nextInt();
        if(position == 0) {
            min = value;
            max = value;
            avg = value;
        }
        
        else if(position > 0 && value < min) {
            min = value;
        }

        else if(position > 0 && value > max) {
            max = value;
        }
        position = position + 1;
        sum = sum + value;
    }
    userIn.next();
    avg = sum / position;
    System.out.println("Stop Character Detected");
    System.out.println("Minimum: " + min);
    System.out.println("Maximum: " + max);
    System.out.println("Average: " + avg);
}
    public void letterGrade() {
        int quantStudents;
        int numA = 0;
        int numB = 0;
        int numC = 0;
        int numD = 0;
        int numF = 0;
        System.out.println("Running: letterGrade");
        System.out.println("How many students took exam:");
        quantStudents = userIn.nextInt();
        int[] scoreNum = new int[quantStudents];
        String[] scoreLetter = new String[quantStudents];

        for(int i = 0; i < quantStudents; i++){
           int j = i + 1;
           int input = 0;
            System.out.print("Student #" + j + " score: ");
            input = userIn.nextInt();
            if(input < 0 || input > 100){
                System.out.println("Invalid Score Entered. Please try again.");
                i = i - 1;
            }
            else {scoreNum[i] = input;}
        }
        for(int i = 0; i < quantStudents; i++){
            if(scoreNum[i] < 60){scoreLetter[i] = "F"; numF = numF + 1;}
            else if(scoreNum[i] < 70){scoreLetter[i] = "D"; numD = numD + 1;}
            else if(scoreNum[i] < 80){scoreLetter[i] = "C"; numC = numC + 1;}
            else if(scoreNum[i] < 90){scoreLetter[i] = "B"; numB = numB + 1;}
            else if(scoreNum[i] < 100){scoreLetter[i] = "A"; numA = numA + 1;}
            else if(scoreNum[i] == 100){scoreLetter[i] = "Perfect Score"; numA = numA + 1;}
        }

        System.out.println("--- Score Summary ---");
        System.out.println("As: " + numA);
        System.out.println("Bs: " + numB);
        System.out.println("Cs: " + numC);
        System.out.println("Ds: " + numD);
        System.out.println("Fs: " + numF);
        System.out.println();
        for(int i = 0; i < quantStudents; i++){
            System.out.println(scoreNum[i] + ": " + scoreLetter[i]);

        }




        

}
    public void customFunction() {
        float priceA = 0;
        float priceB = 0;
        float quantA = 0;
        float quantB = 0;
        float unitA = 0;
        float unitB = 0;
        System.out.println("Running: customFunction - Placeholder name");
        System.out.println("Please enter the price of the first product");
        System.out.print("$");
        priceA = userIn.nextFloat();
        System.out.println("Enter the quantity or weight of the first product");       
        quantA = userIn.nextFloat();
        System.out.println("Please enter the price of the second product");
        System.out.print("$");
        priceB = userIn.nextFloat();
        System.out.println("Enter the quantity or weight of the second product");
        quantB = userIn.nextFloat();
        unitA = priceA / quantA;
        unitB = priceB / quantB;
        if(unitA > unitB){System.out.println("Product B is a better deal");}
        else if(unitA < unitB){System.out.println("Product A is a better deal");}
        System.out.println("Product A costs $" + priceA + " and has a unit price of $" + unitA);
        System.out.println("Product B costs $" + priceB + " and has a unit price of $" + unitB);
    
    }
    //Custom will calculate unit price for two different grocery products. I work at a grocery store. 
}
