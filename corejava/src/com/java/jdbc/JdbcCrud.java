package com.java.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JdbcCrud {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		System.out.println("1.insert the data \n2.update the data \n3.delete the data \n4.retrieve full data");

		int userInput = sc.nextInt();
		switch (userInput) {
		case 1:
			insertQuery();
			break;
		case 2:
			updateQuery();
			break;
			
		case 3:
			deleteQuery();
			break;
		case 4:
			retrieveQuery();
			break;
		default:
			break;
		}
	}

	public static void insertQuery() {
		try {
			// loading the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// creating the connection
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javaJDBC", "root", "khushi123");
//			prepare the query
			PreparedStatement statement = connection
					.prepareStatement("insert into employee (empId,name,age) values (?,?,?)");
			System.out.println("enter the emp id");
			statement.setInt(1, sc.nextInt());
			sc.nextLine();
			System.out.println("enter the emp name");
			statement.setString(2, sc.nextLine());
			System.out.println("enter the emp age");
			statement.setInt(3, sc.nextInt());

			int result = statement.executeUpdate();
			if (result > 0) {
				System.out.println("data inserted successfully");
			} else {
				System.err.println("something went wrong");
			}
//			close the connection
			connection.close();

		} catch (Exception e) {
			System.err.println(e);
		}
	}

	public static void updateQuery() {
		try {
			// loading the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// creating the connection
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javaJDBC", "root", "khushi123");
//			prepare the query
			PreparedStatement statement = connection
					.prepareStatement("update employee set name = ?,age =? where empId = ?");
			System.out.println("enter the emp id you want to update");
			statement.setInt(3, sc.nextInt());
			sc.nextLine();
			System.out.println("enter the emp name");
			statement.setString(1, sc.nextLine());
			System.out.println("enter the emp age");
			statement.setInt(2, sc.nextInt());

			int result = statement.executeUpdate();
			if (result > 0) {
				System.out.println("data updated successfully");
			} else {
				System.err.println("something went wrong");
			}
//			close the connection
			connection.close();

		} catch (Exception e) {
			System.err.println(e);
		}
	}

	public static void deleteQuery() {
		try {
			// loading the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// creating the connection
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javaJDBC", "root", "khushi123");
//			prepare the query
			PreparedStatement statement = connection.prepareStatement("delete from employee where empId=?");
			System.out.println("enter the emp id you want to delete");
			statement.setInt(1, sc.nextInt());

			int result = statement.executeUpdate();
			if (result > 0) {
				System.out.println("data deleted successfully");
			} else {
				System.err.println("something went wrong");
			}
//			close the connection
			connection.close();

		} catch (Exception e) {
			System.err.println(e);
		}
	}
	
	
	public static void retrieveQuery() {
		try {
			// loading the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// creating the connection
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javaJDBC", "root", "khushi123");
//			prepare the query
			PreparedStatement statement = connection.prepareStatement("select * from employee");
			
			ResultSet result = statement.executeQuery();
			System.out.println("emp id    name    employee age");
			while(result.next()) {
				
				System.out.println(result.getString("name")+"      "+ result.getInt("empId") + "         "+result.getInt("age"));
			
			}
			
//			close the connection
			connection.close();

		} catch (Exception e) {
			System.err.println(e);
		}
	}
}
