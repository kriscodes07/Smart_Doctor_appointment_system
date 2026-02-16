package org.example.patient;

public class Patient {

    private int pid;
    private  String pname;
    private  int page;
    private  int pincode;
    private  String gender;

    public Patient(int pid, String pname, int page, int pincode, String gender) {
        this.pid = pid;
        this.pname = pname;
        this.page = page;
        this.pincode = pincode;
        this.gender = gender;
    }

    public Patient() {
    }

    public Patient(String pname, int page, int pincode, String gender) {
        this.pname = pname;
        this.page = page;
        this.pincode = pincode;
        this.gender = gender;
    }


    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getPincode() {
        return pincode;
    }

    public void setPincode(int pincode) {
        this.pincode = pincode;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
