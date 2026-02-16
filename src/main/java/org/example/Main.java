package org.example;

import org.example.Doctor.Doctor;
import org.example.Doctor.Doctor_DAO;
import org.example.Doctor.Doctor_operation;
import org.example.appointment.Appointment_class;
import org.example.appointment.Appointment_dao;
import org.example.patient.Patient;

import java.sql.*;
import java.util.List;
import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) throws SQLException {
        Scanner sc=new Scanner(System.in);

while (true) {
    System.out.println("***welcome to doctor appoinmtent booking system");

    System.out.println("1.Book and Appointment          2.Exit");
    System.out.println();
    System.out.println("Enter your choice");
    int ch = sc.nextInt();
    sc.nextLine();

    if (ch == 1) {


        // Doctor_operation.Doctormenu();
        System.out.println("Enter patient name:");
        String pname = sc.nextLine();

        System.out.println("Enter age:");
        int page = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter gender:");
        String gender = sc.nextLine();

        System.out.println("Enter pincode:");
        int pincode = sc.nextInt();
        sc.nextLine();

        Patient patient = new Patient(pname, page, pincode, gender);

        System.out.println("Getting Docotors to your location");
        doctorpincode(pincode);

        System.out.println("Select a docotr by id");
        int did = sc.nextInt();
        sc.nextLine();


        System.out.println("Enter appointment date (YYYY-MM-DD):");
        Date date = Date.valueOf(sc.nextLine());

        System.out.println("Enter appointment time (HH:MM:SS):");
        Time time = Time.valueOf(sc.nextLine());



        Appointment_class appointment =
                new Appointment_class(patient, did, date, time);


        System.out.println("Confirm booking y/n");
        String v = sc.nextLine();
        if (v.equalsIgnoreCase("y")) {
            if (Appointment_dao.bookAppointment(appointment)){
                System.out.println("Booking successfull");
            }else{
                System.out.println("Plese check another time");
            }

        } else {
            System.out.println("Cancelled booking");
            return;

        }
    } else {

        System.exit(0);

    }
}







    }



    public static void doctorpincode(int pin) throws SQLException{

        Scanner sc=new Scanner(System.in);
        Doctor_DAO doctorDao=new Doctor_DAO();


        List<Doctor> doctors_pincode=doctorDao.getdoctorbypincode(pin);

        if ((doctors_pincode.isEmpty())){
            System.out.println("No doctors availbale with this pincode");
        }else{
            for (Doctor d:doctors_pincode){
                System.out.println("----------------");
                System.out.println("ID: " + d.getId());
                System.out.println("Name: " + d.getDoctor_name());
                System.out.println("Field: " + d.getSpeacializations());
                System.out.println("Hospital: " + d.getHospital_name());
                System.out.println("Address: " + d.getAddress());
                System.out.println("Pincode: " + d.getDoctor_piccode());
                System.out.println("----------------");
            }
        }

    }
}
