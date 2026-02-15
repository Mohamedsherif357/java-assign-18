package com.project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;



public class StudentDAOImplementation implements StudentDao
{

	    private final String URL = "jdbc:mysql://localhost:3306/jdbc";
	    private final String USER = "root";
	    private final String PASSWORD = "sherif@786";

	    // SQL query for inserting student
	    private final String INSERT_SQL = "INSERT INTO students (id, name, mark) VALUES (?, ?, ?)";

	    @Override
	    public void addStudent(Student s) 
	    {
	        try (Connection conn = DriverManager.getConnection(URL,USER,PASSWORD);
	             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) 
	        {

	            ps.setInt(1, s.getStudentId());
	            ps.setString(2, s.getStudentName());
	            ps.setInt(3, s.getStudentMark());

	            int rowsInserted = ps.executeUpdate();
	            
	            if (rowsInserted > 0) 
	            {
	                System.out.println("Student inserted successfully!");
	            }

	        } 
	        
	        catch(SQLException e)
			{
				 e.printStackTrace();
			}
	    }
}