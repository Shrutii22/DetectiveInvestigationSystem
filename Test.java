package DetectiveInvestigationSystem;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter detective name: ");
        String detectiveName = sc.nextLine();

        System.out.print("Enter detective age: ");
        int detectiveAge = sc.nextInt();

        Detective d = new Detective(detectiveName, detectiveAge);

        try {
            // case creation
            System.out.print("Enter case ID: ");
            int caseId = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter case title: ");
            String title = sc.nextLine();

            Case c = new Case(caseId, title, "OPEN", d);

            // suspects adding part
            System.out.println("Enter number of suspects: ");
            int suspectCount = sc.nextInt();
            sc.nextLine();

            for (int i = 1; i <= suspectCount; i++) {

                System.out.println("\nEnter details for Suspect " + i);

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                c.addSuspect(new Suspect(name, age));
            }

            // witness adding part
            System.out.print("\nEnter number of witnesses: ");
            int witnessCount = sc.nextInt();
            sc.nextLine();

            for (int i = 1; i <= witnessCount; i++) {

                System.out.println("\nEnter details for Witness " + i);

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                Witness w = new Witness(name, age);

                c.addWitness(w);
            }

            // evidence adding part
            System.out.print("\nEnter number of evidence items: ");
            int evidenceCount = sc.nextInt();
            sc.nextLine();

            for (int i = 1; i <= evidenceCount; i++) {

                System.out.println("\nEnter Evidence " + i);

                System.out.print("Evidence type (fingerprint / photograph / cctv): ");
                String type = sc.nextLine();

                System.out.print("Evidence ID: ");
                int evidenceId = sc.nextInt();
                sc.nextLine();

                System.out.print("Description: ");
                String description = sc.nextLine();

                c.createAndAddEvidence(
                        type,
                        evidenceId,
                        description);
            }
            // statements
            System.out.print("\nEnter number of statements: ");
            int statementCount = sc.nextInt();
            sc.nextLine();

            for (int i = 1; i <= statementCount; i++) {

                System.out.println("\nEnter Statement " + i);

                System.out.println("Available witnesses:");

                for (int j = 0; j < c.getWitnesses().size(); j++) {
                    System.out.println(
                            (j + 1) + ". " +
                                    c.getWitnesses().get(j).getName());
                }

                System.out.print("Choose witness number: ");
                int witnessChoice = sc.nextInt();
                sc.nextLine();

                Witness selectedWitness = c.getWitnesses().get(witnessChoice - 1);

                System.out.print("Enter statement: ");
                String statementText = sc.nextLine();

                Statement statement = new Statement(statementText, selectedWitness);

                c.addStatement(statement);
            }
            System.out.println("\n\n===== CASE CREATED =====");
            c.displayCaseSummary();

            System.out.println("\nCurrent Status: " + c.getStatus());

           System.out.print("Do you want to start the investigation? (yes/no): ");
String startChoice = sc.nextLine();

if (startChoice.equalsIgnoreCase("yes")) {

    c.startInvestigation();}

            System.out.println("Case Status: " + c.getStatus());

            System.out.println("\nDo you want to solve the case? (yes/no)");
            String solveChoice = sc.nextLine();

            if (solveChoice.equalsIgnoreCase("yes")) {

                c.solveCase();

                System.out.println("Case Status: " + c.getStatus());

                System.out.println("\nDo you want to close the case? (yes/no)");
                String closeChoice = sc.nextLine();

                if (closeChoice.equalsIgnoreCase("yes")) {

                    c.closeCase();

                    System.out.println("Case Status: " + c.getStatus());
                }
            }

        } catch (InvalidCaseStatusException e) {
            System.out.println(e.getMessage());
        }

    }
}