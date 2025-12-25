import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final String DATA_DIR = "file_data";

    public static void showFileManager(Scanner sanz) {
        initializeSystem();

        System.out.println("==========================================");
        System.out.println("         BASIC FILE MANAGER");
        System.out.println("==========================================");
        System.out.println();

        boolean running = true;

        while (running) {
            System.out.println("\nMAIN MENU:");
            System.out.println("1. CREATE New File");
            System.out.println("2. WRITE to File");
            System.out.println("3. READ File");
            System.out.println("4. DELETE File");
            System.out.println("5. LIST Files");
            System.out.println("6. EXIT");
            System.out.print("\nEnter choice: ");

            String choice = sanz.nextLine().trim();

            switch (choice) {
                case "1" -> createFile(sanz);
                case "2" -> writeFile(sanz);
                case "3" -> readFile(sanz);
                case "4" -> deleteFile(sanz);
                case "5" -> listFiles();
                case "6" -> {
                    System.out.println("\nExiting program...");
                    running = false;
                }
                default -> System.out.println("\nInvalid choice!");
            }
        }
    }

    private static void initializeSystem() {
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
        } catch (IOException e) {
            System.out.println("Error creating directory: " + e.getMessage());
        }
    }

    private static void createFile(Scanner sanz) {
        System.out.println("\n=== CREATE NEW FILE ===");
        System.out.print("Enter file name: ");
        String fileName = sanz.nextLine().trim();

        if (fileName.isEmpty()) {
            System.out.println("File name cannot be empty!");
            return;
        }

        String fullFileName = DATA_DIR + "/" + fileName + ".txt";
        Path filePath = Paths.get(fullFileName);

        try {
            if (Files.exists(filePath)) {
                System.out.println("File already exists!");
                return;
            }

            Files.createFile(filePath);
            System.out.println("File created: " + fileName + ".txt");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void writeFile(Scanner sanz) {
        System.out.println("\n=== WRITE TO FILE ===");

        File dir = new File(DATA_DIR);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.out.println("No files available!");
            return;
        }

        System.out.println("Available files:");
        for (int i = 0; i < files.length; i++) {
            System.out.println((i + 1) + ". " + files[i].getName());
        }

        System.out.print("\nEnter file name: ");
        String fileName = sanz.nextLine().trim();

        String fullFileName = DATA_DIR + "/" + fileName + (fileName.endsWith(".txt") ? "" : ".txt");
        Path filePath = Paths.get(fullFileName);

        if (!Files.exists(filePath)) {
            System.out.println("File does not exist!");
            return;
        }

        System.out.println("\nEnter content (type 'END' on new line to finish):");
        StringBuilder content = new StringBuilder();
        String line;

        while (true) {
            line = sanz.nextLine();
            if (line.equals("END")) {
                break;
            }
            content.append(line).append("\n");
        }

        try {
            Files.writeString(filePath, content.toString(), StandardOpenOption.APPEND);
            System.out.println("Content written successfully!");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void readFile(Scanner sanz) {
        System.out.println("\n=== READ FILE ===");

        File dir = new File(DATA_DIR);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.out.println("No files available!");
            return;
        }

        System.out.println("Available files:");
        for (int i = 0; i < files.length; i++) {
            System.out.println((i + 1) + ". " + files[i].getName());
        }

        System.out.print("\nEnter file name: ");
        String fileName = sanz.nextLine().trim();

        String fullFileName = DATA_DIR + "/" + fileName + (fileName.endsWith(".txt") ? "" : ".txt");
        Path filePath = Paths.get(fullFileName);

        if (!Files.exists(filePath)) {
            System.out.println("File does not exist!");
            return;
        }

        try {
            System.out.println("\n=== FILE CONTENT ===");
            List<String> lines = Files.readAllLines(filePath);
            for (String line1 : lines) {
                System.out.println(line1);
            }
            System.out.println("=== END OF FILE ===");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteFile(Scanner sanz) {
        System.out.println("\n=== DELETE FILE ===");

        File dir = new File(DATA_DIR);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.out.println("No files available!");
            return;
        }

        System.out.println("Available files:");
        for (int i = 0; i < files.length; i++) {
            System.out.println((i + 1) + ". " + files[i].getName());
        }

        System.out.print("\nEnter file name to delete: ");
        String fileName = sanz.nextLine().trim();

        String fullFileName = DATA_DIR + "/" + fileName + (fileName.endsWith(".txt") ? "" : ".txt");
        Path filePath = Paths.get(fullFileName);

        if (!Files.exists(filePath)) {
            System.out.println("File does not exist!");
            return;
        }

        System.out.print("Are you sure? (YES/NO): ");
        String confirm = sanz.nextLine().trim().toUpperCase();

        if (confirm.equals("YES")) {
            try {
                Files.delete(filePath);
                System.out.println("File deleted successfully!");
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void listFiles() {
        System.out.println("\n=== FILE LIST ===");

        File dir = new File(DATA_DIR);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.out.println("No files found!");
            return;
        }

        System.out.println("Files in directory:");
        for (int i = 0; i < files.length; i++) {
            System.out.printf("%d. %s (%d bytes)%n",
                    i + 1,
                    files[i].getName(),
                    files[i].length());
        }
    }

    public static void showRPSLSGame(Scanner sanz) {
        GameEngine game = new GameEngine(sanz);
        game.startGame();
    }

    public static void showsearchEngine(Scanner sanz) {
        SearchEngine searchEngine = new SearchEngine(sanz);
        searchEngine.start();
    }

    public static void showNegativeElementProcessor() {
        ArrayProcessor processor = new ArrayProcessor();
        processor.processArray();
    }

    public static void showNumberSystemConverter(Scanner sanz) {
        NumberConverter converter = new NumberConverter();
        converter.start();
    }

    public static void showByteStreamFileHandler(Scanner sanz) {
        FileHandler handler = new FileHandler();
        handler.processFiles();
    }

    public static void showStudentClassDemo(Scanner sanz) {
        System.out.println("==================================================");
        System.out.println("         STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("==================================================");
        System.out.println();

        Student[] students = new Student[3];

        students[0] = new Student(101, "Ryzel Ann Cuarteron");
        students[1] = new Student(102, "John Patrick Conwi");
        students[2] = new Student(103, "Jehan Sayon");

        System.out.println("STUDENT LIST:");
        System.out.println("-------------");
        for (int i = 0; i < students.length; i++) {
            System.out.println("Student " + (i+1) + ": " + students[i].getName() + " (ID: " + students[i].getIdNumber() + ")");
        }
        System.out.println();

        System.out.println("ENTER STUDENT GRADES");
        System.out.println("--------------------");

        for (Student student : students) {
            System.out.println("\nFor " + student.getName() + ":");
            System.out.print("Enter credit hours earned: ");
            int hours = sanz.nextInt();

            System.out.print("Enter points earned: ");
            int points = sanz.nextInt();

            student.setCreditHoursEarned(hours);
            student.setPointsEarned(points);

            sanz.nextLine();
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.println("            STUDENT ACADEMIC RECORDS");
        System.out.println("=".repeat(50));

        for (int i = 0; i < students.length; i++) {
            System.out.println("\nSTUDENT " + (i+1) + ":");
            students[i].displayStudentInfo();
            System.out.println("-".repeat(40));
        }

        displayClassStatistics(students);
    }

    private static void displayClassStatistics(Student[] students) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           CLASS STATISTICS");
        System.out.println("=".repeat(50));

        double totalGPA = 0;
        double highestGPA = 0;
        String topStudent = "";

        for (Student student : students) {
            double gpa = student.getGPA();
            totalGPA += gpa;

            if (gpa > highestGPA) {
                highestGPA = gpa;
                topStudent = student.getName();
            }
        }

        double averageGPA = totalGPA / students.length;

        System.out.printf("Average Class GPA: %.2f%n", averageGPA);
        System.out.printf("Highest GPA: %.2f (%s)%n", highestGPA, topStudent);
        System.out.println("Total Students: " + students.length);
    }

    public static void showTestCircle(Scanner sanz) {
        class Circle {
            private double radius;
            private double area;
            private double diameter;

            public Circle() {
                radius = 1;
            }

            public void setRadius(double radius) {
                this.radius = radius;
            }

            public double getRadius() {
                return radius;
            }

            public void computeDiameter() {
                diameter = 2 * radius;
            }

            public void computeArea() {
                area = 3.14 * radius * radius;
            }

            public double getDiameter() {
                return diameter;
            }

            public double getArea() {
                return area;
            }
        }

        Circle circle1 = new Circle();
        Circle circle2 = new Circle();
        Circle circle3 = new Circle();

        circle1.setRadius(5.0);

        circle2.setRadius(10.0);

        circle1.computeDiameter();
        circle1.computeArea();
        System.out.println("Circle 1 (radius = " + circle1.getRadius() + "):");
        System.out.println(" Diameter = " + circle1.getDiameter());
        System.out.println(" Area = " + circle1.getArea());

        circle2.computeDiameter();
        circle2.computeArea();
        System.out.println("\nCircle 2 (radius = " + circle2.getRadius() + "):");
        System.out.println(" Diameter = " + circle2.getDiameter());
        System.out.println(" Area = " + circle2.getArea());

        circle3.computeDiameter();
        circle3.computeArea();
        System.out.println("\nCircle 3 (radius = " + circle3.getRadius() + "):");
        System.out.println(" Diameter = " + circle3.getDiameter());
        System.out.println(" Area = " + circle3.getArea());
    }

    public static void main(String[] args) {
        Scanner sanz = new Scanner(System.in);
        ArrayList<String> menu = new ArrayList<>();

        // 1. Populate the menu list
        menu.add("My Profile Formated Operation");
        menu.add("Iteration between Odd and Even Number using While Loop");
        menu.add("Restriction using Do While");
        menu.add("Asterisk using For Loop");
        menu.add("Negative Element");
        menu.add("Search Application");
        menu.add("Rock-Paper-Scissor-Lizard-Spock Game Application");
        menu.add("Create, Write, Read, Delete");
        menu.add("NUMBER SYSTEM CONVERSION APPLICATION");
        menu.add("Byte Stream Classes");
        menu.add("Classes, Objects, Inheritance");
        menu.add("OOP Concept");
        menu.add("Exit");

        int choice = 0;

        // 2. Loop to keep the menu running until user exits
        do {
            System.out.print("\n=== Compilation ===\n");

            // 3. Print the ArrayList manually
            for (int i = 0; i < menu.size(); i++) {
                System.out.println((i + 1) + ". " + menu.get(i));
            }

            System.out.print("\nEnter your choice: ");

            // Validate input
            if (sanz.hasNextInt()) {
                choice = sanz.nextInt();
                sanz.nextLine(); // Consume newline left-over

                // 4. Handle the specific choice
                switch (choice) {
                    case 1:
                        showProfile();
                        break;
                    case 2:
                        showIteration(sanz);
                        break;
                    case 3:
                        showRestriction(sanz);
                        break;
                    case 4:
                        showAsteriskPattern();
                        break;
                    case 5:
                        showNegativeElementProcessor();
                        break;
                    case 6:
                        showsearchEngine(sanz);
                        break;
                    case 7:
                        showRPSLSGame(sanz);
                        break;
                    case 8:
                        showFileManager(sanz);
                        break;
                    case 9:
                        showNumberSystemConverter(sanz);
                        break;
                    case 10:
                        showByteStreamFileHandler(sanz);
                        break;
                    case 11:
                        showStudentClassDemo(sanz);
                        break;
                    case 12:
                        showTestCircle(sanz);
                        break;
                    case 13:
                        System.out.println("Exiting program...");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } else {
                System.out.println("Please enter a valid number.");
                sanz.next(); // Clear invalid input
            }

        } while (choice != 13); // Loop until the last option (Exit) is chosen

        sanz.close();
    }

    // ==========================================
    // FEATURE METHODS
    // ==========================================

    public static void showAsteriskPattern() {
        PatternPrinter printer = new PatternPrinter();
        printer.printDiamondPattern();
    }

    public static void showRestriction(Scanner sanz) {
        String myPassword = "password123";
        int maxAttempts = 4;
        int attempts = 0;
        boolean isAuthenticated = false;

        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║            PASSWORD AUTHENTICATION SYSTEM            ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println();

        System.out.println("⚠️  SECURITY NOTICE:");
        System.out.println("• You have " + maxAttempts + " attempts to enter the correct password");
        System.out.println("• Account will be locked for 24 hours after " + maxAttempts + " failed attempts");
        System.out.println("─".repeat(55));

        do {
            attempts++;

            System.out.print("\nAttempt " + attempts + "/" + maxAttempts + " - Enter password: ");
            String userInput = sanz.nextLine();

            if (userInput.equals(myPassword)) {
                isAuthenticated = true;
                System.out.println("\n" + "═".repeat(55));
                System.out.println("✅ ACCESS GRANTED! Authentication successful.");
                System.out.println("═".repeat(55));
                break;
            } else {
                System.out.println("❌ Incorrect password!");

                if (attempts < maxAttempts) {
                    int remaining = maxAttempts - attempts;
                    System.out.println("   Remaining attempts: " + remaining);

                    if (remaining == 1) {
                        System.out.println("   ⚠️  Last attempt! Hint: Password contains '123!'");
                    }
                }
            }

        } while (attempts < maxAttempts);

        if (!isAuthenticated) {
            System.out.println("\n" + "⚠".repeat(55));
            System.out.println("🚫 ACCOUNT LOCKED!");
            System.out.println("⚠".repeat(55));
            System.out.println("\nYou have exceeded the maximum number of password attempts.");
            System.out.println("Your account has been disabled for 24 hours for security reasons.");
        }
    }

    public static void showIteration(Scanner sanz) {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║       ODD & EVEN STRING ITERATION PROGRAM           ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println();

        System.out.print("Enter first string: ");
        String firstString = sanz.nextLine();

        System.out.print("Enter second string: ");
        String secondString = sanz.nextLine();

        // Check if strings are different
        if (firstString.equals(secondString)) {
            System.out.println("\n⚠️  Warning: Strings are the same! Please enter different strings.");
            System.out.print("Enter second string (different from first): ");
            secondString = sanz.nextLine();
        }

        System.out.println();
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("                  ITERATION RESULTS                    ");
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println();

        // Initialize counter for while loop
        int iteration = 1;

        // While loop to iterate 10 times
        while (iteration <= 10) {
            System.out.print("Iteration " + iteration + ": ");

            // Check if iteration is odd or even
            if (iteration % 2 != 0) { // Odd iteration
                System.out.println(firstString.toUpperCase() + " (ODD)");
            } else { // Even iteration
                System.out.println(secondString.toLowerCase() + " (EVEN)");
            }

            // Increment iteration counter
            iteration++;
        }

        System.out.println();
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("           SUMMARY OF ITERATION PATTERN                ");
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("• Total Iterations: 10");
        System.out.println("• Odd iterations (1,3,5,7,9): " + firstString.toUpperCase());
        System.out.println("• Even iterations (2,4,6,8,10): " + secondString.toLowerCase());
    }

    public static void showProfile() {
        // ============ PERSONAL DATA ============
        String fullName = "Wilber G. Sanchez";
        int age = 22;
        String address = "Municipality of Marihatag SDS";
        String email = "wilmersancehz@gmail.com";
        String status = "Single";
        String contactNumber = "0912-345-6789";
        String birthday = "May 15, 2002";
        String gender = "Male";

        // ============ EDUCATION BACKGROUND ============
        List<String> education = new ArrayList<>();
        education.add("Amontay Elementary School (2008-2014)");
        education.add("Sto. Niño National High School (2014-2020)");
        education.add("Currently: Computer Science Student");

        // ============ LEVEL OF EXPERTISE ============
        Map<String, String> expertise = new LinkedHashMap<>();
        expertise.put("Java Programming", "Intermediate");
        expertise.put("Web Development", "Basic");
        expertise.put("Database Management", "Basic");
        expertise.put("Problem Solving", "Good");
        expertise.put("Team Collaboration", "Good");

        // ============ TECHNICAL SKILLS ============
        List<String> technicalSkills = Arrays.asList(
                "Java Programming",
                "HTML/CSS Basics",
                "MySQL Database",
                "Object-Oriented Programming",
                "Git Version Control"
        );

        // ============ COURSE SUBJECTS ============
        List<String> relevantSubjects = Arrays.asList(
                "Data Structures and Algorithms",
                "Computer Programming",
                "Web Development",
                "Database Systems",
                "Software Engineering",
                "Networking Fundamentals"
        );

        // ============ ACHIEVEMENTS ============
        List<String> achievements = Arrays.asList(
                "Dean's Lister (2022-2023)",
                "Programming Competition Participant",
                "Student Leadership Award",
                "Academic Scholarship Grantee"
        );

        // ============ DISPLAY RESUME ============
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║                  RESUME / CURRICULUM VITAE           ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println();

        // Personal Information Section
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("                    PERSONAL INFORMATION                ");
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("┌──────────────────────────────────────────────────────┐");
        System.out.printf("│ Name:     %-40s │\n", fullName);
        System.out.printf("│ Age:      %-40d │\n", age);
        System.out.printf("│ Address:  %-40s │\n", address);
        System.out.printf("│ Email:    %-40s │\n", email);
        System.out.printf("│ Contact:  %-40s │\n", contactNumber);
        System.out.printf("│ Status:   %-40s │\n", status);
        System.out.printf("│ Birthday: %-40s │\n", birthday);
        System.out.printf("│ Gender:   %-40s │\n", gender);
        System.out.println("└──────────────────────────────────────────────────────┘");
        System.out.println();

        // Level of Expertise Section
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("                LEVEL OF EXPERTISE & SKILLS            ");
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("┌──────────────────────────────────────────────────────┐");

        for (Map.Entry<String, String> entry : expertise.entrySet()) {
            System.out.printf("│ %-30s %-20s │\n", "• " + entry.getKey(), "[" + entry.getValue() + "]");
        }
        System.out.println("└──────────────────────────────────────────────────────┘");
        System.out.println();
        
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║             END OF RESUME - THANK YOU!               ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
    }
}

class NumberConverter {
    private Scanner scanner;

    public NumberConverter() {
        scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("==================================");
        System.out.println("   NUMBER SYSTEM CONVERTER");
        System.out.println("==================================");

        boolean continueConverting = true;

        while (continueConverting) {
            displayMenu();
            int choice = getChoice();

            if (choice == 5) {
                continueConverting = false;
                continue;
            }

            performConversion(choice);

            System.out.print("\nConvert another number? (yes/no): ");
            String response = scanner.nextLine().toLowerCase();
            if (!response.equals("yes")) {
                continueConverting = false;
            }
        }

        System.out.println("\nThank you for using Number System Converter!");
        scanner.close();
    }

    private void displayMenu() {
        System.out.println("\n--- SELECT CONVERSION TYPE ---");
        System.out.println("1. Binary to Decimal");
        System.out.println("2. Binary to Hexadecimal");
        System.out.println("3. Decimal to Binary");
        System.out.println("4. Decimal to Hexadecimal");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");
    }

    private int getChoice() {
        int choice = 0;
        boolean valid = false;

        while (!valid) {
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice >= 1 && choice <= 5) {
                    valid = true;
                } else {
                    System.out.print("Please enter 1-5: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter 1-5: ");
            }
        }

        return choice;
    }

    private void performConversion(int choice) {
        System.out.print("\nEnter number: ");
        String input = scanner.nextLine();

        String result = "";

        switch (choice) {
            case 1:
                result = binaryToDecimal(input);
                System.out.println("Binary " + input + " = Decimal " + result);
                break;
            case 2:
                result = binaryToHex(input);
                System.out.println("Binary " + input + " = Hexadecimal " + result);
                break;
            case 3:
                result = decimalToBinary(input);
                System.out.println("Decimal " + input + " = Binary " + result);
                break;
            case 4:
                result = decimalToHex(input);
                System.out.println("Decimal " + input + " = Hexadecimal " + result);
                break;
        }
    }

    private String binaryToDecimal(String binary) {
        try {
            int decimal = Integer.parseInt(binary, 2);
            return Integer.toString(decimal);
        } catch (NumberFormatException e) {
            return "Invalid binary number!";
        }
    }

    private String binaryToHex(String binary) {
        try {
            int decimal = Integer.parseInt(binary, 2);
            return Integer.toHexString(decimal).toUpperCase();
        } catch (NumberFormatException e) {
            return "Invalid binary number!";
        }
    }

    private String decimalToBinary(String decimal) {
        try {
            int num = Integer.parseInt(decimal);
            return Integer.toBinaryString(num);
        } catch (NumberFormatException e) {
            return "Invalid decimal number!";
        }
    }

    private String decimalToHex(String decimal) {
        try {
            int num = Integer.parseInt(decimal);
            return Integer.toHexString(num).toUpperCase();
        } catch (NumberFormatException e) {
            return "Invalid decimal number!";
        }
    }
}

class FileHandler {

    public void processFiles() {
        System.out.println("==========================================");
        System.out.println("   BYTE STREAM FILE HANDLING SYSTEM");
        System.out.println("==========================================");

        try {
            createSampleFile();

            int[] numbers = readNumbersFromFile();

            if (numbers == null) {
                System.out.println("Error reading numbers from file.");
                return;
            }

            System.out.println("\nNumbers read from data.txt:");
            System.out.println("First number: " + numbers[0]);
            System.out.println("Second number: " + numbers[1]);

            // Step 3: Perform addition
            int result = numbers[0] + numbers[1];
            System.out.println("\nCalculation:");
            System.out.println(numbers[0] + " + " + numbers[1] + " = " + result);

            writeResultToFile(numbers[0], numbers[1], result);

            displayResultFile();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void createSampleFile() throws IOException {
        File dataFile = new File("data.txt");

        if (!dataFile.exists()) {
            System.out.println("Creating data.txt with sample numbers...");

            FileOutputStream fos = null;
            try {
                fos = new FileOutputStream("data.txt");
                String sampleData = "25\n42\n";  
                fos.write(sampleData.getBytes());
                System.out.println("data.txt created successfully!");
            } finally {
                if (fos != null) {
                    fos.close();
                }
            }
        } else {
            System.out.println("data.txt already exists.");
        }
    }

    private int[] readNumbersFromFile() throws IOException {
        FileInputStream fis = null;
        int[] numbers = new int[2];

        try {
            fis = new FileInputStream("data.txt");

            byte[] fileContent = fis.readAllBytes();
            String content = new String(fileContent);

            // Split by newline to get numbers
            String[] lines = content.split("\n");

            if (lines.length >= 2) {
                numbers[0] = Integer.parseInt(lines[0].trim());
                numbers[1] = Integer.parseInt(lines[1].trim());
                return numbers;
            } else {
                System.out.println("Error: data.txt should contain two numbers on separate lines.");
                return null;
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format in data.txt");
            return null;
        } catch (FileNotFoundException e) {
            System.out.println("Error: data.txt file not found!");
            return null;
        } finally {
            if (fis != null) {
                fis.close();
            }
        }
    }

    private void writeResultToFile(int num1, int num2, int result) throws IOException {
        FileOutputStream fos = null;

        try {
            fos = new FileOutputStream("result.txt");

            String output = String.format("The result of adding the %d and %d is equal to %d",
                    num1, num2, result);

            // Convert string to bytes and write to file
            byte[] outputBytes = output.getBytes();
            fos.write(outputBytes);

            System.out.println("\nResult written to result.txt successfully!");

        } finally {
            if (fos != null) {
                fos.close();
            }
        }
    }

    private void displayResultFile() throws IOException {
        FileInputStream fis = null;

        try {
            fis = new FileInputStream("result.txt");

            System.out.println("\nContent of result.txt:");
            System.out.println("-----------------------");

            // Read and display the file content
            int byteData;
            while ((byteData = fis.read()) != -1) {
                System.out.print((char) byteData);
            }
            System.out.println("\n-----------------------");

        } finally {
            if (fis != null) {
                fis.close();
            }
        }
    }
}

class Student {
    // Fields
    private int idNumber;
    private String name;
    private int creditHoursEarned;
    private int pointsEarned;
    private double gradePointAverage;

    public Student() {
        this.idNumber = 9999;
        this.name = "Unknown Student";
        this.gradePointAverage = 4.0;
        this.creditHoursEarned = 0;
        this.pointsEarned = 0;
    }

    public Student(int id, String name) {
        this.idNumber = id;
        this.name = name;
        this.gradePointAverage = 4.0; // Default GPA
        this.creditHoursEarned = 0;
        this.pointsEarned = 0;
    }

    public Student(int id, String name, int hours, int points) {
        this.idNumber = id;
        this.name = name;
        this.creditHoursEarned = hours;
        this.pointsEarned = points;
        calculateGPA();
    }

    public void setStudentInfo(int hours, int points) {
        this.creditHoursEarned = hours;
        this.pointsEarned = points;
        calculateGPA();
    }

    private void calculateGPA() {
        if (creditHoursEarned > 0) {
            gradePointAverage = (double) pointsEarned / creditHoursEarned;
        } else {
            gradePointAverage = 0.0;
        }
    }

    public void displayStudentInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID Number: " + idNumber);
        System.out.println("Credit Hours Earned: " + creditHoursEarned);
        System.out.println("Points Earned: " + pointsEarned);
        System.out.printf("Grade Point Average: %.2f%n", getGPA());
        System.out.println("Academic Standing: " + getAcademicStanding());
    }

    public String getAcademicStanding() {
        double gpa = getGPA();
        if (gpa >= 3.5) return "Dean's Lister";
        else if (gpa >= 3.0) return "Excellent";
        else if (gpa >= 2.0) return "Good Standing";
        else if (gpa >= 1.0) return "Probation";
        else return "Academic Warning";
    }

    public double getGPA() {
        calculateGPA();
        return gradePointAverage;
    }

    public int getIdNumber() {
        return idNumber;
    }

    public String getName() {
        return name;
    }

    public int getCreditHoursEarned() {
        return creditHoursEarned;
    }

    public int getPointsEarned() {
        return pointsEarned;
    }

    public void setIdNumber(int idNumber) {
        this.idNumber = idNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCreditHoursEarned(int creditHoursEarned) {
        this.creditHoursEarned = creditHoursEarned;
        calculateGPA();
    }

    public void setPointsEarned(int pointsEarned) {
        this.pointsEarned = pointsEarned;
        calculateGPA();
    }
}

class GameEngine {
    private Scanner scanner;
    private Random random;
    private String[] choices = {"Rock", "Paper", "Scissors", "Lizard", "Spock"};

    // Game rules matrix
    private String[][] rules = {
            // Rock, Paper, Scissors, Lizard, Spock
            {"Draw", "Lose", "Win",  "Win",  "Lose"},  // Rock
            {"Win",  "Draw", "Lose", "Lose", "Win"},   // Paper
            {"Lose", "Win",  "Draw", "Win",  "Lose"},  // Scissors
            {"Lose", "Win",  "Lose", "Draw", "Win"},   // Lizard
            {"Win",  "Lose", "Win",  "Lose", "Draw"}   // Spock
    };

    public GameEngine(Scanner sc) {
        scanner = sc;
        random = new Random();
    }

    public void startGame() {
        displayWelcome();

        boolean playAgain = true;

        while (playAgain) {
            displayGameModeMenu();
            int gameMode = getValidInput(1, 3, "Select game mode");

            switch (gameMode) {
                case 1:
                    playPlayerVsPlayer();
                    break;
                case 2:
                    playPlayerVsComputer();
                    break;
                case 3:
                    playComputerVsComputer();
                    break;
            }

            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");
            System.out.println();
        }

        displayGoodbye();
    }

    private void displayWelcome() {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║          ROCK-PAPER-SCISSORS-LIZARD-SPOCK GAME                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("Game Rules:");
        System.out.println("• Scissors cuts Paper");
        System.out.println("• Paper covers Rock");
        System.out.println("• Rock crushes Lizard");
        System.out.println("• Lizard poisons Spock");
        System.out.println("• Spock smashes Scissors");
        System.out.println("• Scissors decapitates Lizard");
        System.out.println("• Lizard eats Paper");
        System.out.println("• Paper disproves Spock");
        System.out.println("• Spock vaporizes Rock");
        System.out.println("• Rock crushes Scissors");
        System.out.println();
    }

    private void displayGameModeMenu() {
        System.out.println("════════════════════════════════════════════════════════════════");
        System.out.println("                     SELECT GAME MODE                         ");
        System.out.println("════════════════════════════════════════════════════════════════");
        System.out.println("[1] Player vs Player");
        System.out.println("[2] Player vs Computer");
        System.out.println("[3] Computer vs Computer (Simulation)");
        System.out.println("════════════════════════════════════════════════════════════════");
    }

    private void displayChoiceMenu() {
        System.out.println("\n~~~Rock-Paper-Scissor-Lizard-Spock~~~");
        System.out.println("[1] Rock");
        System.out.println("[2] Paper");
        System.out.println("[3] Scissors");
        System.out.println("[4] Lizard");
        System.out.println("[5] Spock");
    }

    private void playPlayerVsPlayer() {
        System.out.println("\n════════════════════════════════════════════════════════════════");
        System.out.println("                    PLAYER VS PLAYER MODE                     ");
        System.out.println("════════════════════════════════════════════════════════════════");

        displayChoiceMenu();

        int player1Choice = getValidInput(1, 5, "Player 1 Choice");
        int player2Choice = getValidInput(1, 5, "Player 2 Choice");

        String result = determineWinner(player1Choice - 1, player2Choice - 1);

        displayResults(player1Choice, player2Choice, result, "Player 1", "Player 2");
    }

    private void playPlayerVsComputer() {
        System.out.println("\n════════════════════════════════════════════════════════════════");
        System.out.println("                   PLAYER VS COMPUTER MODE                    ");
        System.out.println("════════════════════════════════════════════════════════════════");

        displayChoiceMenu();

        int playerChoice = getValidInput(1, 5, "Your Choice");
        int computerChoice = random.nextInt(5) + 1;

        String result = determineWinner(playerChoice - 1, computerChoice - 1);

        displayResults(playerChoice, computerChoice, result, "Player", "Computer");
    }

    private void playComputerVsComputer() {
        System.out.println("\n════════════════════════════════════════════════════════════════");
        System.out.println("                 COMPUTER VS COMPUTER MODE                    ");
        System.out.println("════════════════════════════════════════════════════════════════");

        System.out.println("Simulating computer vs computer game...\n");

        int computer1Choice = random.nextInt(5) + 1;
        int computer2Choice = random.nextInt(5) + 1;

        String result = determineWinner(computer1Choice - 1, computer2Choice - 1);

        displayResults(computer1Choice, computer2Choice, result, "Computer 1", "Computer 2");
    }

    private String determineWinner(int choice1, int choice2) {
        return rules[choice1][choice2];
    }

    private void displayResults(int choice1, int choice2, String result, String player1Name, String player2Name) {
        System.out.println("\n" + "~".repeat(60));
        System.out.println(player1Name + " chose: " + choices[choice1 - 1]);
        System.out.println(player2Name + " chose: " + choices[choice2 - 1]);
        System.out.println("~".repeat(60));

        System.out.println("\nRESULT: " + getResultMessage(result));
        System.out.println();

        // Display detailed explanation
        displayRuleExplanation(choice1, choice2);

        System.out.println("~".repeat(60));
    }

    private String getResultMessage(String result) {
        switch (result) {
            case "Win": return "~~~ " + result + " ~~~";
            case "Lose": return "~~~ " + result + " ~~~";
            case "Draw": return "~~~ " + result + " ~~~";
            default: return "~~~ Unknown Result ~~~";
        }
    }

    private void displayRuleExplanation(int choice1, int choice2) {
        String c1 = choices[choice1 - 1];
        String c2 = choices[choice2 - 1];

        if (choice1 == choice2) {
            System.out.println("Both chose " + c1 + " - It's a draw!");
            return;
        }

        // Display the specific rule
        System.out.print("Explanation: ");
        if ((c1.equals("Scissors") && c2.equals("Paper")) || (c1.equals("Paper") && c2.equals("Scissors"))) {
            System.out.println("Scissors cuts Paper");
        } else if ((c1.equals("Paper") && c2.equals("Rock")) || (c1.equals("Rock") && c2.equals("Paper"))) {
            System.out.println("Paper covers Rock");
        } else if ((c1.equals("Rock") && c2.equals("Lizard")) || (c1.equals("Lizard") && c2.equals("Rock"))) {
            System.out.println("Rock crushes Lizard");
        } else if ((c1.equals("Lizard") && c2.equals("Spock")) || (c1.equals("Spock") && c2.equals("Lizard"))) {
            System.out.println("Lizard poisons Spock");
        } else if ((c1.equals("Spock") && c2.equals("Scissors")) || (c1.equals("Scissors") && c2.equals("Spock"))) {
            System.out.println("Spock smashes Scissors");
        } else if ((c1.equals("Scissors") && c2.equals("Lizard")) || (c1.equals("Lizard") && c2.equals("Scissors"))) {
            System.out.println("Scissors decapitates Lizard");
        } else if ((c1.equals("Lizard") && c2.equals("Paper")) || (c1.equals("Paper") && c2.equals("Lizard"))) {
            System.out.println("Lizard eats Paper");
        } else if ((c1.equals("Paper") && c2.equals("Spock")) || (c1.equals("Spock") && c2.equals("Paper"))) {
            System.out.println("Paper disproves Spock");
        } else if ((c1.equals("Spock") && c2.equals("Rock")) || (c1.equals("Rock") && c2.equals("Spock"))) {
            System.out.println("Spock vaporizes Rock");
        } else if ((c1.equals("Rock") && c2.equals("Scissors")) || (c1.equals("Scissors") && c2.equals("Rock"))) {
            System.out.println("Rock crushes Scissors");
        }
    }

    // Error handling for user input
    private int getValidInput(int min, int max, String prompt) {
        int choice = -1;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print(prompt + " [" + min + "-" + max + "]: ");
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    System.out.println("⚠️  Please enter a value!");
                    continue;
                }

                choice = Integer.parseInt(input);

                if (choice >= min && choice <= max) {
                    valid = true;
                } else {
                    System.out.println("⚠️  Please enter a number between " + min + " and " + max + "!");
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Invalid input! Please enter a valid number.");
            }
        }

        return choice;
    }

    private void displayGoodbye() {
        System.out.println("\n════════════════════════════════════════════════════════════════");
        System.out.println("          THANK YOU FOR PLAYING! COME BACK SOON!              ");
        System.out.println("════════════════════════════════════════════════════════════════");
    }
}

class SearchEngine {
    private String[] languages = {"Python", "C++", "C", "PHP", ".NET", "Java", "Flask", "DJango"};
    private Scanner scanner;

    public SearchEngine(Scanner sc) {
        scanner = sc;
    }

    public void start() {
        displayWelcome();
        displayDatabase();

        boolean continueSearching = true;

        while (continueSearching) {
            String searchTerm = getSearchTerm();
            SearchResult result = searchLanguage(searchTerm);
            displayResult(result);

            continueSearching = askToContinue();
        }

        displayGoodbye();
    }

    private void displayWelcome() {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║            PROGRAMMING LANGUAGE SEARCH              ║");
        System.out.println("║                 SEARCH APPLICATION                  ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println();
    }

    private void displayDatabase() {
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("                AVAILABLE LANGUAGES                    ");
        System.out.println("════════════════════════════════════════════════════════");

        System.out.print("DATABASE: [");
        for (int i = 0; i < languages.length; i++) {
            System.out.print(languages[i]);
            if (i < languages.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        System.out.println("Total entries: " + languages.length);
        System.out.println();
    }

    private String getSearchTerm() {
        System.out.println("════════════════════════════════════════════════════════");
        System.out.print("Enter programming language/framework to search: ");
        return scanner.nextLine().trim();
    }

    private SearchResult searchLanguage(String searchTerm) {
        System.out.println("\nSearching for: \"" + searchTerm + "\"...");
        System.out.println("-".repeat(50));

        for (int i = 0; i < languages.length; i++) {
            if (languages[i].equalsIgnoreCase(searchTerm)) {
                return new SearchResult(true, i, languages[i], searchTerm);
            }
        }

        return new SearchResult(false, -1, null, searchTerm);
    }

    private void displayResult(SearchResult result) {
        if (result.isFound()) {
            System.out.println("✅ SEARCH SUCCESSFUL!");
            System.out.println("┌────────────────────────────────────────────────────┐");
            System.out.printf("│ Language:  %-40s │\n", result.getLanguage());
            System.out.printf("│ Index:     %-40d │\n", result.getIndex());
            System.out.printf("│ Searched:  %-40s │\n", result.getSearchTerm());
            System.out.println("└────────────────────────────────────────────────────┘");
        } else {
            System.out.println("❌ SEARCH NOT FOUND!");
            System.out.println("┌────────────────────────────────────────────────────┐");
            System.out.printf("│ Searched:  %-40s │\n", result.getSearchTerm());
            System.out.println("│ Status:    Not found in database                    │");
            System.out.println("│ Message:   The word does not exist in the database │");
            System.out.println("└────────────────────────────────────────────────────┘");
        }
        System.out.println();
    }

    private boolean askToContinue() {
        System.out.print("Do you want to search again? (yes/no): ");
        String response = scanner.nextLine().trim().toLowerCase();
        System.out.println();
        return response.equals("yes") || response.equals("y");
    }

    private void displayGoodbye() {
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("            THANK YOU FOR USING SEARCH APP!            ");
        System.out.println("════════════════════════════════════════════════════════");
    }
}

class SearchResult {
    private boolean found;
    private int index;
    private String language;
    private String searchTerm;

    public SearchResult(boolean found, int index, String language, String searchTerm) {
        this.found = found;
        this.index = index;
        this.language = language;
        this.searchTerm = searchTerm;
    }

    public boolean isFound() {
        return found;
    }

    public int getIndex() {
        return index;
    }

    public String getLanguage() {
        return language;
    }

    public String getSearchTerm() {
        return searchTerm;
    }
}

class ArrayProcessor {
    private int[] numbers = {5, -5, 15, -15, -20, 6, -2, -3, -10, -100};

    public void processArray() {
        displayHeader();
        displayOriginalArray();

        int[] newArray = replaceNegativesWithZero();
        displayNewArray(newArray);

        calculateAndDisplayTotals(newArray);
        displayFooter();
    }

    private void displayHeader() {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║               NEGATIVE ELEMENT PROCESSOR                      ║");
        System.out.println("║         (Replace negatives with zero & calculate sums)        ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    private void displayOriginalArray() {
        System.out.println("════════════════════════════════════════════════════════════════");
        System.out.println("                      ORIGINAL ARRAY                           ");
        System.out.println("════════════════════════════════════════════════════════════════");

        System.out.print("OLD ARRAY = { ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" }");

        System.out.println("Array Length: " + numbers.length + " elements");
        System.out.println();
    }

    private int[] replaceNegativesWithZero() {
        int[] result = new int[numbers.length];

        System.out.println("Processing: Replacing negative values with 0...");
        System.out.println("-".repeat(60));

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) {
                result[i] = 0;
                System.out.printf("Element [%d]: %d → 0 (Negative replaced)\n", i, numbers[i]);
            } else {
                result[i] = numbers[i];
                System.out.printf("Element [%d]: %d → %d (Positive/Zero kept)\n", i, numbers[i], numbers[i]);
            }
        }

        System.out.println("-".repeat(60));
        return result;
    }

    private void displayNewArray(int[] newArray) {
        System.out.println("\n════════════════════════════════════════════════════════════════");
        System.out.println("                       NEW ARRAY                                ");
        System.out.println("════════════════════════════════════════════════════════════════");

        System.out.print("NEW ARRAY = { ");
        for (int i = 0; i < newArray.length; i++) {
            System.out.print(newArray[i]);
            if (i < newArray.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" }");
        System.out.println();
    }

    private void calculateAndDisplayTotals(int[] newArray) {
        int oldArraySum = 0;
        int newArraySum = 0;
        int negativeCount = 0;

        // Calculate sums
        for (int i = 0; i < numbers.length; i++) {
            oldArraySum += numbers[i];
            newArraySum += newArray[i];

            if (numbers[i] < 0) {
                negativeCount++;
            }
        }

        System.out.println("════════════════════════════════════════════════════════════════");
        System.out.println("                     CALCULATION RESULTS                       ");
        System.out.println("════════════════════════════════════════════════════════════════");

        System.out.println("┌─────────────────────────────────────────────────────────────┐");
        System.out.printf("│ OLD ARRAY TOTAL: %-44d │\n", oldArraySum);
        System.out.printf("│ NEW ARRAY TOTAL: %-44d │\n", newArraySum);
        System.out.println("├─────────────────────────────────────────────────────────────┤");
        System.out.printf("│ Negative elements replaced: %-35d │\n", negativeCount);
        System.out.printf("│ Positive elements kept: %-39d │\n", (numbers.length - negativeCount));
        System.out.println("└─────────────────────────────────────────────────────────────┘");

        // Display summary
        System.out.println("\nSUMMARY:");
        System.out.println("• Original sum: " + oldArraySum);
        System.out.println("• New sum: " + newArraySum);
        System.out.println("• Difference: " + (newArraySum - oldArraySum));
        System.out.println("• Percentage change: " +
                String.format("%.2f", ((double)(newArraySum - oldArraySum)/Math.abs(oldArraySum))*100) + "%");
    }

    // Display footer
    private void displayFooter() {
        System.out.println("\n════════════════════════════════════════════════════════════════");
        System.out.println("                 PROCESS COMPLETED SUCCESSFULLY                 ");
        System.out.println("════════════════════════════════════════════════════════════════");
    }
}

// ==========================================
// SEPARATE CLASS FOR PATTERN PRINTER
// ==========================================
class PatternPrinter {
    public void printDiamondPattern() {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║                ASTERISK PATTERN PRINTER              ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println();

        System.out.println("Pattern to be printed:");
        System.out.println("*");
        System.out.println("**");
        System.out.println("***");
        System.out.println("****");
        System.out.println("*****");
        System.out.println("****");
        System.out.println("***");
        System.out.println("**");
        System.out.println("*");

        System.out.println("\n" + "═".repeat(50));
        System.out.println("Output:");
        System.out.println("═".repeat(50));

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 4; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("═".repeat(50));
    }
}