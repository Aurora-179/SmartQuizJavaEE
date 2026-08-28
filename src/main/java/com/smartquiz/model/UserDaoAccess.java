package com.smartquiz.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoAccess implements UserDao {

    private Connection con;

    public UserDaoAccess() throws ClassNotFoundException, SQLException {
        this.con = DBConnection.connection();
    }

    @Override
    public User authenticateStudent(String rollNo, String email, String password) throws ClassNotFoundException, SQLException {
        User user = null;
        String sql = "SELECT * FROM users WHERE roll_no = ? AND email = ? AND password = ? AND role = 'student'";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, rollNo);
        ps.setString(2, email);
        ps.setString(3, password);
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            user = new User();
            user.setId(rs.getInt("id"));
            user.setRollNo(rs.getString("roll_no"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setRole(rs.getString("role"));
            user.setYear(rs.getString("academic_year"));
            user.setMajor(rs.getString("academic_major"));
            user.setDepartment(rs.getString("department"));
            user.setStatus(rs.getString("status"));
        }
        return user;
    }

    @Override
    public User authenticateStaff(String email, String password, String role) throws ClassNotFoundException, SQLException {
        User user = null;
        String sql = "SELECT * FROM users WHERE email = ? AND password = ? AND role = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, password);
        ps.setString(3, role);
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            user = new User();
            user.setId(rs.getInt("id"));
            user.setRollNo(rs.getString("roll_no"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setRole(rs.getString("role"));
            user.setYear(rs.getString("academic_year"));
            user.setMajor(rs.getString("academic_major"));
            user.setDepartment(rs.getString("department"));
            user.setStatus(rs.getString("status"));
        }
        return user;
    }

    @Override
    public boolean addStudent(User user) throws ClassNotFoundException, SQLException {
        String sql = "INSERT INTO users (roll_no, name, email, password, role, academic_year, academic_major, status) VALUES (?, ?, ?, ?, 'student', ?, ?, 'approved')";
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, user.getRollNo());
        ps.setString(2, user.getName());
        ps.setString(3, user.getEmail());
        ps.setString(4, user.getPassword());
        ps.setString(5, user.getYear());
        ps.setString(6, user.getMajor());
        boolean success = ps.executeUpdate() > 0;
        if (success) {
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) user.setId(keys.getInt(1));
        }
        return success;
    }

    @Override
    public boolean addTeacher(User user) throws ClassNotFoundException, SQLException {
        String sql = "INSERT INTO users (name, email, password, role, department) VALUES (?, ?, ?, 'teacher', ?)";
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, user.getName());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getPassword());
        ps.setString(4, user.getDepartment());
        boolean success = ps.executeUpdate() > 0;
        if (success) {
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) user.setId(keys.getInt(1));
        }
        return success;
    }

    @Override
    public boolean updatePassword(int userId, String newPassword) throws ClassNotFoundException, SQLException {
        String sql = "UPDATE users SET password = ? WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newPassword);
        ps.setInt(2, userId);
        return ps.executeUpdate() > 0;
    }

    @Override
    public boolean updateStudentStatus(int studentId, String status) throws ClassNotFoundException, SQLException {
        String sql = "UPDATE users SET status = ? WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, status);
        ps.setInt(2, studentId);
        return ps.executeUpdate() > 0;
    }

    @Override
    public List<User> getAllStudents() throws ClassNotFoundException, SQLException {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users WHERE role = 'student'";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            User user = new User();
            user.setId(rs.getInt("id"));
            user.setRollNo(rs.getString("roll_no"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setRole(rs.getString("role"));
            user.setYear(rs.getString("academic_year"));
            user.setMajor(rs.getString("academic_major"));
            user.setDepartment(rs.getString("department"));
            user.setStatus(rs.getString("status"));
            list.add(user);
        }
        return list;
    }

    @Override
    public List<User> getAllTeachers() throws ClassNotFoundException, SQLException {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users WHERE role = 'teacher'";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            User user = new User();
            user.setId(rs.getInt("id"));
            user.setRollNo(rs.getString("roll_no"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setRole(rs.getString("role"));
            user.setYear(rs.getString("academic_year"));
            user.setMajor(rs.getString("academic_major"));
            user.setDepartment(rs.getString("department"));
            user.setStatus(rs.getString("status"));
            list.add(user);
        }
        return list;
    }
}
