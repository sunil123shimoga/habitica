package com.HABIT.crm.generic.Database_utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class DataBaseutility {

	// connection
	Connection con;
	Statement stat;

	public void getConnection(String url, String username, String password) throws Throwable {
		try {
			Driver driverref = new Driver();
			DriverManager.registerDriver(driverref);
			con = DriverManager.getConnection(url, username, password);
		} catch (Exception e) {
		}

	}

	// close the connection method
	public void closeDbconnection() throws Throwable {
		con.close();
	}

	// method for executeQuery and the return type is resultset
	public ResultSet executeNonselectQuery(String query) throws Throwable {
		Statement stat = con.createStatement();
		ResultSet result = stat.executeQuery(query);
		return result;

	}

	// method fo the executeUpdate and the return type is int
	public int executeSelectQuery(String query) {
		int result = 0;
		try {
			Statement stat = con.createStatement();
			result = stat.executeUpdate(query);

		} catch (Exception e) {
		}
		return result;
	}

	public int executeUpdate(String query) {
		try {
			stat.execute(query);
			System.out.println(query + "updated successfully");

		} catch (Exception e) {
			// TODO: handle exception
		}
		return 1;

	}

}
