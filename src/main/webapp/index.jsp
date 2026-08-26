<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%-- Head & CSS Include --%>
<%@ include file="includes/head.jsp" %>
<%-- Navbar Include --%>
<%@ include file="includes/navbar.jsp" %>

<!-- Main Content Container -->
<main class="flex-grow-1 container py-4">

<%-- Public Home View --%>
<%@ include file="views/public-home.jsp" %>

<%-- Community Group Chat View --%>
<%@ include file="views/community-hub.jsp" %>

<%-- Student Dashboard View --%>
<%@ include file="views/student-dashboard.jsp" %>

<%-- Teacher Dashboard View --%>
<%@ include file="views/teacher-dashboard.jsp" %>

<%-- Admin Control Panel View --%>
<%@ include file="views/admin-dashboard.jsp" %>

<%-- Live Timed Quiz Engine View --%>
<%@ include file="views/quiz-taking.jsp" %>

</main>

<%-- Modals Include --%>
<%@ include file="modals/modals.jsp" %>

<%-- Footer & JS Include --%>
<%@ include file="includes/footer.jsp" %>