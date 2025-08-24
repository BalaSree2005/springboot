package com.example.counseling.controller;

import com.example.counseling.model.*;
import com.example.counseling.repository.*;
import com.example.counseling.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

@Component
public class MainController implements CommandLineRunner {

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private CounselorRepository counselorRepo;

    @Autowired
    private AppointmentService appointmentService;

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void run(String... args) {
        System.out.println("==== Student Counseling Appointment System ====");
        while (true) {
            try {
                System.out.println("\n1. Student Login\n2. Counselor Login\n3. Exit");
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> studentMenu();
                    case 2 -> counselorMenu();
                    case 3 -> System.exit(0);
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private void studentMenu() {
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        Student student = studentRepo.save(new Student(null, name));

        while (true) {
            try {
                System.out.println("\nStudent Menu:");
                System.out.println("1. View Counselors\n2. Book Appointment\n3. View My Appointments\n4. Cancel Appointment\n5. Back");
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> {
                        List<Counselor> counselors = counselorRepo.findAll();
                        counselors.forEach(c ->
                            System.out.println(c.getId() + " - " + c.getName() + " (" + c.getSpecialization() + ")")
                        );
                    }
                    case 2 -> {
                        try {
                            System.out.print("Enter Counselor ID: ");
                            Long cid = Long.parseLong(scanner.nextLine());
                            System.out.print("Enter appointment date-time (YYYY-MM-DDTHH:MM): ");
                            String dateInput = scanner.nextLine();
                            LocalDateTime time = LocalDateTime.parse(dateInput);
                            Counselor counselor = counselorRepo.findById(cid).orElseThrow(() ->
                                    new RuntimeException("Counselor not found."));
                            appointmentService.bookAppointment(student, counselor, time);
                            System.out.println("Appointment booked.");
                        } catch (Exception e) {
                            System.out.println("Error booking appointment: " + e.getMessage());
                        }
                    }
                    case 3 -> {
                        List<Appointment> apps = appointmentService.getAppointmentsForStudent(student.getId());
                        if (apps.isEmpty()) {
                            System.out.println("No appointments found.");
                        } else {
                            apps.forEach(a ->
                                System.out.println(a.getId() + ": " + a.getTime() + " with " +
                                        a.getCounselor().getName() + " [Confirmed: " + a.isConfirmed() + "]")
                            );
                        }
                    }
                    case 4 -> {
                        try {
                            System.out.print("Enter Appointment ID to cancel: ");
                            Long aid = Long.parseLong(scanner.nextLine());
                            appointmentService.cancelAppointment(aid);
                            System.out.println("Cancelled.");
                        } catch (Exception e) {
                            System.out.println("Error cancelling appointment: " + e.getMessage());
                        }
                    }
                    case 5 -> {
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private void counselorMenu() {
        try {
            System.out.print("Enter Counselor ID: ");
            Long cid = Long.parseLong(scanner.nextLine());
            Counselor counselor = counselorRepo.findById(cid).orElseThrow(() ->
                    new RuntimeException("Counselor not found."));

            while (true) {
                try {
                    System.out.println("\nCounselor Menu for " + counselor.getName());
                    System.out.println("1. View Today’s Appointments");
                    System.out.println("2. Confirm Appointment");
                    System.out.println("3. Add/View Student Notes");
                    System.out.println("4. Back");
                    System.out.print("Enter your choice: ");
                    int choice = Integer.parseInt(scanner.nextLine());
                    switch (choice) {
                        case 1 -> {
                            List<Appointment> apps = appointmentService.getAppointmentsForCounselor(counselor.getId());
                            if (apps.isEmpty()) {
                                System.out.println("No appointments for today.");
                            } else {
                                apps.forEach(a ->
                                    System.out.println("ID: " + a.getId() + ", Time: " + a.getTime() +
                                            ", Student: " + a.getStudent().getName() +
                                            ", Confirmed: " + a.isConfirmed() +
                                            ", Notes: " + (a.getNotes() != null ? a.getNotes() : "None"))
                                );
                            }
                        }
                        case 2 -> {
                            System.out.print("Enter Appointment ID to confirm: ");
                            Long aid = Long.parseLong(scanner.nextLine());
                            appointmentService.confirmAppointment(aid);
                            System.out.println("Appointment confirmed.");
                        }
                        case 3 -> {
                            System.out.print("Enter Appointment ID: ");
                            Long aid = Long.parseLong(scanner.nextLine());
                            System.out.print("Enter notes: ");
                            String notes = scanner.nextLine();
                            appointmentService.updateNotes(aid, notes);
                            System.out.println("Notes updated.");
                        }
                        case 4 -> {
                            return;
                        }
                        default -> System.out.println("Invalid option.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
