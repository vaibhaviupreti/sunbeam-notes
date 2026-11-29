package com.sunbeam;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Program {
	public static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
	public static final String DB_URl = "jdbc:mysql://localhost:3306/student_info";
	public static final String DB_USER = "root";
	public static final String DB_PASSWORD = "1234";
	
	static {
		try {
			Class.forName(DB_DRIVER); //remark
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
//		connection establishment
		try(Connection con = DriverManager.getConnection(DB_URl, DB_USER, DB_PASSWORD)){
//		sending sql stmt to db
		try(Statement stmt = con.createStatement()){
			String sql = "Select * from students";
			try(ResultSet rs = stmt.executeQuery(sql)){
				//todo
				while(rs.next()) {
					int roll = rs.getInt("roll");
					String name = rs.getString("name");
					double marks = rs.getDouble("marks");
					System.out.println("roll: "+roll +", name: "+name+", marks: "+marks);
				}
			}
		}
		}catch(Exception e) {
			//handled
			e.printStackTrace();
		}
	}
}
