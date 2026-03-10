import java.util.*;

public class PetManager {

    ArrayList<Pet> pets = new ArrayList<>();

    public void addPet(Pet p) {

        pets.add(p);
        System.out.println("Pet Added Successfully");
    }

    public void showPets() {

        for (Pet p : pets) {

            if (!p.adopted)
                p.display();
        }
    }

    public void sortByAge() {

        pets.sort(Comparator.comparingInt(p -> p.age));

        System.out.println("Pets Sorted By Age");
        showPets();
    }

    public void searchByType(String type) {

        boolean found = false;

        for (Pet p : pets) {

            if (p.type.equalsIgnoreCase(type) && !p.adopted) {

                p.display();
                found = true;
            }
        }

        if (!found)
            System.out.println("No pets found");
    }

    public Pet findPet(int id) {

        for (Pet p : pets) {

            if (p.id == id)
                return p;
        }

        return null;
    }

    public void vaccinationReminder() {

        System.out.println("Pets needing vaccination:");

        for (Pet p : pets) {

            if (p.vaccination.equalsIgnoreCase("none") ||
                    p.vaccination.equalsIgnoreCase("pending")) {

                p.display();
            }
        }
    }
}