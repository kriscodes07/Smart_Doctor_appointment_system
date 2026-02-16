package org.example.Doctor;

import javax.print.Doc;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Doctor_operation {
   static Scanner sc=new Scanner(System.in);
   static Doctor_DAO dao=new Doctor_DAO();
    public  static  void  Doctormenu() throws SQLException {
        System.out.println("Welcome to doctor pannel");
        while (true){
        System.out.println("Enter the operation to be performed");
        System.out.println("1.Add A doctor      2.View all doctor   3.Delete  doctor    4.View by pincode   5.Exit");
        System.out.println("*********************************************");
        System.out.println("Enter your choice");
        int option=sc.nextInt();
        sc.nextLine();


            switch (option){
                case 1->{add();}
                case 2->{

                    List<Doctor> doctors=dao.getalldoctors();

                if (doctors.isEmpty()){
                    System.out.println("No data avialbale");
                }else{
                    for (Doctor d:doctors){

                        System.out.println("--------------------------------");
                        System.out.println("ID: " + d.getId());
                        System.out.println("Name: " + d.getDoctor_name());
                        System.out.println("Field: " + d.getSpeacializations());
                        System.out.println("Hospital: " + d.getHospital_name());
                        System.out.println("Address: " + d.getAddress());
                        System.out.println("Pincode: " + d.getDoctor_piccode());

                        System.out.println("----------------------------");
                    }
                }

                }
                case 3->{      System.out.println("  id for doctor integer only");
       int dictorid= sc.nextInt();
      sc.nextLine();
                if (dao.deletedoctor(dictorid)){
                    System.out.println("Doctor with id "+dictorid+"  removed  successfully");
                }else{
                    System.out.println("error ");
                }

                }
                case 4->{
                    System.out.println("Enter the pincode");
                    int pin= sc.nextInt();
                    sc.nextLine();

                    List<Doctor> doctors_pincode=dao.getdoctorbypincode(pin);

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
                case 5->{

                    return;

                }
                default -> {

                }

            }
        }

    }

    public static void add(){
        System.out.println("Enter the doctor name");
        String name= sc.nextLine();
        System.out.println("Enter the doctor Field");
        String field= sc.nextLine();
        System.out.println("Enter the doctor Hospital name");
        String hname= sc.nextLine();
        System.out.println("Enter the doctor Address");
        String address= sc.nextLine();
        System.out.println("Enter the doctor pincode");
        int pincode= sc.nextInt();
        sc.nextLine();
//        System.out.println("provode and id for doctor integer only");
//        int dictorid= sc.nextInt();
//        sc.nextLine();

        Doctor doctor=new Doctor(name,field,hname,address,pincode);
        if (dao.adddoctor(doctor)){
            System.out.println("Doctor data added successfylly");

        }else{
            System.out.println("uanble to add data");
        }


    }



}
