package DAO_Pattern;

import java.sql.*;
import java.util.*;
public class StudentDAOimpl implements StudentDAO{
    private final String URL="jdbc:postgresql://localhost:5432/student_db";
    private final String USER="postgres";
    private final String PASSWORD="Pass@word";

    private Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }

    // insert method 
    @Override
    public boolean insertStudent(Student student){
        String query="insert into students(id,name,email) values(?,?,?)";

        try(Connection con=getConnection();
        PreparedStatement pstmt=con.prepareStatement(query)){
            pstmt.setInt(1,student.getId());
            pstmt.setString(2, student.getName());
            pstmt.setString(3,student.getEmail());

            int rowsInserted=pstmt.executeUpdate();
            return rowsInserted>0;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    // Student getStudentByid()
    @Override
    public Student getStudentById(int id){
        String query="select * from students where id=?";

        try(Connection con=getConnection();
        PreparedStatement pstmt= con.prepareStatement(query)){
            pstmt.setInt(1, id);

            ResultSet rs=pstmt.executeQuery();

            if(rs.next()){
                int studentId=rs.getInt("id");
                String studentName=rs.getString("name");
                String email=rs.getString("email");
                return new Student(studentId,studentName,email);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Student> getAllStudents(){
        List<Student> students=new ArrayList<>();
        String query="select * from students";

        try(Connection con=getConnection();
        Statement stmt=con.createStatement();
        ResultSet rs=stmt.executeQuery(query)){
            while (rs.next()) {
                int id=rs.getInt("id");
                String name=rs.getString("name");
                String email=rs.getString("email");

                students.add(new Student(id,name,email));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return students;
    }

    @Override
    public boolean updateStudent(Student student){
        String query="update students set name=? , email=? where id=?";

        try(Connection con= getConnection();
        PreparedStatement pstmt=con.prepareStatement(query)){
             pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setInt(3, student.getId());  // ✅ must match DB column type (int)

            int rowsUpdated=pstmt.executeUpdate();
            return rowsUpdated>0;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteStudent(int id){
        String query="delete from students where id=?";

        try(Connection con= getConnection();
        PreparedStatement pstmt= con.prepareStatement(query)){
            pstmt.setInt(1, id);

            int rowsDeleted= pstmt.executeUpdate();
            return rowsDeleted>0;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
