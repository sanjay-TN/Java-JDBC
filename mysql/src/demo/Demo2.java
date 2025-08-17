package demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;



/*
 * 1)create a connection
 * 2)create statement/query.
 * 3)execute query
 * 4)store data in result set
 * 5)close connection
 */
public class Demo2 {

	public static void main(String[] args) throws SQLException {
//		1) create a connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/instagram","root","SANJAY@4VZ24MC099");
		
//		2)create a statement
		Statement stmt = con.createStatement();
		
//		String str="INSERT INTO INSTAGRAM VALUES('c',3)";
//		String str1="update instagram set name='sam' where id =3";
//		String str2="delete from instagram where id =3";
		String str3="select name,id from instagram";
		
		
//		3)execute statement and 4) store data in result set
//		stmt.execute(str);
//		stmt.execute(str1);
//		stmt.execute(str2);
		ResultSet rs=stmt.executeQuery(str3);
		while(rs.next())
		{
			String n=rs.getString("name");
			int i=rs.getInt("id");
			System.out.println(n+" "+i);
		}
		
		
//		5)close the connection
		con.close();
		
		
		System.out.println("executed...");

	}

}
