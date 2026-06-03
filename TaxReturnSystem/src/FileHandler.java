import java.io.*;

public class FileHandler {

    // Method to save data to file
    public void saveToFile(String name, String address, String contact,
                           String employment, double income,
                           double ex1, double ex2, double tax) {

        try {
            // Open file in append mode
            FileWriter fw = new FileWriter("tax.txt", true);
            PrintWriter pw = new PrintWriter(fw);

            pw.println("===== TAX REPORT =====");
            pw.println("Name: " + name);
            pw.println("Address: " + address);
            pw.println("Contact: " + contact);
            pw.println("Employment: " + employment);
            pw.println("Income: " + income);
            pw.println("Exemption 1: " + ex1);
            pw.println("Exemption 2: " + ex2);
            pw.println("Tax: " + tax);
            pw.println("======================");

            pw.close();

            System.out.println("Data saved to file");

        } catch (Exception e) {
            System.out.println("Error writing to file");
        }
    }
}