
package com.project;

public class MainApp {

	public static void main(String[] args) 
	{
		
		Student student = new Student(1, "mohamed",25);
        StudentDao dao = new StudentDAOImplementation();
        dao.addStudent(student);
	}

}
