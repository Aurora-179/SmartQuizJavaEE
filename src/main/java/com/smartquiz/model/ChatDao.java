package com.smartquiz.model;

import java.sql.SQLException;
import java.util.List;

public interface ChatDao {
    List<ChatMessage> getAllMessages() throws ClassNotFoundException, SQLException;
    boolean addMessage(ChatMessage msg) throws ClassNotFoundException, SQLException;
    boolean deleteMessage(int msgId) throws ClassNotFoundException, SQLException;
    boolean togglePinMessage(int msgId) throws ClassNotFoundException, SQLException;
}