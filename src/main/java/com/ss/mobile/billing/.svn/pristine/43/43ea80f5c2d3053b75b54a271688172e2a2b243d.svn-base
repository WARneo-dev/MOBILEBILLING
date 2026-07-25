package com.ss.mobile.billing.service;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.stereotype.Component;

@Component
public class ConnectionDB {

	public  Connection connection=null;
	
	
	
	public Connection getConnectionPCRMDB() 
	{
		if(connection!=null)
			connection=null;
		createConnectionPCRMDB();
		return connection;

	}

	public Connection getConnectionPMBDB() 
	{
		if(connection!=null)
			connection=null;
		createConnectionPMBDB();
		return connection;

	}
	//Connection Details for PMBDB Start
	public void createConnectionPMBDB() {
		
		try {
			Class.forName("com.ibm.db2.jcc.DB2Driver");
		} catch (ClassNotFoundException e) {
			System.out.println("Please include Classpath Where your DB2 Driver is located");
			e.printStackTrace();
			return ;
		}
		System.out.println("DB2 driver is loaded successfully");
		try {

			String username = "app_user"; 
			String password = "App!nprod001";
			String url="jdbc:db2://10.1.8.71:50000/PMBDB:currentSchema=MBC_USER;";
			connection = DriverManager.getConnection(url,username,password);
			if (connection != null)
				{
				System.out.println("DB2 Database Connected");
				}
			else
				{
				System.out.println("Db2 connection Failed ");
				}

		} catch (SQLException e) {
			System.out.println("DB2 Database connection Failed");
			e.printStackTrace();
			return;
		}

	}
	//Connection Details for PMBDB End
	
	//Connection Details for PCRMDB Start
	public void createConnectionPCRMDB() {
		try {
			Class.forName("com.ibm.db2.jcc.DB2Driver");
		} catch (ClassNotFoundException e) {
			System.out.println("Please include Classpath Where your DB2 Driver is located");
			e.printStackTrace();
			return ;
		}
		System.out.println("DB2 driver is loaded successfully");
		try {

			String username = "app_user"; 
			String password = "App!nprod001";
			String url="jdbc:db2://10.1.8.71:50000/PCRMDB:currentSchema=NSC_USER;";
			connection = DriverManager.getConnection(url,username,password);
			if (connection != null)
				{
				System.out.println("DB2 Database Connected");
				}
			else
				{
				System.out.println("Db2 connection Failed ");
				}

		} catch (SQLException e) {
			System.out.println("DB2 Database connection Failed");
			e.printStackTrace();
			return;
		}

	}
	//Connection Details for PCRMDB End
	
	public void close() {
		if(connection!=null)
			try {
				connection.close();
				connection=null;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
	



}