package lk8pemlan;

import java.io.*;
import java.util.*;

public class FileHandler {
    private String filePath;

    public FileHandler(String filePath) {
        this.filePath = filePath;
    }

    public List<String> baca() {
        List<String> data = new ArrayList<>();
        File f = new File(filePath);

        if (!f.exists()) {
            return data;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    data.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error membaca file: " + e.getMessage());
        }

        return data;
    }

    public void tulis(String text) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(text);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error menulis file: " + e.getMessage());
        }
    }

    public void hapusData() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write("");
        } catch (IOException e) {
            System.out.println("Error menghapus data: " + e.getMessage());
        }
    }
}
