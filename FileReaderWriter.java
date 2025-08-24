import java.io.*;
import java.util.*;

public class FileReaderWriter {
    public static List<String> files = new ArrayList<>();

    public static void fileReader(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            System.out.println("\n Reading Data from file - " + fileName + "\n");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void fileWriter(String fileName, boolean append) {
        try (FileWriter writer = new FileWriter(fileName, append);
             Scanner sc = new Scanner(System.in)) {

            System.out.println("\nEnter the Text (type 'exit' to stop): ");
            while (true) {
                String line = sc.nextLine();
                if (line.equalsIgnoreCase("exit")) break;
                writer.write(line + "\n");
            }

            System.out.println("Write Complete!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        System.out.println("-- Welcome to File Reader and Writer Application --\n");
        Scanner sc = new Scanner(System.in);
        boolean loop = true;

        while (loop) {
            System.out.println("\n1. Read a File");
            System.out.println("2. Write a File");
            System.out.println("Any other number to Exit\n");
            System.out.print("Enter your Option :: ");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    if (!files.isEmpty()) {
                        System.out.println("\nChoose your file to read:");
                        for (int i = 0; i < files.size(); i++) {
                            System.out.println((i + 1) + ". " + files.get(i));
                        }
                        int fileNum = sc.nextInt();
                        String fileName = files.get(fileNum - 1);
                        fileReader(fileName);
                    } else {
                        System.out.println("\nNo files found yet. Please create/write a file first.");
                    }
                    break;

                case 2:
                    System.out.println("\n1. Create a new file");
                    System.out.println("2. Overwrite an existing file");
                    System.out.println("3. Append to an existing file");
                    System.out.print("\nChoose your option: ");
                    int op = sc.nextInt();

                    switch (op) {
                        case 1:
                            System.out.print("\nEnter File Name: ");
                            sc.nextLine();
                            String newFile = sc.nextLine() + ".txt";
                            if (!files.contains(newFile)) {
                                files.add(newFile);
                                fileWriter(newFile, false);
                            } else {
                                System.out.println("File already exists, cannot create.");
                            }
                            break;

                        case 2:
                        case 3:
                            if (!files.isEmpty()) {
                                System.out.println("\nChoose a file:");
                                int index = 1;
                                for (String file : files) {
                                    System.out.println(index++ + ". " + file);
                                }
                                int fileNum = sc.nextInt();
                                String fileName = files.get(fileNum - 1);
                                fileWriter(fileName, op == 3); // overwrite=false, append=true
                            } else {
                                System.out.println("No files available to write. Create a new file first.");
                            }
                            break;

                        default:
                            System.out.println("Wrong choice.");
                            break;
                    }
                    break;

                default:
                    loop = false;
                    System.out.println("\nExiting Application...");
                    break;
            }
        }
        sc.close();
    }
}
