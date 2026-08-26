<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
        <!-- ==================== PROTECTED TEACHER DASHBOARD ==================== -->
        <section id="view-teacher-dashboard" class="d-none space-y-4 fade-in">
            <div class="card border-0 shadow-sm rounded-4 p-4 mb-4 d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center gap-3">
                <div>
                    <h3 class="fw-bold mb-1 text-dark" id="teacherPortalWelcome">Teacher Management Portal</h3>
                    <p class="text-muted mb-0 small">Create course examinations & public practice quizzes, generate access codes, and analyze student scores.</p>
                </div>
                <div class="d-flex gap-2">
                    <button onclick="openTeacherChangePasswordModal()" class="btn btn-outline-sage btn-sm rounded-3">
                        <i class="fa-solid fa-key me-1"></i> Change Password
                    </button>
                    <button onclick="openCreateQuizModal()" class="btn btn-sage fw-bold rounded-3 shadow-sm">
                        <i class="fa-solid fa-plus-circle me-1"></i> Create New Quiz
                    </button>
                </div>
            </div>

            <!-- Created Examinations Management Table -->
            <div class="card border-0 shadow-sm rounded-4 overflow-hidden mb-4">
                <div class="card-header bg-body-tertiary d-flex justify-content-between align-items-center py-3">
                    <h6 class="fw-bold mb-0 text-dark">Your Created Examinations & Practice Quizzes</h6>
                    <span id="teacherQuizCount" class="badge bg-sage rounded-pill">0 Quizzes</span>
                </div>
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-light text-uppercase small">
                            <tr>
                                <th>Quiz Title</th>
                                <th>Quiz Type & Scope</th>
                                <th>Access Code</th>
                                <th>Schedule Window</th>
                                <th>Questions</th>
                                <th>Submissions</th>
                                <th class="text-end">Actions</th>
                            </tr>
                        </thead>
                        <tbody id="teacherQuizTableBody">
                            <!-- Dynamic teacher quiz rows -->
                        </tbody>
                    </table>
                </div>
            </div>

            <!-- Quiz Analytics, Student Submissions & Export CSV -->
            <div id="teacherResultsSection" class="d-none card border-0 shadow-sm rounded-4 p-4 space-y-3">
                <div class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center border-bottom pb-3 gap-2">
                    <div>
                        <h4 id="selectedQuizTitle" class="fw-bold mb-0 text-dark">Quiz Score Analytics</h4>
                        <p id="selectedQuizSub" class="text-muted small mb-0">Access Code: <span class="font-monospace fw-bold text-sage" id="selectedQuizCode"></span></p>
                    </div>
                    <div class="d-flex gap-2 no-print">
                        <button onclick="exportScoresCSV()" class="btn btn-outline-success btn-sm font-semibold">
                            <i class="fa-solid fa-file-csv me-1"></i> Export CSV
                        </button>
                        <button onclick="window.print()" class="btn btn-dark btn-sm">
                            <i class="fa-solid fa-print me-1"></i> Print Report
                        </button>
                        <button onclick="closeTeacherResults()" class="btn btn-outline-secondary btn-sm">
                            Close
                        </button>
                    </div>
                </div>

                <div class="row g-3"><div class="col-md-4">
                        <div class="card bg-sage-light border-0 p-3 rounded-3 border border-sage-subtle">
                            <small class="text-sage fw-bold text-uppercase">Submitted Students</small>
                            <h2 class="fw-bold text-sage mb-0" id="statSubmittedCount">0</h2>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="card bg-warning-subtle border-0 p-3 rounded-3">
                            <small class="text-warning-emphasis fw-bold text-uppercase">Pending Students</small>
                            <h2 class="fw-bold text-warning-emphasis mb-0" id="statPendingCount">0</h2>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="card bg-success-subtle border-0 p-3 rounded-3">
                            <small class="text-success fw-bold text-uppercase">Class Average</small>
                            <h2 class="fw-bold text-success mb-0" id="statAvgScore">0%</h2>
                        </div>
                    </div>
                </div>

                <h6 class="fw-bold mt-4 text-dark">Enrolled Students Submission Status (`submitted` / `pending`)</h6>
                <div class="table-responsive">
                    <table class="table table-bordered align-middle">
                        <thead class="table-light">
                            <tr>
                                <th>Roll No</th>
                                <th>Student Name</th>
                                <th>Status</th>
                                <th>Score</th>
                                <th>Submission Time</th>
                            </tr>
                        </thead>
                        <tbody id="studentResultsTableBody">
                            <!-- Dynamic student scores -->
                        </tbody>
                    </table>
                </div>
            </div>
        </section>