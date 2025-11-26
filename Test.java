import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Test {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		//Step 01 register a driver
		Class.forName("com.mysql.cj.jdbc.Driver");//connector jar
		System.out.println("Step 01");
		
		//Step 02 connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rohitdb","root","MySQL*2#");
		System.out.println("Step 02");
		
		//Step 03 createstatement
		Statement st = con.createStatement();
		System.out.println("Step 03");
		
		//Step 04 executeupdate
		String sql = "insert student (name,address) values('rohit','nagpur')";
		System.out.println("Step 04");
	    
		int a=st.executeUpdate(sql);//1
		if(a>0)
		{
			System.out.println("Data Inserted");
		}
		else 
		{
			System.out.println("Data not Inserted");
		}

		//step 05 
		con.close();
	

}
}