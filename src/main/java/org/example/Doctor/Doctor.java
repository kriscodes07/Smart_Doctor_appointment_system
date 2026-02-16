package org.example.Doctor;

public class Doctor {


    private  int id;
    private  String doctor_name;
    private  String speacializations;
    private  String hospital_name;
    private String address;
    private  int doctor_piccode;


    public Doctor(int id, String doctor_name, String speacializations, String hospital_name, String address, int doctor_piccode) {
        this.id = id;
        this.doctor_name = doctor_name;
        this.speacializations = speacializations;
        this.hospital_name = hospital_name;
        this.address = address;
        this.doctor_piccode = doctor_piccode;
    }

    public Doctor(String doctor_name, String speacializations, String hospital_name, String address, int doctor_piccode) {
        this.doctor_name = doctor_name;
        this.speacializations = speacializations;
        this.hospital_name = hospital_name;
        this.address = address;
        this.doctor_piccode = doctor_piccode;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDoctor_name() {
        return doctor_name;
    }

    public String getSpeacializations() {
        return speacializations;
    }

    public void setSpeacializations(String speacializations) {
        this.speacializations = speacializations;
    }

    public void setDoctor_name(String doctor_name) {
        this.doctor_name = doctor_name;
    }

    public String getHospital_name() {
        return hospital_name;
    }

    public void setHospital_name(String hospital_name) {
        this.hospital_name = hospital_name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getDoctor_piccode() {
        return doctor_piccode;
    }

    public void setDoctor_piccode(int doctor_piccode) {
        this.doctor_piccode = doctor_piccode;
    }


    @Override
    public String toString() {

        return this.doctor_name+"|"+this.hospital_name+"|"+this.address;
    }


}
