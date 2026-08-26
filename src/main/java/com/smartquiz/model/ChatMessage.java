package com.smartquiz.model;
public class ChatMessage { private int id; private String senderName; private String senderRole; private String message; private boolean isAnnouncement; private boolean isPinned; private String timestamp;
// 1. Default Constructor
public ChatMessage() {}

// 2. Parameter ၇ ခုပါသော Constructor (ဒီဟာ ပါရပါမည်)
public ChatMessage(int id, String senderName, String senderRole, String message, boolean isAnnouncement, boolean isPinned, String timestamp) {
    this.id = id;
    this.senderName = senderName;
    this.senderRole = senderRole;
    this.message = message;
    this.isAnnouncement = isAnnouncement;
    this.isPinned = isPinned;
    this.timestamp = timestamp;
}

// Getters and Setters
public int getId() { return id; }
public void setId(int id) { this.id = id; }

public String getSenderName() { return senderName; }
public void setSenderName(String senderName) { this.senderName = senderName; }

public String getSenderRole() { return senderRole; }
public void setSenderRole(String senderRole) { this.senderRole = senderRole; }

public String getMessage() { return message; }
public void setMessage(String message) { this.message = message; }

public boolean isAnnouncement() { return isAnnouncement; }
public void setAnnouncement(boolean isAnnouncement) { this.isAnnouncement = isAnnouncement; }

public boolean isPinned() { return isPinned; }
public void setPinned(boolean isPinned) { this.isPinned = isPinned; }

public String getTimestamp() { return timestamp; }
public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}