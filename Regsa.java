package Regs;
import java.util.ArrayList;
import java.util.Scanner;

class User {
    int id;
    String name;
    int age;
    String email;
    int marks1, marks2, marks3;
    double percentage;
    char grade;

    // Constructor
    public User(int id, String name, int age, String email, int marks1, int marks2, int marks3) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
        calculateGrade();
    }

    // Method to calculate percentage and grade
    public void calculateGrade() {
        int totalMarks = marks1 + marks2 + marks3;
        this.percentage = totalMarks / 3.0;

        if (percentage >= 90) {
            this.grade = 'A';
        } else if (percentage >= 80) {
            this.grade = 'B';
        } else if (percentage >= 70) {
            this.grade = 'C';
        } else if (percentage >= 60) {
            this.grade = 'D';
        } else {
            this.grade = 'F';
        }
    }

    // Update user details and recalculate grade
    public void updateUser(String name, int age, String email, int marks1, int marks2, int marks3) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
        calculateGrade();
    }

    // Display user info with grade
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age + ", Email: " + email +
               ", Marks: [" + marks1 + ", " + marks2 + ", " + marks3 + "], " +
               "Percentage: " + percentage + "%, Grade: " + grade;
    }
}

public class Regsa {
    static ArrayList<User> userList = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static int userIdCounter = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Registration System ---");
            System.out.println("1. Register a User");
            System.out.println("2. Show All Users");
            System.out.println("3. Search User by Name");
            System.out.println("4. Search User by ID");
            System.out.println("5. Update User Information");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 :
                registerUser();
                case 2 : 
                showAllUsers();
                case 3 :
                searchUserByName();
                case 4 :
                searchUserById();
                case 5 :
                updateUser();
                case 6 :
                exitSystem();
                default: 
                System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Method to register a new user
    public static void registerUser() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter marks for Subject 1: ");
        int marks1 = scanner.nextInt();
        System.out.print("Enter marks for Subject 2: ");
        int marks2 = scanner.nextInt();
        System.out.print("Enter marks for Subject 3: ");
        int marks3 = scanner.nextInt();

        userList.add(new User(userIdCounter++, name, age, email, marks1, marks2, marks3));
        System.out.println("User registered successfully!");
    }

    // Method to show all registered users
    public static void showAllUsers() {
        if (userList.isEmpty()) {
            System.out.println("No users registered yet.");
        } else {
            System.out.println("\n--- Registered Users ---");
            for (User user : userList) {
                System.out.println(user);
            }
        }
    }

    // Method to search for a user by name
    public static void searchUserByName() {
        System.out.print("Enter the name to search: ");
        String searchName = scanner.nextLine();
        boolean found = false;

        for (User user : userList) {
            if (user.name.equalsIgnoreCase(searchName)) {
                System.out.println("User found: " + user);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("User not found.");
        }
    }

    // Method to search for a user by ID
    public static void searchUserById() {
        System.out.print("Enter the ID to search: ");
        int searchId = scanner.nextInt();
        boolean found = false;

        for (User user : userList) {
            if (user.id == searchId) {
                System.out.println("User found: " + user);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("User not found.");
        }
    }

    // Method to update user details
    public static void updateUser() {
        System.out.print("Enter the ID of the user to update: ");
        int searchId = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        boolean found = false;

        for (User user : userList) {
            if (user.id == searchId) {
                System.out.print("Enter new name: ");
                String newName = scanner.nextLine();
                System.out.print("Enter new age: ");
                int newAge = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                System.out.print("Enter new email: ");
                String newEmail = scanner.nextLine();

                System.out.print("Enter new marks for Subject 1: ");
                int newMarks1 = scanner.nextInt();
                System.out.print("Enter new marks for Subject 2: ");
                int newMarks2 = scanner.nextInt();
                System.out.print("Enter new marks for Subject 3: ");
                int newMarks3 = scanner.nextInt();

                user.updateUser(newName, newAge, newEmail, newMarks1, newMarks2, newMarks3);
                System.out.println("User details updated successfully! New Grade: " + user.grade);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("User not found.");
        }
    }

    // Method to exit system
    public static void exitSystem() {
        System.out.println("Exiting the system. Goodbye!");
        scanner.close();
        System.exit(0);
    }
}



