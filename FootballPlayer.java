import java.util.Scanner;

public class FootballPlayer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // here I am working on task 1
        System.out.print("Enter Player Name: ");
        String name = input.nextLine();
        System.out.print("Enter Age: ");
        int age = input.nextInt();
        System.out.print("Enter Height (m): ");
        double height = input.nextDouble();
        System.out.print("Enter Weight (lbs): ");
        double weight = input.nextDouble();
        System.out.print("Enter Jersey Number: ");
        int jersey = input.nextInt();

        System.out.println("Player Name – " + name);
        System.out.println("Age – " + age);
        System.out.println("Height – " + height + "m");
        System.out.println("Weight – " + weight + "lbs");
        System.out.println("Jersey Number – " + jersey);

        // this is the task 2
    
        final double POUND = 0.45359237;
        final int METER = 100;
        int heightCm = (int)(height * METER);
        int weightKg = (int)(weight * POUND);

        System.out.println("Height in centimeters – " + heightCm + "cm");
        System.out.println("Weight in kilograms – " + weightKg + "kg");

        // task 3 starts from here
      
        int ageDemo = age; // here i wanted to keep the copy of the original age         
        int jerseyDemo = jersey;  // this is the same as above. 

        System.out.println("Current Age: " + ageDemo);
        ageDemo++;     
        jerseyDemo--;  

        System.out.println("New Age (after ++): " + ageDemo);
        System.out.println("New Jersey Number (after --): " + jerseyDemo);

        // this is task 4
        System.out.println("\n=== TASK 4: Boolean Logic ===");
        boolean eligible = (age >= 18 && age <= 35 && weightKg < 90);
        if (eligible) {
            System.out.println("Eligible");
        } else {
            System.out.println("Not Eligible");
        }
        

        if (age < 18 || weightKg >= 90) {
            System.out.println("Player has a problem (too young or too heavy)");
        }

        if (!eligible) {
            System.out.println("Not Eligible");
        }

        // this is task 5
    
        String category;
        if (age < 20) {
            category = "Rising Star";
        } else if (age <= 30) {
            category = "Prime Player";
        } else {
            category = "Veteran";
        }
        System.out.println("Category: " + category);

        // task 6 starts here
    
      
        String position;
        switch (jersey) {
            case 1: position = "Goalkeeper"; break;
            case 2: case 5: position = "Defender"; break;
            case 6: case 8: position = "Midfielder"; break;
            case 7: case 11: position = "Winger"; break;
            case 9: position = "Striker"; break;
            case 10: position = "Playmaker"; break;
            default: position = "Unknown";
        }
        System.out.println("Position: " + position);

        // now this is task 7
      
        //part A
        switch (jersey) {
            case 2: System.out.println("Defender");
            case 6: System.out.println("Midfielder"); 
            case 7: System.out.println("Winger");
            default: System.out.println("Unknown Position");
        }

        //part B
        switch (jersey) {
            case 2: case 5: System.out.println("Defender"); break;
            case 6: case 8: System.out.println("Midfielder"); break;
            case 7: case 11: System.out.println("Winger"); break;
            case 9: System.out.println("Striker"); break;
            case 10: System.out.println("Playmaker"); break;
            case 1: System.out.println("Goalkeeper"); break;
            default: System.out.println("Unknown Position");
        }

        // here is task 8
        
        String lineup;
        if (category.equals("Prime Player")) {
            if (weightKg < 80) {
                lineup = "Starting Lineup";
            } else {
                lineup = "Bench";
            }
        } else {
            lineup = "Bench";
        }
        System.out.println("Lineup Decision: " + lineup);

        //this is task 9
      
        String decision = eligible ? "Play" : "Rest";
        System.out.println("Final Decision: " + decision);

        input.close();
    }
}
