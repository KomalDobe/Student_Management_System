package com.stud;

import java.io.*;
import java.util.*;

public class StudentManager {

    private final String FILE_NAME = "students.txt";

    // Add Student
    public void addStudent(Student student) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            bw.write(student.toString());
            bw.newLine();

            System.out.println("Student Added Successfully!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // View Students
    public void viewStudents() {

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            System.out.println("\n--- Student Records ---");

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                System.out.println(
                        "ID: " + data[0] +
                        " | Name: " + data[1] +
                        " | Marks: " + data[2]);
            }

        } catch (FileNotFoundException e) {
            System.out.println("No records found!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Search Student
    public void searchStudent(int searchId) {

        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);

                if (id == searchId) {

                    System.out.println("\nStudent Found:");
                    System.out.println(
                            "ID: " + data[0] +
                            " | Name: " + data[1] +
                            " | Marks: " + data[2]);

                    found = true;
                }
            }

            if (!found) {
                System.out.println("Student Not Found!");
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
