import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Admin admin = new Admin();
        PetManager petManager = new PetManager();
        AdoptionApprovalManager approvalManager = new AdoptionApprovalManager();

        if (!admin.login())
            return;

        while (true) {

            System.out.println("\n===== PET ADOPTION SYSTEM =====");

            System.out.println("1 Add Pet");
            System.out.println("2 View Pets");
            System.out.println("3 Sort Pets By Age");
            System.out.println("4 Search Pet By Type");
            System.out.println("5 Request Adoption");
            System.out.println("6 Approve Adoption");
            System.out.println("7 Vaccination Reminder");
            System.out.println("8 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Pet Name: ");
                    String name = sc.next();

                    System.out.print("Type (Dog/Cat): ");
                    String type = sc.next();

                    System.out.print("Age: ");
                    int age = sc.nextInt();

                    System.out.print("Vaccination (done/pending/none): ");
                    String vac = sc.next();

                    petManager.addPet(new Pet(name, type, age, vac));
                    break;

                case 2:

                    petManager.showPets();
                    break;

                case 3:

                    petManager.sortByAge();
                    break;

                case 4:

                    System.out.print("Enter type: ");
                    String t = sc.next();

                    petManager.searchByType(t);
                    break;

                case 5:

                    System.out.print("Enter Pet ID: ");
                    int pid = sc.nextInt();

                    System.out.print("Adopter Name: ");
                    String adopter = sc.next();

                    approvalManager.requestAdoption(pid, adopter);
                    break;

                case 6:

                    approvalManager.viewRequests();

                    System.out.print("Enter Pet ID to approve: ");
                    int approveId = sc.nextInt();

                    approvalManager.approveRequest(approveId, petManager);
                    break;

                case 7:

                    petManager.vaccinationReminder();
                    break;

                case 8:

                    FileManager.savePets(petManager.pets);

                    System.out.println("Data saved. Exiting system.");

                    System.exit(0);
            }
        }
    }
}