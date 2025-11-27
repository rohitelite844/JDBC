import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Test2 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		//Step 01 register a driver
		Class.forName("com.mysql.cj.jdbc.Driver");//connector jar
		System.out.println("Step 01");
		
		//Step 02 connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rohitdb","root","MySQL*2#");
		System.out.println("Step 02");
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student roll : ");
		int id = Integer.parseInt(sc.nextLine());
		System.out.println("Enter student name : ");
		String name = sc.nextLine();
		System.out.println("Enter student addres : ");
		String  address = sc.nextLine();
		
		String sql = "insert into student(id,name,address) values(?,?,?)";
		
		
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setString(3, address);
		
		
		int a=ps.executeUpdate();//1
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