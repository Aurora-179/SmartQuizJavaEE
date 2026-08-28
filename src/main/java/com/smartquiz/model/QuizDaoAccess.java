package com.smartquiz.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizDaoAccess implements QuizDao {

    private Connection con;

    public QuizDaoAccess() throws ClassNotFoundException, SQLException {
        this.con = DBConnection.connection();
    }

    @Override
    public List<Quiz> getAllQuizzes() throws ClassNotFoundException, SQLException {
        List<Quiz> list = new ArrayList<>();
        String sql = "SELECT * FROM quizzes ORDER BY id DESC";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            Quiz q = new Quiz();
            q.setId(rs.getInt("id"));
            q.setTitle(rs.getString("title"));
            q.setCategory(rs.getString("category"));
            q.setYear(rs.getString("target_year"));
            q.setMajor(rs.getString("target_major"));
            q.setSubject(rs.getString("subject_name"));
            q.setCode(rs.getString("access_code"));
            q.setOverallTime(rs.getInt("overall_time"));
            q.setQuestionTime(rs.getInt("question_time"));
            q.setStartTime(rs.getString("start_time"));
            q.setEndTime(rs.getString("end_time"));
            q.setTeacherName(rs.getString("teacher_name"));
            q.setPublic(rs.getBoolean("is_public"));

            q.setQuestions(getQuestionsForQuiz(q.getId()));
            list.add(q);
        }
        return list;
    }

    private List<Question> getQuestionsForQuiz(int quizId) throws ClassNotFoundException, SQLException {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE quiz_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, quizId);
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            Question qn = new Question();
            qn.setId(rs.getInt("id"));
            qn.setQuizId(rs.getInt("quiz_id"));
            qn.setType(rs.getString("type"));
            qn.setText(rs.getString("question_text"));
            qn.setChoicesJson(rs.getString("choices_json"));
            qn.setAnswer(rs.getString("correct_answer"));
            list.add(qn);
        }
        return list;
    }

    @Override
    public boolean createQuiz(Quiz quiz) throws ClassNotFoundException, SQLException {
        String sql = "INSERT INTO quizzes (title, category, target_year, target_major, subject_name, access_code, overall_time, question_time, start_time, end_time, teacher_name, is_public) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, quiz.getTitle());
        ps.setString(2, quiz.getCategory());
        ps.setString(3, quiz.getYear());
        ps.setString(4, quiz.getMajor());
        ps.setString(5, quiz.getSubject());
        ps.setString(6, quiz.getCode());
        ps.setInt(7, quiz.getOverallTime());
        ps.setInt(8, quiz.getQuestionTime());
        ps.setString(9, quiz.getStartTime());
        ps.setString(10, quiz.getEndTime());
        ps.setString(11, quiz.getTeacherName());
        ps.setBoolean(12, quiz.isPublic());

        int affected = ps.executeUpdate();
        if (affected > 0 && quiz.getQuestions() != null) {
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                int quizId = keys.getInt(1);
                quiz.setId(quizId);
                String qnSql = "INSERT INTO questions (quiz_id, type, question_text, choices_json, correct_answer) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement qnPs = con.prepareStatement(qnSql, Statement.RETURN_GENERATED_KEYS);
                for (Question qn : quiz.getQuestions()) {
                    qnPs.setInt(1, quizId);
                    qnPs.setString(2, qn.getType());
                    qnPs.setString(3, qn.getText());
                    qnPs.setString(4, qn.getChoicesJson());
                    qnPs.setString(5, qn.getAnswer());
                    qnPs.executeUpdate();
                    ResultSet questionKeys = qnPs.getGeneratedKeys();
                    if (questionKeys.next()) {
                        qn.setId(questionKeys.getInt(1));
                        qn.setQuizId(quizId);
                    }
                }
            }
            return true;
        }
        return false;
    }

    // ⭐ QuizUpdateController အတွက် လိုအပ်သော updateQuiz method ⭐
    @Override
    public boolean updateQuiz(Quiz quiz) throws ClassNotFoundException, SQLException {
        String sql = "UPDATE quizzes SET title = ?, category = ?, target_year = ?, target_major = ?, subject_name = ?, overall_time = ?, question_time = ?, is_public = ? WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, quiz.getTitle());
        ps.setString(2, quiz.getCategory());
        ps.setString(3, quiz.getYear());
        ps.setString(4, quiz.getMajor());
        ps.setString(5, quiz.getSubject());
        ps.setInt(6, quiz.getOverallTime());
        ps.setInt(7, quiz.getQuestionTime());
        ps.setBoolean(8, quiz.isPublic());
        ps.setInt(9, quiz.getId());

        return ps.executeUpdate() > 0;
    }

    @Override
    public boolean deleteQuiz(int quizId) throws ClassNotFoundException, SQLException {
        String sql = "DELETE FROM quizzes WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, quizId);
        return ps.executeUpdate() > 0;
    }

    @Override
    public boolean submitAttempt(QuizAttempt attempt) throws ClassNotFoundException, SQLException {
        String sql = "INSERT INTO quiz_attempts (quiz_id, student_roll, student_name, score, total, status) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, attempt.getQuizId());
        ps.setString(2, attempt.getStudentRoll());
        ps.setString(3, attempt.getStudentName());
        ps.setInt(4, attempt.getScore());
        ps.setInt(5, attempt.getTotal());
        ps.setString(6, attempt.getStatus());
        return ps.executeUpdate() > 0;
    }

    @Override
    public List<QuizAttempt> getAttemptsByQuiz(int quizId) throws ClassNotFoundException, SQLException {
        List<QuizAttempt> list = new ArrayList<>();
        String sql = "SELECT * FROM quiz_attempts WHERE quiz_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, quizId);
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            QuizAttempt att = new QuizAttempt();
            att.setId(rs.getInt("id"));
            att.setQuizId(rs.getInt("quiz_id"));
            att.setStudentRoll(rs.getString("student_roll"));
            att.setStudentName(rs.getString("student_name"));
            att.setScore(rs.getInt("score"));
            att.setTotal(rs.getInt("total"));
            att.setStatus(rs.getString("status"));
            att.setSubmittedAt(rs.getString("submitted_at"));
            
            list.add(att);
        }
        return list;
    }

    public List<QuizAttempt> getAllAttempts() throws SQLException {
        List<QuizAttempt> list = new ArrayList<>();
        String sql = "SELECT * FROM quiz_attempts ORDER BY submitted_at DESC, id DESC";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            QuizAttempt att = new QuizAttempt();
            att.setId(rs.getInt("id"));
            att.setQuizId(rs.getInt("quiz_id"));
            att.setStudentRoll(rs.getString("student_roll"));
            att.setStudentName(rs.getString("student_name"));
            att.setScore(rs.getInt("score"));
            att.setTotal(rs.getInt("total"));
            att.setStatus(rs.getString("status"));
            att.setSubmittedAt(rs.getString("submitted_at"));
            list.add(att);
        }
        return list;
    }
}
