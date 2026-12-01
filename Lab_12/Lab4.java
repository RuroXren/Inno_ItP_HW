package Lab_12;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Scanner;

public class Lab4 {
    public static void saveImage(String imageUrl) {
        URL url;
        try {
            url = new URL(imageUrl);
        } catch (MalformedURLException e) {
            System.out.println("Wrong url: " + e.getMessage());
            return;
        }
        String fileName = url.getFile();
        int index = fileName.lastIndexOf("/");
        if (index == -1 || index == fileName.length() - 1) {
            System.out.println("No file name in url");
            return;
        }
        File folder = new File("figures");
        if (!folder.exists() && !folder.mkdir()) {
            System.out.println("Cannot create folder figures");
            return;
        }
        String destName = "figures" + fileName.substring(index);
        System.out.println(destName);
        try (InputStream is = url.openStream();
                OutputStream os = new FileOutputStream(destName)) {
            byte[] b = new byte[2048];
            int length;
            while ((length = is.read(b)) != -1) {
                os.write(b, 0, length);
            }
            System.out.println("Saved");
        } catch (FileNotFoundException e) {
            System.out.println("Cannot write file: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Cannot download file: " + e.getMessage());
        } catch (SecurityException e) {
            System.out.println("No permission: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter url:");
        saveImage(s.nextLine());
    }
}