package com.royal.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.royal.bean.UserBean;
import com.royal.bean.UserNoteBean;
import com.royal.util.DBConnection;

public class UserDao {
	
	public static int insertUser(UserBean ubean) {
		
		String insertQuery = "INSERT INTO user (username, email, password) VALUES (?,?,?)";
		
		Connection conn = DBConnection.getConnection();

		int rowsAffected = 0;
		
		PreparedStatement pstmt = null;
		
		if(conn != null) {
			
			try {
				pstmt = conn.prepareStatement(insertQuery);
				
				pstmt.setString(1, ubean.getUsername());
				pstmt.setString(2, ubean.getEmail());
				pstmt.setString(3, ubean.getPassword());
				
				rowsAffected = pstmt.executeUpdate();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
		}else {
			System.out.println("DB-Connection-Error");
		}
		
		return rowsAffected;
	}

	public static boolean authenticateUser(String email, String password) {
		
		String getQuery = "SELECT * FROM user WHERE email = ? and password = ?";
		
		Connection conn = DBConnection.getConnection();
		
		PreparedStatement pstmt = null;
		
		ResultSet rs = null;
		
		UserBean ubean = null;
		
		if(conn != null) {
			
			try {
				pstmt = conn.prepareStatement(getQuery);
				
				pstmt.setString(1, email);
				pstmt.setString(2, password);
				
				rs = pstmt.executeQuery();
				
				if(rs.next()) {
					ubean = new UserBean(rs.getString("username"), rs.getString("email"), rs.getString("password"));
					return true;
				}
				
				return false;
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
		}else {
			System.out.println("DB-Connection-Err");
		}
		
		return false;
	}
	
	public static void main(String[] args) {
		
	}

	public static UserBean getUserRecordByEmail(String email) {
		String getQuery = "SELECT * FROM user WHERE email = ?";
		
		Connection conn = DBConnection.getConnection();
		
		PreparedStatement pstmt = null;
		
		ResultSet rs = null;
		
		UserBean ubean = null;
		
		if(conn != null) {
			
			try {
				pstmt = conn.prepareStatement(getQuery);
				
				pstmt.setString(1, email);
				
				rs = pstmt.executeQuery();
				
				if(rs.next()) {
					ubean = new UserBean(rs.getInt("id"),rs.getString("username"), rs.getString("email"), rs.getString("password"));
				}
				
				return ubean;
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
		}else {
			System.out.println("DB-Connection-Err");
		}
		return null;
	}

	public static int insertUserNote(UserNoteBean unbean) {
		String insertQuery = "INSERT INTO usernote (title, description, userid) VALUES (?,?,?)";
		
		Connection conn = DBConnection.getConnection();
		
		int rowsAffected = 0;
		
		PreparedStatement pstmt = null;
		
		if(conn != null) {
			try {
				pstmt = conn.prepareStatement(insertQuery);
				
				pstmt.setString(1, unbean.getTitle());
				pstmt.setString(2, unbean.getDescription());
				pstmt.setInt(3, unbean.getUserid());
				
				rowsAffected = pstmt.executeUpdate();
				
				return rowsAffected;
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}else {
			System.out.println("DB-Connection-Error");
		}
		return 0;
	}

	public static ArrayList<UserNoteBean> getNoteRecords(int id) {
		String getQuery = "SELECT * FROM usernote WHERE userid = ?";
		
		ArrayList<UserNoteBean> notes = new ArrayList<UserNoteBean>();
		
		Connection conn = DBConnection.getConnection();
		
		PreparedStatement pstmt = null;
		
		ResultSet rs = null;
		
		UserNoteBean unbean = null;
		
		if(conn != null) {
			try {
				pstmt = conn.prepareStatement(getQuery);
				
				pstmt.setInt(1, id);
				
				rs = pstmt.executeQuery();
				
				while(rs.next()) {
					unbean = new UserNoteBean(rs.getInt("id"),rs.getString("title"), rs.getString("description"), rs.getInt("userid"), rs.getDate("date"));
					notes.add(unbean);
				}
				
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}else {
			System.out.println("DB-Connection-Error");
		}
		
		return notes;
	}

	public static int deleteNote(int id) {
		String deleteQuery = "DELETE FROM usernote WHERE id = ?";
		
		Connection conn = DBConnection.getConnection();
		
		int rowsAffected = 0;
		
		PreparedStatement  pstmt = null;
		
		if(conn != null) {
			try {
				pstmt = conn.prepareStatement(deleteQuery);
				
				pstmt.setInt(1, id);
				
				rowsAffected = pstmt.executeUpdate();
				
				return rowsAffected;
				
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
		}
		return 0;
	}

	public static UserNoteBean getNoteRecordByIdForEdit(int id) {
		String getQuery = "SELECT * FROM usernote WHERE id = ?";
		
		Connection conn = DBConnection.getConnection();
		
		ResultSet rs = null;
		
		PreparedStatement  pstmt = null;
		
		UserNoteBean unbean = null;
		
		if(conn != null) {
			try {
				pstmt = conn.prepareStatement(getQuery);
				
				pstmt.setInt(1, id);
				
				rs = pstmt.executeQuery();
				
				if(rs.next()) {
					unbean = new UserNoteBean(rs.getInt("id"), rs.getString("title"), rs.getString("description"), rs.getInt("userid"));
				}
				
				return unbean;
				
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
		}
		
		
		return null;
	}

	public static int updateNoteRecord(UserNoteBean unbean) {
		String updateQuery = "UPDATE usernote set title = ?, description = ? WHERE id = ?";
		
		Connection conn = DBConnection.getConnection();
		
		int rowsAffected = 0;
		
		PreparedStatement  pstmt = null;
		
		if(conn != null) {
			try {
				pstmt = conn.prepareStatement(updateQuery);
				
				pstmt.setString(1, unbean.getTitle());
				pstmt.setString(2, unbean.getDescription());
				pstmt.setInt(3,unbean.getId());
				
				rowsAffected = pstmt.executeUpdate();
				
				return rowsAffected;
				
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
		}
		return 0;
	}

	public static ArrayList<UserNoteBean> searchNote(int userid, String query) {
		String getQuery = "SELECT * FROM usernote WHERE userid = ? AND LOWER(title) LIKE ?";
		
		Connection conn = DBConnection.getConnection();
		
		ResultSet rs = null;
		
		PreparedStatement pstmt = null;
		
		ArrayList<UserNoteBean> notes = new ArrayList<UserNoteBean>();
		
		UserNoteBean unbean = null;
		
		if(conn != null) {
			try {
				pstmt = conn.prepareStatement(getQuery);
				
				pstmt.setInt(1, userid);
				pstmt.setString(2, "%"+query.toLowerCase()+"%");
				
				rs = pstmt.executeQuery();
				
				while(rs.next()) {
					unbean = new UserNoteBean(rs.getInt("id"), rs.getString("title"), rs.getString("description"), rs.getInt("userid"));
					notes.add(unbean);
				}
				
				return notes;
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}else {
			System.out.println("DB-Connection-Err");
		}
		return null;
	}

}
