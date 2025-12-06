//$Id$
package com.example.grpc;

import java.sql.Connection;
import java.sql.DriverManager;


public class GetConnection {
    public static Connection getConnection() {
    	String URL="jdbc:mysql://localhost:3306/grpc";
    	Connection con=null;
    	try {
           con=DriverManager.getConnection(URL,"root","");
    	}
    	catch(Exception e) {
    		System.out.println("Exception during JDBC Connection"+e);
    	}
    	return con;
    }
}
