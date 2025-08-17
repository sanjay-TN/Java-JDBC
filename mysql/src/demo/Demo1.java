package demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;



/*
 * 1)create a connection
 * 2)create statement/query.
 * 3)execute query
 * 4)close connection.
 */
public class Demo1 {

	public static void main(String[] args) throws SQLException {
//		1) create a connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/instagram","root","SANJAY@4VZ24MC099");
		
//		2)create a statement
		Statement stmt = con.createStatement();
		
//		String str="INSERT INTO INSTAGRAM VALUES('c',3)";
//		String str1="update instagram set name='sam' where id =3";
		String str2="delete from instagram where id =3";
		
		
//		3)execute statement
//		stmt.execute(str);
//		stmt.execute(str1);
		stmt.execute(str2);
		
//		4)close the connection
		con.close();
		
		
		System.out.println("executed...");

	}

}
