public class AdoptionRequest {

    int petId;
    String adopterName;
    boolean approved;

    public AdoptionRequest(int petId, String adopterName) {

        this.petId = petId;
        this.adopterName = adopterName;
        this.approved = false;
    }

    public void display() {

        System.out.println(
                "PetID: " + petId +
                " | Adopter: " + adopterName +
                " | Approved: " + approved
        );
    }
}