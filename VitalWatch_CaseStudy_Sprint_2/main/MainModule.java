package VitalWatch_CaseStudy_Sprint_2.main;


import java.util.ArrayList;
import java.util.List;

import VitalWatch_CaseStudy_Sprint_2.entity.Patient;
import VitalWatch_CaseStudy_Sprint_2.entity.Ward;
import VitalWatch_CaseStudy_Sprint_2.entity.Device;
import VitalWatch_CaseStudy_Sprint_2.entity.HeartRateMonitor;
import VitalWatch_CaseStudy_Sprint_2.entity.PulseOximeter;
import VitalWatch_CaseStudy_Sprint_2.entity.VitalReading;
import VitalWatch_CaseStudy_Sprint_2.entity.Alert;
import VitalWatch_CaseStudy_Sprint_2.entity.CareTeamAssignment;


public class MainModule {

    public static void main(String[] args) {

        System.out.println("===== VITALWATCH SYSTEM =====");

        // Creating Patient object
        Patient patient = new Patient(101, "Arun", "Kumar", 1, "Monitored");
        System.out.println("\nPatient Details:");
        System.out.println(patient);

        // Creating Ward object
        Ward ward = new Ward(1, "General Ward");
        System.out.println("\nWard Details:");
        System.out.println(ward);

        // Creating Device objects
        HeartRateMonitor heartMonitor =
                new HeartRateMonitor(201, 101, "Active");

        PulseOximeter pulseOximeter =
                new PulseOximeter(202, 101, "Active");

        System.out.println("\nDevice Details:");
        System.out.println(heartMonitor);
        System.out.println(pulseOximeter);

        // Demonstrating Polymorphism
        List<Device> devices = new ArrayList<>();

        devices.add(heartMonitor);
        devices.add(pulseOximeter);

        System.out.println("\nWeighted Scores:");

        for (Device device : devices) {

            double reading;

            if (device instanceof HeartRateMonitor) {
                reading = 100;
            } else {
                reading = 90;
            }

            System.out.println(
                device.getDeviceType() + " Score: " +
                device.calculateWeightedScore(reading)
            );
        }

        // Creating VitalReading object
        VitalReading vitalReading =
                new VitalReading(
                    301, 201, "HeartRate", 100,
                    java.time.LocalDateTime.now()
                );

        System.out.println("\nVital Reading Details:");
        System.out.println(vitalReading);

        // Creating Alert object
        Alert alert =
                new Alert(
                    401, 101, "High",
                    java.time.LocalDateTime.now(),
                    "Open", null
                );

        System.out.println("\nAlert Details:");
        System.out.println(alert);

        // Creating CareTeamAssignment object
        CareTeamAssignment assignment =
                new CareTeamAssignment(
                    501, 101, 601,
                    java.time.LocalDateTime.now()
                );

        System.out.println("\nCare Team Assignment:");
        System.out.println(assignment);

        // Demonstrating Validation
        System.out.println("\n===== VALIDATION TEST =====");

        try {
            patient.setPatientId(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }

        try {
            heartMonitor.calculateWeightedScore(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }

        
    }
}
