package ro.emanuel.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import ro.emanuel.helper.DBHelper;
import ro.emanuel.pojo.Avioane;


public class AvioaneDao {
	
	public static Avioane getAvioaneById(int id) throws ClassNotFoundException, SQLException {
		
		Connection con = DBHelper.getConnection();
		
		String q = "select * from avioane where id = " + id;
		Statement s = con.createStatement();
		
		ResultSet rs = s.executeQuery(q);
		
		
		boolean exists = rs.next();
		
		if(exists == true) {
			return new Avioane(rs.getInt("id"), rs.getString("nume"), rs.getString("tip"));
		}
		
		return null;
	}
	
	public static ArrayList<Avioane> getAll() throws ClassNotFoundException, SQLException{
		ArrayList<Avioane> result =  new ArrayList<Avioane>();
		Connection con = DBHelper.getConnection();
		String query="select * from avioane";
		Statement stmt=con.createStatement();
		ResultSet rs=stmt.executeQuery(query);
		while(rs.next()) {
			Avioane m=new Avioane();
			m.setId(rs.getInt("id"));
			m.setNume(rs.getString("nume"));
			m.setTip(rs.getString("tip"));
			result.add(m);
		}
		return result;
	}
	
	
	public static void create(Avioane k ) throws ClassNotFoundException, SQLException {
		Connection con =DBHelper.getConnection();
		String insertQuery ="insert into avioane(nume, tip) values(?, ?)";
		PreparedStatement p = con.prepareStatement(insertQuery);
		p.setString(1, k.getNume());
		p.setString(2, k.getTip());
		p.executeUpdate();
		
		DBHelper.getConnection();
	}	
}
	