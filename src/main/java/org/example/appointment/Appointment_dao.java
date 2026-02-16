package org.example.appointment;

import org.example.Database_Connection.Dbconnect;

import java.sql.*;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class Appointment_dao {

    public static  boolean bookAppointment(Appointment_class appointment) throws SQLException {

       // String checkSql = "SELECT * FROM appointments WHERE doctor_id=? AND appointment_date=? AND appointment_time=?";
        String checkSql = "SELECT * FROM appointments WHERE doctor_id=? AND appointment_date=?";

        try (Connection con = Dbconnect.getConnection();
             PreparedStatement checkPs = con.prepareStatement(checkSql)) {

            checkPs.setInt(1, appointment.getDoctor_id());
            checkPs.setDate(2, appointment.getDate());
         //   checkPs.setTime(3, appointment.getTime());

            ResultSet rs = checkPs.executeQuery();

            LocalTime requestedtime=appointment.getTime().toLocalTime();


//            if (rs.next()) {
//                System.out.println("Doctor already booked at this time!");
//                return false;
//            }

            while (rs.next()){
                Time exixtingtime=rs.getTime("appointment_time");
                LocalTime existilocaltime=exixtingtime.toLocalTime();

                long minutedifferes=Math.abs(ChronoUnit.MINUTES.between(requestedtime,existilocaltime));

                if(minutedifferes<60){
                    System.out.println("Doctor already has an appointment within 1 hour of this time!");
                    System.out.println("Existing appointment at: " + existilocaltime);
                    System.out.println("Please choose a time at least 1 hour away.");
                    return false;
                }
            }

            String insertSql = "INSERT INTO appointments (doctor_id, patient_name, patient_age, patient_gender, patient_pincode, appointment_date, appointment_time) VALUES (?,?,?,?,?,?,?)";

            PreparedStatement insertPs = con.prepareStatement(insertSql);

            insertPs.setInt(1, appointment.getDoctor_id());
            insertPs.setString(2, appointment.getPatient().getPname());
            insertPs.setInt(3, appointment.getPatient().getPage());
            insertPs.setString(4, appointment.getPatient().getGender());
            insertPs.setInt(5, appointment.getPatient().getPincode());
            insertPs.setDate(6, appointment.getDate());
            insertPs.setTime(7, appointment.getTime());

            return insertPs.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }



}
