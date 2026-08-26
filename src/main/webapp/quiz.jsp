<%@ page contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>SmartQuiz</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/index.css">
</head>

<body>

    <div id="app">

        <%@ include file="includes/navbar.jsp" %>

        <main class="flex-grow-1 container py-4">

            <%@ include file="views/public-home.jsp" %>

            <%@ include file="views/community-hub.jsp" %>

            <%@ include file="views/student-dashboard.jsp" %>

            <%@ include file="views/teacher-dashboard.jsp" %>

            <%@ include file="views/admin-dashboard.jsp" %>

            <%@ include file="views/quiz-taking.jsp" %>

        </main>

        <%@ include file="includes/footer.jsp" %>

    </div>


    <!-- JavaScript Context Path -->
    <script>
        window.APP_CONTEXT = "${pageContext.request.contextPath}";
    </script>

    <script src="${pageContext.request.contextPath}/index.js"></script>

</body>
</html>