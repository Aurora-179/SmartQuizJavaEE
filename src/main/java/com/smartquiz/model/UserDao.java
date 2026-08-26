package com.smartquiz.model;

import java.sql.SQLException;
import java.util.List;

public interface UserDao {
    User authenticateStudent(String rollNo, String email, String password) throws ClassNotFoundException, SQLException;
    User authenticateStaff(String email, String password, String role) throws ClassNotFoundException, SQLException;
    boolean addStudent(User user) throws ClassNotFoundException, SQLException;
    boolean addTeacher(User user) throws ClassNotFoundException, SQLException;
    boolean updatePassword(int userId, String newPassword) throws ClassNotFoundException, SQLException;
    boolean updateStudentStatus(int studentId, String status) throws ClassNotFoundException, SQLException;
    List<User> getAllStudents() throws ClassNotFoundException, SQLException;
    List<User> getAllTeachers() throws ClassNotFoundException, SQLException;
}