package org.DBConfig;

import java.sql.*;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class dbconnection {
	
  protected static Connection conn;
  protected PreparedStatement stmt;
  protected ResultSet rs;
  
  
	public  static  Connection getConnection() {
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
		    conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital","root","system");
			
		}
		catch(Exception ex)
		{
			System.out.println("Error"+ex);
		}
		return conn;

	}

}
