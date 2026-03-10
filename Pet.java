public class Pet {

    private static int counter = 100;

    int id;
    String name;
    String type;
    int age;
    String vaccination;
    boolean adopted;

    public Pet(String name, String type, int age, String vaccination) {
        this.id = counter++;
        this.name = name;
        this.type = type;
        this.age = age;
        this.vaccination = vaccination;
        this.adopted = false;
    }

    public String getAgeCategory() {

        if (age <= 1)
            return "Baby";
        else if (age <= 5)
            return "Adult";
        else
            return "Senior";
    }

    public void display() {

        System.out.println(
                "ID: " + id +
                " | Name: " + name +
                " | Type: " + type +
                " | Age: " + age +
                " | Category: " + getAgeCategory() +
                " | Vaccination: " + vaccination +
                " | Adopted: " + adopted
        );
    }
}