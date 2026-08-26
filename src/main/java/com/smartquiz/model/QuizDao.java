package com.smartquiz.model;

import java.sql.SQLException;
import java.util.List;

public interface QuizDao {
    List<Quiz> getAllQuizzes() throws ClassNotFoundException, SQLException;
    boolean createQuiz(Quiz quiz) throws ClassNotFoundException, SQLException;
    boolean updateQuiz(Quiz quiz) throws ClassNotFoundException, SQLException;
    boolean deleteQuiz(int quizId) throws ClassNotFoundException, SQLException;
    boolean submitAttempt(QuizAttempt attempt) throws ClassNotFoundException, SQLException;
    List<QuizAttempt> getAttemptsByQuiz(int quizId) throws ClassNotFoundException, SQLException;
}