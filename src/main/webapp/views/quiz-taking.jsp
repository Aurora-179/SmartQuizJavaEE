<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
        <!-- ==================== LIVE TIMED QUIZ ENGINE ==================== -->
        <section id="view-quiz-taking" class="d-none space-y-4 max-w-xl mx-auto fade-in">
            <!-- Anti-Cheating Warning Banner -->
            <div id="antiCheatingBanner" class="alert alert-danger d-flex align-items-center gap-2 mb-2 p-2 px-3 small border-0 shadow-sm rounded-3">
                <i class="fa-solid fa-triangle-exclamation fs-5"></i>
                <div>
                    <strong>Anti-Cheating Guard Active:</strong> Switching tabs or windows will trigger a warning. Exceeding 2 warnings will auto-terminate the exam!
                </div>
            </div>

            <!-- Timers Header -->
            <div class="card bg-dark text-white border-0 shadow p-3 rounded-4 sticky-top no-print mb-3">
                <div class="d-flex justify-content-between align-items-center">
                    <div>
                        <h5 id="liveQuizTitle" class="fw-bold text-sage-light mb-0">Quiz Examination</h5>
                        <small id="liveQuizSubject" class="text-muted">Subject / Scope</small>
                    </div>
                    <div class="d-flex gap-4">
                        <div class="text-end">
                            <small class="text-muted text-uppercase d-block">Overall Timer</small>
                            <span id="overallTimerDisplay" class="font-monospace fw-bold fs-5 text-success">10:00</span>
                        </div>
                        <div class="text-end border-start border-secondary ps-3">
                            <small class="text-muted text-uppercase d-block">Question Timer</small>
                            <span id="questionTimerDisplay" class="font-monospace fw-bold fs-5 text-warning">00:30</span>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Active Question Display Card -->
            <div class="card border-0 shadow-sm rounded-4 p-4">
                <div class="d-flex justify-content-between align-items-center mb-4">
                    <span id="questionProgressText" class="badge bg-sage-light text-sage fw-bold border border-sage-subtle">Question 1 of 10</span>
                    <span id="questionTypeBadge" class="badge bg-secondary text-uppercase">MULTIPLE CHOICE</span>
                </div>

                <h5 id="currentQuestionText" class="fw-bold mb-4 text-dark">
                    Question statement loading...
                </h5>

                <div id="answersContainer" class="d-grid gap-2 mb-4">
                    <!-- Dynamic Options -->
                </div>

                <div class="d-flex justify-content-between align-items-center pt-3 border-top">
                    <button id="prevQBtn" onclick="navigateQuestion(-1)" class="btn btn-outline-secondary">
                        <i class="fa-solid fa-arrow-left me-1"></i> Previous
                    </button>
                    <button id="nextQBtn" onclick="navigateQuestion(1)" class="btn btn-sage fw-bold">
                        Next <i class="fa-solid fa-arrow-right ms-1"></i>
                    </button>
                    <button id="submitQuizBtn" onclick="submitActiveQuiz()" class="d-none btn btn-success fw-bold">
                        <i class="fa-solid fa-check-circle me-1"></i> Submit Examination
                    </button>
                </div>
            </div>
        </section>