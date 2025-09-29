//Health Kiosk
//Mona Muganzi
//Cohort B
//29/09/2025
//Instructor : David Ebo Adjepon-Yamoah
//This program makes short IDs for patients and shows a summary of the service they used, like Pharmacy, Triage, Lab, or Counseling

import java.util.*;
//task 0
public class HealthKiosk {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome");

        //task 1
        System.out.println("Enter service code(P/L/T/C): ");
        char serviceCode = input.next().charAt(0);
        serviceCode = Character.toUpperCase(serviceCode);


        switch (serviceCode) {
            case 'P':
                System.out.println("Go to Pharmacy desk ");
                break;
            case 'L':
                System.out.println("Go to Lab desk ");
                break;
            case 'T':
                System.out.println("Go to Triage desk ");
                break;
            case 'C':
                System.out.println("Go to Counseling desk ");
                break;
            default:
                System.out.println("Invalid service code");
        }
        //Task 2
        System.out.println("Enter the health metric:\n 1 for BMI\n 2 for Dosage round-up\n 3 for simple trig helper.(enter 1,2,or 3) ");
        int miniHealthMetric = input.nextInt();
        int metricValue = 0;
        if (miniHealthMetric == 1) {
            System.out.println("\nEnter weight (in Kg): ");
            System.out.println("Enter height (in Meters): ");
            double weight = input.nextDouble();
            double height = input.nextDouble();
            System.out.println("\nWeight(Kg): " + weight);
            System.out.println("Height(Meters): " + height);
            double bmi = weight / Math.pow(height, 2);
            double BMI = Math.round(bmi * 10) / 10.0;
            metricValue = (int)Math.round(BMI);
            System.out.println("BMI: " + BMI);

            if (BMI < 18.5) {
                System.out.println("Category: Underweight");
            } else if (BMI >= 18.5 && BMI <= 24.9) {
                System.out.println("Category: Normal");
            } else if (BMI >= 25.0 && BMI <= 29.9) {
                System.out.println("Category: Overweight");
            } else if (BMI >= 30.0) {
                System.out.println("Category: Obese");
            }


        } else if (miniHealthMetric == 2) {
            System.out.println("\nEnter the required dosage (mg): ");
            double dosage = input.nextDouble();
            int tablets = (int) Math.ceil(dosage / 250.0);
            metricValue = tablets;
            System.out.println("Tablets needed: " + tablets);

        } else if (miniHealthMetric == 3) {
            System.out.print("Enter angle (degrees): ");
            double degrees = input.nextDouble();
            double radians = Math.toRadians(degrees);
            double sinValue = Math.sin(radians);
            double cosValue = Math.cos(radians);
            sinValue = Math.round(sinValue * 1000) / 1000.0;
            cosValue = Math.round(cosValue * 1000) / 1000.0;
            metricValue = (int)Math.round(Math.sin(radians) * 100);
            System.out.println("sin: " + sinValue + " cos: " + cosValue);

        }
        //Task 3
        Random rand = new Random();
        char letter = (char) ('A' + rand.nextInt(26));

        char d1 =(char) ('0' + rand.nextInt(10));
        char d2 = (char)('0' + rand.nextInt(10));
        char d3 = (char)('0' + rand.nextInt(10));
        char d4 = (char)('0' + rand.nextInt(10));

        String digits = "" + d1 + d2 + d3 + d4;
        String shortID = ""+ letter + digits;
        System.out.println("Generated ID: " + shortID);

        if (shortID.length() != 5) {
            System.out.println("Invalid length.");
        } else if (!Character.isLetter(shortID.charAt(0))) {
            System.out.println("Invalid: first char must be a letter");
        } else if (!Character.isDigit(shortID.charAt(1)) ||
                !Character.isDigit(shortID.charAt(2)) ||
                !Character.isDigit(shortID.charAt(3)) ||
                !Character.isDigit(shortID.charAt(4))) {
            System.out.println("Invalid: last 4 must be digits");
        } else {
            System.out.println("ID OK");
        }
        //Task 4
        System.out.print("Enter your first name: ");
        String firstName = input.next();
        char base = Character.toUpperCase(firstName.charAt(0));

        char shifted = (char) ('A' + (base - 'A' + 2) % 26);
        String lastTwo = shortID.substring(shortID.length() - 2);
        String displayCode =shifted + lastTwo + "-" + metricValue;
        System.out.println("Display Code: " + displayCode);

        //Task 5
        String serviceName = "";
        switch (serviceCode) {
            case 'P':
                serviceName = "PHARMACY";
                break;
            case 'L':
                serviceName = "LAB";
                break;
            case 'T':
                serviceName = "TRIAGE";
                break;
            case 'C':
                serviceName = "COUNSELING";
                break;
                default:
                    System.out.println("Invalid service code");
        }
        String summary = "Summary: " + serviceName + " | ID=" + shortID;

        if (serviceCode == 'T') { // Only Triage shows BMI
            summary += " | BMI=" + metricValue;
        }
        summary += " | Code=" + displayCode;
        System.out.println(summary);

    }
}


