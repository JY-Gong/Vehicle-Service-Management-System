package Customer;

import java.io.*;
import java.util.ArrayList;

public class FileHelper {

    public static final String DATA_FILE = "database.txt";

    // Read all lines under a specific section e.g. [Users], [Comments]
    public static ArrayList<String> readSection(String sectionName) {
        ArrayList<String> result = new ArrayList<String>();
        try {
            File file = new File(DATA_FILE);
            if (!file.exists()) return result;
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            boolean inSection = false;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.equals("[" + sectionName + "]")) {
                    inSection = true;
                    continue;
                }
                if (line.startsWith("[") && line.endsWith("]")) {
                    inSection = false;
                    continue;
                }
                if (inSection && !line.isEmpty()) {
                    result.add(line);
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading section: " + sectionName);
        }
        return result;
    }

    // Read every line from the file including headers
    public static ArrayList<String> readAllLines() {
        ArrayList<String> lines = new ArrayList<String>();
        try {
            File file = new File(DATA_FILE);
            if (!file.exists()) return lines;
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
        return lines;
    }

    // Write all lines back to the file (overwrites)
    public static void writeAllLines(ArrayList<String> lines) {
        try {
            FileWriter writer = new FileWriter(DATA_FILE, false);
            for (String line : lines) {
                writer.write(line + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }

    // Replace all lines inside a section with new lines
    public static void updateSection(String sectionName, ArrayList<String> newSectionLines) {
        ArrayList<String> allLines = readAllLines();
        ArrayList<String> result = new ArrayList<String>();
        boolean inSection = false;
        boolean sectionFound = false;

        for (String line : allLines) {
            String trimmed = line.trim();
            if (trimmed.equals("[" + sectionName + "]")) {
                inSection = true;
                sectionFound = true;
                result.add(line);
                for (String newLine : newSectionLines) {
                    result.add(newLine);
                }
                continue;
            }
            if (trimmed.startsWith("[") && trimmed.endsWith("]")) {
                inSection = false;
            }
            if (!inSection) {
                result.add(line);
            }
        }

        if (!sectionFound) {
            result.add("[" + sectionName + "]");
            for (String newLine : newSectionLines) {
                result.add(newLine);
            }
        }

        writeAllLines(result);
    }

    // Append one line inside a specific section
    public static void appendToSection(String sectionName, String newLine) {
        ArrayList<String> existing = readSection(sectionName);
        existing.add(newLine);
        updateSection(sectionName, existing);
    }

    // Make sure the data file exists
    public static void ensureFileExists() {
        try {
            File file = new File(DATA_FILE);
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error creating file.");
        }
    }
}
