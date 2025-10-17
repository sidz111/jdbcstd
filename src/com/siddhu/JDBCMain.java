package com.siddhu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCMain {
	
	public static void main(String[] args) throws SQLException {
		
		String username = "root";
		String password = "root";
		String url = "jdbc:mysql://localhost:3303/jdbc";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection(url, username, password);
			PreparedStatement pt;
//			CRUD
			String add = "insert into Student values(?,?)";
			String getOne = "Select * from student where roll = ?";
			String getAll = "select * from student";
			String updateStudent = "update student where roll=? set name=?";
			String removeStudent = "delete from student where roll = ?";
			
			Scanner sc = new Scanner(System.in);
			
			while(true) {
				System.out.println("1. Add Student");
				System.out.println("2. get one");
				System.out.println("3. Get All");
				System.out.println("4. Update Student");
				System.out.println("5. Remove Student");
				System.out.println("6. exit");
				
				int choice = sc.nextInt();
				
				switch(choice) {
				case 1:
					System.out.println("Enter Roll no: ");
					int roll1 = sc.nextInt();
					
					System.out.println("Enter Name: ");
					String name1 = sc.next();
					
					pt=con.prepareStatement(add);
					pt.setInt(1, roll1);
					pt.setString(2, name1);
					pt.executeUpdate();
					System.out.println("Student "+name1+" is Added");
					break;
					
				case 2:
					System.out.println("Enter roll no: ");
					int roll2 = sc.nextInt();
					
					pt=con.prepareStatement(getOne);
					pt.setInt(1, roll2);
					ResultSet rs = pt.executeQuery();
					
					while(rs.next()) {
						System.out.println(rs.getInt(1));
						System.out.println(rs.getString(2));
					}
					break;
					
					
				case 6:
					System.out.println("Thank you!!!");
					System.exit(0);
				default:
					System.out.println("Please enter correct option!!!");
				}
	
			}
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		 catch(ClassNotFoundException e) {
			 e.printStackTrace();
		 }
	}
}
