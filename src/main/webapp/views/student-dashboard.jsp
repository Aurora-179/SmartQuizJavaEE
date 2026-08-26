<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>


        <!-- ==================== PROTECTED STUDENT DASHBOARD ==================== -->
        
        <section id="view-student-dashboard" class="d-none space-y-4 fade-in">
            <!-- Student Profile Header Card -->
            <div class="card border-0 shadow-sm rounded-4 p-4 mb-4">
                <div class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center gap-3">
                    <div>
                        <h3 class="fw-bold mb-1 text-dark" id="studentWelcomeName">Student Dashboard</h3>
                        <p class="text-muted mb-0 small">
                            Roll No: <span id="studentRollDisplay" class="fw-bold text-sage">-</span> | 
                            Email: <span id="studentEmailDisplay" class="fw-bold text-sage">-</span> | 
                            Academic Scope: <span id="studentScopeDisplay" class="fw-bold text-sage">-</span>
                        </p>
                    </div>
                    <button onclick="openChangePasswordModal()" class="btn btn-outline-sage btn-sm rounded-3">
                        <i class="fa-solid fa-key me-1"></i> Change Password
                    </button>
                </div>
            </div>

            <!-- Pre-Enrolled Subjects List Card -->
            <div class="card border-0 shadow-sm rounded-4 p-4 mb-4 bg-body-tertiary">
                <h5 class="fw-bold mb-3 text-dark"><i class="fa-solid fa-book-bookmark text-sage me-2"></i> Your Pre-Enrolled Major Subjects</h5>
                <div id="enrolledSubjectsContainer" class="d-flex flex-wrap gap-2">
                    <!-- Enrolled badges generated via JS -->
                </div>
            </div>

            <!-- 6-Digit Quiz Access Join Box -->
            <div class="card border-0 shadow-sm rounded-4 bg-sage text-white p-4 mb-4">
                <div class="max-w-xl">
                    <h4 class="fw-bold mb-1"><i class="fa-solid fa-lock-open me-2"></i> Join Graded Course Examination</h4>
                    <p class="small mb-3 text-white-50">Enter the secret 6-digit access code provided by your instructor to start your official course exam.</p>
                    <div class="input-group">
                        <input type="text" id="joinCodeInput" maxlength="6" placeholder="e.g. 849201" class="form-control form-control-lg text-uppercase font-monospace fw-bold tracking-widest text-dark">
                        <button onclick="attemptJoinGradedQuiz()" class="btn btn-dark fw-bold px-4">
                            Join Examination <i class="fa-solid fa-arrow-right ms-1"></i>
                        </button>
                    </div>
                </div>
            </div>

            <!-- Major Announcements & Assigned Examinations -->
            <div class="row g-4">
                <!-- Academic Major Notifications -->
                <div class="col-lg-4">
                    <div class="card border-0 shadow-sm rounded-4 p-3 h-100">
                        <h5 class="fw-bold mb-3 text-dark"><i class="fa-solid fa-bell text-warning me-2"></i> Scope Announcements</h5>
                        <div id="studentNotificationList" class="space-y-2 overflow-auto max-h-300">
                            <!-- Dynamic Notifications -->
                        </div>
                    </div>
                </div>

                <!-- Assigned Course Examinations & History Review -->
                <div class="col-lg-8">
                    <div class="card border-0 shadow-sm rounded-4 p-3 h-100">
                        <h5 class="fw-bold mb-3 d-flex justify-content-between align-items-center text-dark">
                            <span><i class="fa-solid fa-calendar-check text-sage me-2"></i> Assigned Examinations & Review</span>
                            <span class="badge bg-sage-light text-sage fw-bold border border-sage-subtle">Strict Scope Guard</span>
                        </h5><div id="studentAssignedQuizzesList" class="space-y-3">
                            <!-- Dynamic Course Quizzes -->
                        </div>
                    </div>
                </div>
            </div>
        </section>
        
       