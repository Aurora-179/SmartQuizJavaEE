
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.smartquiz.model.Quiz" %>
<%@ page import="com.smartquiz.model.User" %>
<%@ page import="com.smartquiz.model.ChatMessage" %>

    <!-- Footer Section -->
    <footer class="bg-dark text-white pt-5 pb-3 mt-5 no-print border-top">
        <div class="container">
            <div class="row g-4 mb-4">
                <div class="col-lg-5 col-md-6">
                    <div class="d-flex align-items-center gap-2 mb-3">
                        <i class="fa-solid fa-graduation-cap fs-2 text-emerald"></i>
                        <span class="fs-4 fw-bold">Smart Quiz System</span>
                    </div>
                    <p class="text-secondary small leading-relaxed pe-lg-4">
                        Comprehensive academic examination and learning management system.
                    </p>
                </div>
                <div class="col-lg-3 col-md-6">
                    <h6 class="fw-bold text-white mb-3 text-uppercase tracking-wider">Quick Navigation</h6>
                    <ul class="list-unstyled space-y-2 small">
                        <li><a href="#" onclick="navigateToHome()" class="text-secondary text-decoration-none"><i class="fa-solid fa-chevron-right me-2 text-sage"></i>Home Portal</a></li>
                        <li><a href="#practiceSection" onclick="navigateToHome()" class="text-secondary text-decoration-none"><i class="fa-solid fa-chevron-right me-2 text-sage"></i>Practice Quizzes</a></li>
                        <li><a href="#" onclick="showCommunityView()" class="text-secondary text-decoration-none"><i class="fa-solid fa-chevron-right me-2 text-sage"></i>Community Chat</a></li>
                        <li><a href="#featuresSection" onclick="navigateToHome()" class="text-secondary text-decoration-none"><i class="fa-solid fa-chevron-right me-2 text-sage"></i>Platform Features</a></li>
                        <li><a href="#aboutSection" onclick="navigateToHome()" class="text-secondary text-decoration-none"><i class="fa-solid fa-chevron-right me-2 text-sage"></i>About Us</a></li>
                        <li><a href="#contactSection" onclick="navigateToHome()" class="text-secondary text-decoration-none"><i class="fa-solid fa-chevron-right me-2 text-sage"></i>Contact Support</a></li>
                    </ul>
                </div>
                <div class="col-lg-4 col-md-12">
                    <h6 class="fw-bold text-white mb-3 text-uppercase tracking-wider">University Location</h6>
                    <p class="text-secondary small mb-2"><i class="fa-solid fa-location-dot me-2 text-emerald"></i> University of Technology (Yatanarpon Cyber City)</p>
                    <p class="text-secondary small mb-2"><i class="fa-solid fa-envelope me-2 text-emerald"></i> support@smartquiz.edu.mm</p>
                </div>
            </div>
            <div class="border-top border-secondary pt-3 text-center">
                <p class="mb-0 text-secondary small">&copy; 2026 Smart Quiz - University of Technology (Yatanarpon Cyber City)</p>
            </div>
        </div>
    </footer>

    <!-- Gson Library မလိုဘဲ Native Java String ဖြင့် Data များကို JavaScript သို့ လွှဲပြောင်းပေးခြင်း -->
    <script>
    <%
        // DashboardDataController မှ ပို့လိုက်သော Data များကို ဆွဲယူခြင်း
        List<Quiz> quizList = (List<Quiz>) request.getAttribute("quizList");
        List<User> studentList = (List<User>) request.getAttribute("studentList");
        List<User> teacherList = (List<User>) request.getAttribute("teacherList");
        List<ChatMessage> chatList = (List<ChatMessage>) request.getAttribute("chatMessages");

        // 1. Quizzes Data String Builder
        StringBuilder quizJson = new StringBuilder("[");
        if (quizList != null) {
            for (int i = 0; i < quizList.size(); i++) {
                Quiz q = quizList.get(i);
                
                StringBuilder qnJson = new StringBuilder("[");
                if (q.getQuestions() != null) {
                    for (int j = 0; j < q.getQuestions().size(); j++) {
                        Question qn = q.getQuestions().get(j);
                        qnJson.append("{")
                              .append("\"id\":").append(qn.getId()).append(",")
                              .append("\"type\":\"").append(qn.getType() != null ? qn.getType() : "mcq").append("\",")
                              .append("\"text\":\"").append(qn.getText() != null ? qn.getText().replace("\"", "\\\"").replace("\n", "\\n") : "").append("\",")
                              .append("\"choices\":").append(qn.getChoicesJson() != null && !qn.getChoicesJson().trim().isEmpty() ? qn.getChoicesJson() : "[]").append(",")
                              .append("\"answer\":\"").append(qn.getAnswer() != null ? qn.getAnswer().replace("\"", "\\\"") : "").append("\"")
                              .append("}");
                        if (j < q.getQuestions().size() - 1) qnJson.append(",");
                    }
                }
                qnJson.append("]");

                quizJson.append("{")
                        .append("\"id\":").append(q.getId()).append(",")
                        .append("\"title\":\"").append(q.getTitle() != null ? q.getTitle().replace("\"", "\\\"") : "").append("\",")
                        .append("\"year\":\"").append(q.getYear() != null ? q.getYear() : "").append("\",")
                        .append("\"major\":\"").append(q.getMajor() != null ? q.getMajor() : "").append("\",")
                        .append("\"subject\":\"").append(q.getSubject() != null ? q.getSubject() : "").append("\",")
                        .append("\"code\":\"").append(q.getCode() != null ? q.getCode() : "").append("\",")
                        .append("\"overallTime\":").append(q.getOverallTime()).append(",")
                        .append("\"questionTime\":").append(q.getQuestionTime()).append(",")
                        .append("\"isPublic\":").append(q.isPublic()).append(",")
                        .append("\"teacherName\":\"").append(q.getTeacherName() != null ? q.getTeacherName() : "").append("\",")
                        .append("\"questions\":").append(qnJson.toString())
                        .append("}");
                if (i < quizList.size() - 1) quizJson.append(",");
            }
        }
        quizJson.append("]");

        // 2. Students Data String Builder
        StringBuilder studentJson = new StringBuilder("[");
        if (studentList != null) {
            for (int i = 0; i < studentList.size(); i++) {
                User s = studentList.get(i);
                studentJson.append("{")
                           .append("\"id\":").append(s.getId()).append(",")
                           .append("\"rollNo\":\"").append(s.getRollNo() != null ? s.getRollNo() : "").append("\",")
                           .append("\"name\":\"").append(s.getName() != null ? s.getName().replace("\"", "\\\"") : "").append("\",")
                           .append("\"email\":\"").append(s.getEmail() != null ? s.getEmail() : "").append("\",")
                           .append("\"year\":\"").append(s.getYear() != null ? s.getYear() : "").append("\",")
                           .append("\"major\":\"").append(s.getMajor() != null ? s.getMajor() : "").append("\",")
                           .append("\"pass\":\"").append(s.getPassword() != null ? s.getPassword() : "").append("\",")
                           .append("\"status\":\"").append(s.getStatus() != null ? s.getStatus() : "approved").append("\"")
                           .append("}");
                if (i < studentList.size() - 1) studentJson.append(",");
            }
        }
        studentJson.append("]");

        // 3. Teachers Data String Builder
        StringBuilder teacherJson = new StringBuilder("[");
        if (teacherList != null) {
            for (int i = 0; i < teacherList.size(); i++) {
                User t = teacherList.get(i);
                teacherJson.append("{")
                           .append("\"id\":").append(t.getId()).append(",")
                           .append("\"name\":\"").append(t.getName() != null ? t.getName().replace("\"", "\\\"") : "").append("\",")
                           .append("\"email\":\"").append(t.getEmail() != null ? t.getEmail() : "").append("\",")
                           .append("\"dept\":\"").append(t.getDepartment() != null ? t.getDepartment() : "").append("\",")
                           .append("\"pass\":\"").append(t.getPassword() != null ? t.getPassword() : "").append("\"")
                           .append("}");
                if (i < teacherList.size() - 1) teacherJson.append(",");
            }
        }
        teacherJson.append("]");

        // 4. Chat Messages String Builder
        StringBuilder chatJson = new StringBuilder("[");
        if (chatList != null) {
            for (int i = 0; i < chatList.size(); i++) {
                ChatMessage c = chatList.get(i);
                chatJson.append("{")
                        .append("\"id\":").append(c.getId()).append(",")
                        .append("\"senderName\":\"").append(c.getSenderName() != null ? c.getSenderName().replace("\"", "\\\"") : "").append("\",")
                        .append("\"role\":\"").append(c.getSenderRole() != null ? c.getSenderRole() : "").append("\",")
                        .append("\"message\":\"").append(c.getMessage() != null ? c.getMessage().replace("\"", "\\\"").replace("\n", "\\n") : "").append("\",")
                        .append("\"isAnnouncement\":").append(c.isAnnouncement()).append(",")
                        .append("\"isPinned\":").append(c.isPinned()).append(",")
                        .append("\"timestamp\":\"").append(c.getTimestamp() != null ? c.getTimestamp() : "").append("\"")
                        .append("}");
                if (i < chatList.size() - 1) chatJson.append(",");
            }
        }
        chatJson.append("]");

        // 5. Session User String Builder
        User sessionUser = (User) session.getAttribute("user");
        if (sessionUser == null) {
            sessionUser = (User) request.getAttribute("user");
        }
        StringBuilder sessionUserJson = new StringBuilder("null");
        if (sessionUser != null) {
            sessionUserJson = new StringBuilder("{");
            sessionUserJson.append("\"id\":").append(sessionUser.getId()).append(",")
                           .append("\"rollNo\":\"").append(sessionUser.getRollNo() != null ? sessionUser.getRollNo() : "").append("\",")
                           .append("\"name\":\"").append(sessionUser.getName() != null ? sessionUser.getName().replace("\"", "\\\"") : "").append("\",")
                           .append("\"email\":\"").append(sessionUser.getEmail() != null ? sessionUser.getEmail() : "").append("\",")
                           .append("\"role\":\"").append(sessionUser.getRole() != null ? sessionUser.getRole() : "guest").append("\",")
                           .append("\"year\":\"").append(sessionUser.getYear() != null ? sessionUser.getYear() : "").append("\",")
                           .append("\"major\":\"").append(sessionUser.getMajor() != null ? sessionUser.getMajor() : "").append("\",")
                           .append("\"dept\":\"").append(sessionUser.getDepartment() != null ? sessionUser.getDepartment() : "").append("\"")
                           .append("}");
        }
    %>

<script>
// Global Variables များထံသို့ လွှဲပေးခြင်း
var dbQuizzesFromServlet = <%= quizJson.toString() %>;
var dbStudentsFromServlet = <%= studentJson.toString() %>;
var dbTeachersFromServlet = <%= teacherJson.toString() %>;
var dbChatsFromServlet = <%= chatJson.toString() %>;
var dbSessionUserFromServlet = <%= sessionUserJson.toString() %>;
</script>

    <!-- Bootstrap 5 JS Bundle CDN -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <!-- Custom External JS File -->
    <script src="${pageContext.request.contextPath}/index.js"></script>
</body>
</html>


                