package org.example.appointment;

import org.example.patient.Patient;

import java.sql.Time;
import java.util.Date;

public class Appointment_class {

    private  int appouintment_id;

    private Patient patient;
    private int  doctor_id;
    private Date date;
    private Time time;


    public Appointment_class(Patient patient, int doctor_id, Date date, Time time) {
        this.patient = patient;
        this.doctor_id = doctor_id;
        this.date = date;
        this.time = time;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public int getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(int doctor_id) {
        this.doctor_id = doctor_id;
    }

    public java.sql.Date getDate() {
        return (java.sql.Date) date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Time getTime() {
        return time;
    }

    public void setTime(Time time) {
        this.time = time;
    }
}
