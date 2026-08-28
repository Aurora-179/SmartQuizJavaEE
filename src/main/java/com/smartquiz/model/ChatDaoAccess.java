package com.smartquiz.model;
import java.sql.*; 
import java.util.ArrayList; 
import java.util.List;

public class ChatDaoAccess implements ChatDao {
private Connection con;

public ChatDaoAccess() throws ClassNotFoundException, SQLException {
    this.con = DBConnection.connection();
}


public List<ChatMessage> getAllMessages() throws ClassNotFoundException, SQLException {
    List<ChatMessage> list = new ArrayList<>();
    String sql = "SELECT *, DATE_FORMAT(created_at, '%h:%i %p') as formatted_time FROM chat_messages ORDER BY id ASC";
    PreparedStatement ps = con.prepareStatement(sql);
    ResultSet rs = ps.executeQuery();
    while (rs.next()) {
        list.add(new ChatMessage(rs.getInt("id"), rs.getString("sender_name"), rs.getString("sender_role"), rs.getString("message"), rs.getBoolean("is_announcement"), rs.getBoolean("is_pinned"), rs.getString("formatted_time")));
    }
    return list;
}

public boolean addMessage(ChatMessage msg) throws ClassNotFoundException, SQLException {
    String sql = "INSERT INTO chat_messages (sender_name, sender_role, message, is_announcement) VALUES (?, ?, ?, ?)";
    PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
    ps.setString(1, msg.getSenderName());
    ps.setString(2, msg.getSenderRole());
    ps.setString(3, msg.getMessage());
    ps.setBoolean(4, msg.isAnnouncement());
    boolean success = ps.executeUpdate() > 0;
    if (success) {
        ResultSet keys = ps.getGeneratedKeys();
        if (keys.next()) msg.setId(keys.getInt(1));
        msg.setTimestamp(new java.text.SimpleDateFormat("hh:mm a").format(new java.util.Date()));
    }
    return success;
}


public boolean deleteMessage(int msgId) throws ClassNotFoundException, SQLException {
    String sql = "DELETE FROM chat_messages WHERE id = ?";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setInt(1, msgId);
    return ps.executeUpdate() > 0;
}


public boolean togglePinMessage(int msgId) throws ClassNotFoundException, SQLException {
    String unpinSql = "UPDATE chat_messages SET is_pinned = FALSE";
    PreparedStatement ps1 = con.prepareStatement(unpinSql);
    ps1.executeUpdate();

    String pinSql = "UPDATE chat_messages SET is_pinned = TRUE WHERE id = ?";
    PreparedStatement ps2 = con.prepareStatement(pinSql);
    ps2.setInt(1, msgId);
    return ps2.executeUpdate() > 0;
}
}
