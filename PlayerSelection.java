import java.util.Scanner;

public class PlayerSelection {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: input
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

   
        final double POUND = 0.45359237;
        final int METER = 100;
        int heightCm = (int)(height * METER);
        int weightKg = (int)(weight * POUND);


        String category;
        if (age < 20) category = "Rising Star";
        else if (age <= 30) category = "Prime Player";
        else category = "Veteran";

   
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

     
        boolean attacker = (jersey == 7 || jersey == 9 || jersey == 10 || jersey == 11);

        boolean eligible = (age >= 18 && age <= 35 && weightKg < 90);

        String lineup;
        if (category.equals("Prime Player")) {
            if (weightKg < 80) lineup = "Starting Lineup";
            else lineup = "Bench";
        } else {
            lineup = "Bench";
        }

      
        String decision = eligible ? "Play" : "Rest";
        String check = eligible ? "Eligible" : "Not Eligible";
        
        System.out.println("Player Report");
        System.out.println("Player: " + name);
        System.out.println("Age: " + age + " (" + category + ")");
        System.out.println("Height: " + heightCm + " cm");
        System.out.println("Weight: " + weightKg + " kg");
        System.out.println("Jersey: " + jersey);
        System.out.println("Position: " + position);
        System.out.println("Attacker jersey: " + (attacker ? "Yes" : "No"));
        System.out.println("Eligibility: " + check);
        System.out.println("Lineup Decision: " + lineup);
        System.out.println("Final Decision: " + decision);

        input.close();
    }
}
