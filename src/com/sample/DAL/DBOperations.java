package com.sample.DAL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.sample.models.Employee;


public class DBOperations {
	
	public static void insert(Employee emp) {
		Connection con= DBConnection.getConnection();
		String query="insert into employees(name,age,city,designation,salary) values(?,?,?,?,?)";
		try {
			PreparedStatement stmt= con.prepareStatement(query);
			stmt.setString(1, emp.getName());
			stmt.setInt(2,emp.getAge());
			stmt.setString(3,emp.getCity());
			stmt.setString(4, emp.getDesignation());
			stmt.setDouble(5, emp.getSalary());
			int rowCount = stmt.executeUpdate();
			System.out.println(rowCount>0?"Row(s) Inserted Successfully":"Failed to insert");
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	
	public static void update(Employee emp) {
		Connection con= DBConnection.getConnection();
		String query="update employees set name=?,age=?,city=?,designation=?,salary=? where id = ? ";
		System.out.println();
		try {
			PreparedStatement stmt= con.prepareStatement(query);
			stmt.setString(1, emp.getName());
			stmt.setInt(2,emp.getAge());
			stmt.setString(3,emp.getCity());
			stmt.setString(4, emp.getDesignation());
			stmt.setDouble(5, emp.getSalary());
			stmt.setInt(6, emp.getId());
			int rowCount = stmt.executeUpdate();
			System.out.println(rowCount>0?"Row(s) Inserted Successfully":"Failed to update");
			
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	
	public static void delete(int id) {
		Connection con= DBConnection.getConnection();
		String query="Delete from employees where id = ? ";
		try {
			PreparedStatement stmt= con.prepareStatement(query);
			stmt.setInt(1, id);
			int deleted_rowCount = stmt.executeUpdate();
			System.out.println(deleted_rowCount>0?"Row(s) Deleted Successfully":"Failed to Delete");
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	
	public static List<Employee> getAllEmployees(){
		Connection con= DBConnection.getConnection();
		String query="select * from employees";
		List<Employee> list = new ArrayList<>();
		try {
			PreparedStatement stmt= con.prepareStatement(query);
			ResultSet rs= stmt.executeQuery();
			while(rs.next()) {
				Employee emp = new Employee();
				emp.setId(rs.getInt("id"));
	            emp.setName(rs.getString("name"));
	            emp.setAge(rs.getInt("age"));
	            emp.setCity(rs.getString("city"));
	            emp.setDesignation(rs.getString("designation"));
	            emp.setSalary(rs.getDouble("salary"));
				list.add(emp);
			}
		}catch(SQLException e){
			e.printStackTrace();
		}
		return list;
	}
	
}
