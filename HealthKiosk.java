//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.Random;
public class HealthKiosk {
    public static void main(String[] args) {
        System.out.println("Welcome to Ashesi's Health Kiosk.");
        System.out.println("Select a service in the hospital to access.");
        System.out.println("Enter 'P' for Pharmacy");
        System.out.println("Enter 'L' for Lab");
        System.out.println("Enter 'T' for Triage");
        System.out.println("Enter 'C' for Counselling");

        Scanner serviceChecker = new Scanner(System.in);
        char serviceChoice = serviceChecker.next().charAt(0);
        char serviceChoiceLower = Character.toLowerCase(serviceChoice);
        switch (serviceChoiceLower) {
            case 'p':
                System.out.println("Go to: Pharmacy Desk");
                break;
            case 'l':
                System.out.println("Go to: Lab Desk");
                break;
            case 't':
                System.out.println("Go to: Triage Desk");
                break;
            case 'c':
                System.out.println("Go to: Counselling Desk");
                break;
            default:
                System.out.println("Invalid service code.");
                break;
        }
        // Task2
        int triageSelection = 0;
        double bmiRounded = 0;
        int noTablets = 0;
        int sinDegrees = 0;
        if (serviceChoiceLower == 't') {
            System.out.println("Enter '1' for a BMI check\n '2' for a dosage round-up\n or '3' for a simple trig helper");
            triageSelection = serviceChecker.nextInt();
            if (triageSelection == 1) {
                Scanner detailsChecker = new Scanner(System.in);
                System.out.println("What is your weight in kilograms?\n");
                double weightInKg = detailsChecker.nextDouble();
                System.out.println("What is your height in metres?\n");
                double heightInMetres = detailsChecker.nextDouble();

                double bmi = weightInKg / Math.pow(heightInMetres, 2);
                bmiRounded = (bmi * 10) / 10.0;

                if (bmiRounded < 18.5) {
                    System.out.println("Underweight");
                } else if (bmiRounded >= 18.5 && bmiRounded <= 24.9) {
                    System.out.println("Normal");
                } else if (bmiRounded >= 25 && bmiRounded <= 29.9) {
                    System.out.println("Overweight");
                } else {
                    System.out.println("Obese");
                }
            } else if (triageSelection == 2) {
                Scanner detailsChecker = new Scanner(System.in);
                System.out.println("Enter your required dosage in mg:");
                double mgDosage = detailsChecker.nextDouble();
                noTablets = (int) Math.ceil(mgDosage / 250);
                System.out.println("You must take "+noTablets+" tablets");
            } else if (triageSelection == 3) {
                Scanner detailsChecker = new Scanner(System.in);
                System.out.println("Enter an angle in degrees:");
                double degrees = detailsChecker.nextDouble();
                double radDegrees = Math.toRadians(degrees);
                double cosDegrees = (Math.cos(radDegrees) * 1000) / 1000;
                System.out.println("The cos of your angle is: " + cosDegrees);
                sinDegrees = (int)(Math.sin(radDegrees) * 1000) / 1000;
                System.out.println("The sin of your angle is: " + sinDegrees);
            }
        }
        // Task 3
        Random randomise = new Random();
        char randomCharacter = (char) ('A' + randomise.nextInt(26));
        int num1 = randomise.nextInt(10);
        int num2 = randomise.nextInt(10);
        int num3 = randomise.nextInt(10);
        int num4 = randomise.nextInt(10);
        String studentID = "" + randomCharacter + num1 + num2 + num3 + num4;
        System.out.println("The student ID is: " + studentID);
        if (studentID.length() == 5) {
            if (Character.isLetter(studentID.charAt(0))) {
                if (Character.isDigit(studentID.charAt(1)) &&
                        Character.isDigit(studentID.charAt(2)) &&
                        Character.isDigit(studentID.charAt(3)) &&
                        Character.isDigit(studentID.charAt(4))) {
                    System.out.println("ID OK");
                } else {
                    System.out.println("The last four digits must be digits");
                }
            } else {
                System.out.println("The fist character must be a letter");
            }
        } else {
            System.out.println("Your ID must be five characters long");
        }

        //Task 4
        System.out.println("What is your name? ");
        Scanner nameChecker = new Scanner(System.in);
        String name = nameChecker.nextLine();
        char firstCharacter = name.charAt(0);
        char firstCharacterUpper = Character.toUpperCase(firstCharacter);
        char newFirstCharacter = (char) ('A' + (firstCharacterUpper + 'A' + 2) % 26);
        String lastTwo = studentID.substring(3, 5);
        String finalCodeFormat = "";
        if (triageSelection == 1) {
            finalCodeFormat = "" + newFirstCharacter + lastTwo + "-" + (int) bmiRounded;
            System.out.println("Display code: " + finalCodeFormat);
        } else if (triageSelection == 2) {
            finalCodeFormat = "" + newFirstCharacter + lastTwo + "-" + noTablets;
            System.out.println("Display code: " + finalCodeFormat);
        }
        else if (triageSelection == 3){
            finalCodeFormat = "" + newFirstCharacter + lastTwo + "-" + sinDegrees;
        }
        else{
            finalCodeFormat = "" + newFirstCharacter + lastTwo + "-N/A";
        }
        
        //Task 5
        if (serviceChoice == 'p'){
            System.out.println("\nSummary: PHARMACY | ID = "+studentID+" | Code = "+finalCodeFormat);
        }
        else if (serviceChoice == 'l'){
            System.out.println("\nSummary: Lab | ID = "+studentID+" | Code = "+finalCodeFormat);
        }
        else if (serviceChoice == 't'){
            System.out.println("\nSummary: Triage | ID = "+studentID+" | Code = "+finalCodeFormat);
        }
        else if (serviceChoice == 'c'){
            System.out.println("\nSummary: Counselling | ID = "+studentID+" | Code = "+finalCodeFormat);
        }
    }
}