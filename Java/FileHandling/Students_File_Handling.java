

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Students_File_Handling {

    public static void main(String[] args) {

        try {
            FileReader fr1 = new FileReader("firstName.txt");
            FileReader fr2 = new FileReader("lastName.txt");

            BufferedReader br1 = new BufferedReader(fr1);
            BufferedReader br2 = new BufferedReader(fr2);

            String firstName;
            String lastName;

            int count = 1;

            while ((firstName = br1.readLine()) != null &&
                   (lastName = br2.readLine()) != null) {

                System.out.println("Student " + count + ": "
                                   + firstName + " " + lastName);

                count++;
            }

            br1.close();
            br2.close();

        }
        catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }
}
