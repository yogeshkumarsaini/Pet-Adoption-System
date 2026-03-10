import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class AdoptionApprovalManager {

    ArrayList<AdoptionRequest> requests = new ArrayList<>();

    public void requestAdoption(int petId, String adopterName) {

        requests.add(new AdoptionRequest(petId, adopterName));

        System.out.println("Adoption request sent to admin");
    }

    public void viewRequests() {

        for (AdoptionRequest r : requests) {

            if (!r.approved)
                r.display();
        }
    }

    public void approveRequest(int petId, PetManager petManager) {

        for (AdoptionRequest r : requests) {

            if (r.petId == petId && !r.approved) {

                Pet p = petManager.findPet(petId);

                if (p != null) {

                    p.adopted = true;
                    r.approved = true;

                    saveAdoptionHistory(p, r.adopterName);

                    System.out.println("Adoption Approved");
                }
            }
        }
    }

    public void saveAdoptionHistory(Pet p, String adopterName) {

        try {

            FileWriter fw = new FileWriter("adoption_history.txt", true);

            fw.write(
                    "PetID:" + p.id +
                    " Name:" + p.name +
                    " AdoptedBy:" + adopterName + "\n"
            );

            fw.close();

        } catch (IOException e) {

            System.out.println("File error");
        }
    }
}