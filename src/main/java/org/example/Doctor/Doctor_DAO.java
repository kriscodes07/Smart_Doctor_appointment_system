package org.example.Doctor;

import org.example.Database_Connection.Dbconnect;

import javax.print.Doc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Doctor_DAO {

    public  boolean adddoctor(Doctor doctor){
        String sql="insert into doctors(name,field,hospital_name,address,pincode) values(?,?,?,?,?)";

        try(Connection connection= Dbconnect.getConnection();
            PreparedStatement ps= connection.prepareStatement(sql)){

            ps.setString(1, doctor.getDoctor_name());
            ps.setString(2, doctor.getSpeacializations());
            ps.setString(3, doctor.getHospital_name());
            ps.setString(4, doctor.getAddress());
            ps.setInt(5, doctor.getDoctor_piccode());

            return ps.executeUpdate()>0;

        }catch (SQLException e){
            e.printStackTrace();

        }
        return false;

    }

    public  boolean adddoctor2(Doctor doctor) throws SQLException {
        String sql="insert into doctors(name,field,hospital_name,address,pincode) values(?,?,?,?,?)";


        Connection connection=Dbconnect.getConnection();
        PreparedStatement pst=connection.prepareStatement(sql);

        pst.setString(1, doctor.getDoctor_name());
        pst.setString(2, doctor.getSpeacializations());
        pst.setString(3, doctor.getHospital_name());
        pst.setString(4, doctor.getAddress());
        pst.setInt(5, doctor.getDoctor_piccode());
        int row= pst.executeUpdate();
        if (row>0){
            return true;

        }else {
            return false;
        }


    }

    public List<Doctor> getalldoctors() throws  SQLException{



        List<Doctor>doctors=new ArrayList<>();
        String query="select *from doctors";

        Connection con=Dbconnect.getConnection();
        PreparedStatement pst= con.prepareStatement(query);
        ResultSet rs= pst.executeQuery();

        while ( rs.next()){
            Doctor doctor=new Doctor(
                    rs.getInt("id"),
              rs.getString("name"),
              rs.getString("field") ,
              rs.getString("hospital_name") ,
              rs.getString("address") ,
              rs.getInt("pincode")
            );

            doctors.add(doctor);
        }

        return doctors;




    }


    public  List<Doctor> getdoctorbypincode(int pincode) throws SQLException{
        List<Doctor>doctors=new ArrayList<>();
        String query="select *from doctors where pincode=? ";

        Connection con=Dbconnect.getConnection();
        PreparedStatement pst= con.prepareStatement(query);


        pst.setInt(1,pincode);
        ResultSet rs= pst.executeQuery();

        while ( rs.next()){
            Doctor doctor=new Doctor(
                    rs.getString("name"),
                    rs.getString("field") ,
                    rs.getString("hospital_name") ,
                    rs.getString("address") ,
                    rs.getInt("pincode")
            );

            doctors.add(doctor);
        }

        return doctors;

    }

    public  boolean deletedoctor(int id) throws  SQLException{

        String query="delete from doctors where id=?";

        Connection con=Dbconnect.getConnection();
        PreparedStatement pst= con.prepareStatement(query);
        pst.setInt(1,id);
        int rows=pst.executeUpdate();
        if (rows>0){
            return  true;
        }else {
            return false;
        }
    }




}
