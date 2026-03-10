import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {

    public static void savePets(ArrayList<Pet> pets) {

        try {

            FileWriter fw = new FileWriter("pets.txt");

            for (Pet p : pets) {

                fw.write(
                        p.id + "," +
                        p.name + "," +
                        p.type + "," +
                        p.age + "," +
                        p.vaccination + "," +
                        p.adopted + "\n"
                );
            }

            fw.close();

        } catch (IOException e) {

            System.out.println("Error saving file");
        }
    }
}