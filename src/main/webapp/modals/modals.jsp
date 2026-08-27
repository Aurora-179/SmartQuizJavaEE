<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
    <!-- ==================== MODALS ==================== -->

    <!-- UNIFIED ROLE-BASED LOGIN MODAL (STUDENT: 3 SEPARATE INPUTS) -->
    <div class="modal fade" id="loginModal" tabindex="-1">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content rounded-4 border-0 shadow">
                <div class="modal-header border-0 pb-0">
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body p-4 pt-0">
                    <div class="text-center mb-3">
                        <div class="avatar bg-sage-light text-sage rounded-circle mx-auto mb-2 d-flex align-items-center justify-content-center border border-sage-subtle" style="width:50px; height:50px;">
                            <i class="fa-solid fa-user-lock fs-4"></i>
                        </div>
                        <h4 class="fw-bold text-dark">Sign In to Portal</h4>
                        <p class="text-muted small">Select your role and enter credentials to access your portal</p>
                    </div>

                    <!-- Role Tabs Selector -->
                    <ul class="nav nav-pills nav-fill mb-3 bg-body-tertiary p-1 rounded-3 small fw-bold" id="loginRoleTabs">
                        <li class="nav-item">
                            <button class="nav-link active rounded-3 py-1.5" onclick="setLoginRole('student')">🎓 Student</button>
                        </li>
                        <li class="nav-item">
                            <button class="nav-link rounded-3 py-1.5" onclick="setLoginRole('teacher')">👨‍🏫 Teacher</button>
                        </li>
                        <li class="nav-item">
                            <button class="nav-link rounded-3 py-1.5" onclick="setLoginRole('admin')">🛠️ Admin</button>
                        </li>
                    </ul>

                    <form action="LoginController" method="post" id="loginForm">
                        <input type="hidden" name="role" id="loginRoleType" value="student">
                        
                        <!-- STUDENT LOGIN: 3 SEPARATE INPUTS (ROLL NO, EMAIL, PASSWORD) -->
                        <div id="studentLoginFields" class="space-y-3">
                            <div>
                                <label class="form-label small fw-bold text-sage">1. Roll Number</label>
                                <input type="text" name="rollNo" id="loginRollNo" placeholder="e.g. 3IST-101" class="form-control">
                            </div>
                            <div>
                                <label class="form-label small fw-bold text-sage">2. Email Address</label>
                                <input type="email" name="email" id="loginStudentEmail" placeholder="e.g. john@mail.com" class="form-control">
                            </div>
                            <div>
                                <label class="form-label small fw-bold text-sage">3. Password</label>
                                <input type="password" name="password" id="loginStudentPassword" placeholder="••••••••" class="form-control">
                            </div>
                        </div>

                        <!-- TEACHER & ADMIN LOGIN FIELDS -->
                        <div id="staffLoginFields" class="space-y-3 d-none">
                            <div>
                                <label class="form-label small fw-bold" id="staffEmailLabel">Email Address</label>
                                <input type="email" id="loginStaffEmail" placeholder="e.g. admin@smartquiz.com" class="form-control">
                            </div>
                            <div>
                                <label class="form-label small fw-bold">Password</label>
                                <input type="password" id="loginStaffPassword" placeholder="••••••••" class="form-control">
                            </div>
                        </div><div id="loginError" class="d-none alert alert-danger small p-2 mt-3 mb-0">
                            Invalid account credentials or unauthorized status!
                        </div>
                        
                        <!-- SIGN IN BUTTON WITH SPACING MARGIN -->
                        <button type="submit" class="btn btn-sage w-100 fw-bold py-2.5 shadow-sm mt-4">
                            Sign In
                        </button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <!-- STUDENT REVIEW & RE-PRACTICE QUIZ DETAILS MODAL -->
    <div class="modal fade" id="reviewQuizModal" tabindex="-1">
        <div class="modal-dialog modal-lg modal-dialog-centered">
            <div class="modal-content rounded-4 border-0 shadow">
                <div class="modal-header bg-sage text-white">
                    <h5 class="modal-title fw-bold" id="reviewQuizTitle"><i class="fa-solid fa-file-lines me-2"></i> Quiz Review & Practice Mode</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body p-4 max-h-400 overflow-auto">
                    <div class="alert alert-success d-flex justify-content-between align-items-center mb-4">
                        <div>
                            <strong id="reviewScoreText">Your Score: 3/3 (100%)</strong>
                            <p class="mb-0 text-muted small">Answer key verified by course instructor.</p>
                        </div>
                        <button id="rePracticeBtn" class="btn btn-warning btn-sm fw-bold">
                            <i class="fa-solid fa-rotate-right me-1"></i> Practice Again
                        </button>
                    </div>
                    <div id="reviewQuestionsContainer" class="space-y-3">
                        <!-- Dynamic Review Questions -->
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- ADMIN CREATED STUDENT CREDENTIAL SLIP MODAL (PRINTABLE) -->
    <div class="modal fade" id="studentCredentialSlipModal" tabindex="-1">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content rounded-4 border-0 shadow">
                <div class="modal-header bg-success text-white">
                    <h5 class="modal-title fw-bold"><i class="fa-solid fa-paper-plane me-2"></i> Student Account Dispatch Slip</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body p-4" id="printableStudentSlip">
                    <div class="alert alert-info small mb-3 no-print">
                        <i class="fa-solid fa-envelope-circle-check me-1"></i> Account info sent to <strong id="slipSentEmail"></strong> automatically.
                    </div>

                    <!-- Printable Pass Card -->
                    <div class="border border-2 border-sage rounded-3 p-3 bg-light text-dark">
                        <div class="text-center border-bottom pb-2 mb-3">
                            <h5 class="fw-bold text-sage mb-0">Smart Quiz Portal - Login Pass</h5>
                            <small class="text-muted">Student Official Credential Slip</small>
                        </div>
                        <table class="table table-borderless table-sm mb-0">
                            <tr>
                                <th class="text-muted w-40">1. Roll Number:</th>
                                <td class="fw-bold text-sage font-monospace" id="slipRollNo">CS-104</td>
                            </tr>
                            <tr>
                                <th class="text-muted">Student Name:</th>
                                <td class="fw-bold" id="slipName">John Doe</td>
                            </tr>
                            <tr>
                                <th class="text-muted">2.Email Address:</th>
                                <td id="slipEmail">john@mail.com</td>
                            </tr>
                            <tr>
                                <th class="text-muted">Academic Scope:</th>
                                <td class="fw-bold text-success" id="slipScope">Third Year - IST</td>
                            </tr>
                            <tr>
                                <th class="text-muted">3. Initial Password:</th>
                                <td class="fw-bold text-danger font-monospace" id="slipPass">std12345</td>
                            </tr>
                        </table>
                        <div class="text-center border-top pt-2 mt-3 text-muted border-dashed" style="font-size:11px;">
                            * Note: Please update your password upon your first dashboard sign-in.
                        </div>
                    </div>
                </div>
                <div class="modal-footer border-0">
                    <button onclick="printStudentSlip()" class="btn btn-dark btn-sm">
                        <i class="fa-solid fa-print me-1"></i> Print Slip
                    </button>
                    <button type="button" class="btn btn-secondary btn-sm" data-bs-dismiss="modal">Close</button>
                </div>
            </div>
        </div>
    </div>

    <!-- REGISTER TEACHER MODAL (ADMIN) -->
    <div class="modal fade" id="addTeacherModal" tabindex="-1">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content rounded-4 border-0 shadow">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold">Register New Faculty Teacher</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body p-4">
                    <form action="AdminTeacherController" method="post">
                        <div class="mb-3">
                            <label class="form-label small fw-bold">Teacher Full Name</label>
                            <input type="text" name="name" id="adminTeacherNameInput" required placeholder="Prof. Saw Myat" class="form-control">
                        </div>
                        <div class="mb-3">
                            <label class="form-label small fw-bold">Email Address</label>
                            <input type="email" name="email" id="adminTeacherEmailInput" required placeholder="teacher2@smartquiz.com" class="form-control">
                        </div>
                        <div class="mb-3">
                            <label class="form-label small fw-bold">Assigned Department</label>
                            <select name="department" id="adminTeacherDeptInput" class="form-select">
                                <option value="IST Department">IST Department</option>
                                <option value="CE Department">CE Department</option>
                                <option value="ECE Department">ECE Department</option>
                                <option value="PrE Department">PrE Department</option>
                                <option value="AME Department">AME Department</option>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label class="form-label small fw-bold">Initial Password</label>
                            <input type="text" name="password" id="adminTeacherPassInput" required value="teacher123" class="form-control font-monospace">
                        </div>
                        <button type="submit" class="btn btn-sage w-100 fw-bold mt-3">
                            Create Teacher Account
                        </button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <!-- REGISTER STUDENT MODAL (ADMIN: 3 SEPARATE INPUTS) -->
    <div class="modal fade" id="addStudentModal" tabindex="-1">
        <div class="modal-dialog modal-dialog-centered"><div class="modal-content rounded-4 border-0 shadow">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold">Register New Student Account</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body p-4">
                    <form action="AdminStudentController" method="post" id="adminAddStudentForm">
                        <!-- INPUT 1: ROLL NUMBER -->
                        <div class="mb-3">
                            <label class="form-label small fw-bold text-sage">1. Roll Number</label>
                            <input type="text" name="rollNo" id="adminRollInput" required placeholder="e.g. 3IST-104" class="form-control">
                        </div>
                        <div class="mb-3">
                            <label class="form-label small fw-bold">Student Name</label>
                            <input type="text" name="name" id="adminNameInput" required placeholder="John Smith" class="form-control">
                        </div>
                        <!-- INPUT 2: EMAIL ADDRESS -->
                        <div class="mb-3">
                            <label class="form-label small fw-bold text-sage">2. Student Email Address</label>
                            <input type="email" name="email" id="adminEmailInput" required placeholder="student@mail.com" class="form-control">
                        </div>
                        <div class="row g-2 mb-3">
                            <div class="col-6">
                                <label class="form-label small fw-bold">Academic Year</label>
                                <select name="year" id="adminYearInput" class="form-select">
                                    <option value="First Year">First Year</option>
                                    <option value="Second Year">Second Year</option>
                                    <option value="Third Year" selected>Third Year</option>
                                    <option value="Fourth Year">Fourth Year</option>
                                    <option value="Fifth Year">Fifth Year</option>
                                    <option value="Sixth Year">Sixth Year</option>
                                </select>
                            </div>
                            <div class="col-6">
                                <label class="form-label small fw-bold">Academic Major</label>
                                <select name="major" id="adminMajorInput" class="form-select">
                                    <option value="IST" selected>IST</option>
                                    <option value="CE">CE</option>
                                    <option value="ECE">ECE</option>
                                    <option value="PrE">PrE</option>
                                    <option value="AME">AME</option>
                                </select>
                            </div>
                        </div>
                        <!-- INPUT 3: INITIAL PASSWORD -->
                        <div class="mb-3">
                            <label class="form-label small fw-bold text-sage">3. Initial Password</label>
                            <input type="text" name="password" id="adminPassInput" required value="std12345" class="form-control font-monospace">
                        </div>
                        <button type="submit" class="btn btn-success w-100 fw-bold mt-3">
                            Create Account & Dispatch Slip
                        </button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <!-- CHANGE PASSWORD MODAL -->
    <div class="modal fade" id="changePassModal" tabindex="-1">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content rounded-4 border-0 shadow">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold">Change Account Password</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div><div class="modal-body p-4">
                    <form action="ChangePasswordController" method="post">
                        <div class="mb-3">
                            <label class="form-label small fw-bold">Current Password</label>
                            <input type="password" id="oldPassword" required class="form-control">
                        </div>
                        <div class="mb-3">
                            <label class="form-label small fw-bold">New Password</label>
                            <input type="password" name="newPassword" id="newPassword" required class="form-control">
                        </div>
                        <button type="submit" class="btn btn-success w-100 fw-bold mt-3">
                            Update Password
                        </button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <!-- CREATE & EDIT QUIZ MODAL (TEACHER CAN ALSO CREATE PUBLIC PRACTICE) -->
    <div class="modal fade" id="createQuizModal" tabindex="-1">
        <div class="modal-dialog modal-lg modal-dialog-centered">
            <div class="modal-content rounded-4 border-0 shadow">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold text-sage" id="createQuizModalTitle"><i class="fa-solid fa-plus-circle me-2"></i> Create Quiz Examination</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body p-4">
                    <form action="QuizCreateController" method="post" id="createQuizForm" class="space-y-3">
                        <input type="hidden" name="quizId" id="editingQuizId" value="">
                        
                        <!-- QUIZ TYPE SELECTOR (GRADED EXAM VS PUBLIC PRACTICE) -->
                        <div class="p-3 bg-sage-light rounded-3 border border-sage-subtle mb-3">
                            <label class="form-label small fw-bold text-sage d-block">Select Quiz Category</label>
                            <div class="d-flex gap-4">
                                <div class="form-check">
                                    <input class="form-check-input" type="radio" name="category" id="catExam" value="graded" checked onchange="toggleQuizCategoryFields()">
                                    <label class="form-check-label fw-semibold" for="catExam">Course Examination (6-Digit Code Required)</label>
                                </div>
                                <div class="form-check">
                                    <input class="form-check-input" type="radio" name="category" id="catPublic" value="public" onchange="toggleQuizCategoryFields()">
                                    <label class="form-check-label fw-semibold" for="catPublic">Public Practice Quiz (Open Access on Homepage)</label>
                                </div>
                            </div>
                        </div>

                        <div class="row g-3 mb-3">
                            <div class="col-md-6">
                                <label class="form-label small fw-bold">Quiz Title</label>
                                <input type="text" name="title" id="quizTitleInput" required placeholder="e.g. Midterm DBMS Quiz" class="form-control">
                            </div>
                            <div class="col-md-3 scope-field">
                                <label class="form-label small fw-bold">Target Year</label>
                                <select name="year" id="quizYearInput" class="form-select" onchange="updateQuizSubjectDropdown()">
                                    <option value="First Year">First Year</option>
                                    <option value="Second Year">Second Year</option>
                                    <option value="Third Year" selected>Third Year</option>
                                    <option value="Fourth Year">Fourth Year</option>
                                    <option value="Fifth Year">Fifth Year</option><option value="Sixth Year">Sixth Year</option>
                                </select>
                            </div>
                            <div class="col-md-3 scope-field">
                                <label class="form-label small fw-bold">Target Major</label>
                                <select name="major" id="quizMajorInput" class="form-select" onchange="updateQuizSubjectDropdown()">
                                    <option value="IST" selected>IST</option>
                                    <option value="CE">CE</option>
                                    <option value="ECE">ECE</option>
                                    <option value="PrE">PrE</option>
                                    <option value="AME">AME</option>
                                </select>
                            </div>
                        </div>

                        <div class="mb-3 scope-field">
                            <label class="form-label small fw-bold">Subject (Major Curriculum Courses)</label>
                            <select name="subject" id="quizSubjectInput" class="form-select">
                                <!-- Dynamically filled via JS -->
                            </select>
                        </div>

                        <div class="row g-3 mb-3">
                            <div class="col-md-6 scope-field">
                                <label class="form-label small fw-bold">Start Time Window</label>
                                <input type="datetime-local" name="startTime" id="quizStartInput" class="form-control">
                            </div>
                            <div class="col-md-6 scope-field">
                                <label class="form-label small fw-bold">End Time Window</label>
                                <input type="datetime-local" name="endTime" id="quizEndInput" class="form-control">
                            </div>
                        </div>

                        <div class="row g-3 mb-3">
                            <div class="col-md-6">
                                <label class="form-label small fw-bold">Overall Time Limit (Minutes)</label>
                                <input type="number" name="overallTime" id="quizOverallTimeInput" value="10" min="1" required class="form-control">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small fw-bold">Question Level Limit (Seconds)</label>
                                <input type="number" name="questionTime" id="quizQuestionTimeInput" value="30" min="5" required class="form-control">
                            </div>
                        </div>

                        <!-- Question Builder -->
                        <div class="border-top pt-3">
                            <div class="d-flex justify-content-between align-items-center mb-2">
                                <label class="fw-bold">Questions Builder</label>
                                <button type="button" onclick="addQuestionField()" class="btn btn-outline-sage btn-sm fw-bold">
                                    + Add Question
                                </button>
                            </div>
                            <div id="quizQuestionsBuilder" class="space-y-3 overflow-auto max-h-300">
                                <!-- Dynamic question fields -->
                            </div>
                        </div>

                        <div class="d-flex justify-content-end gap-2 border-top pt-3">
                            <button type="button" class="btn btn-light" data-bs-dismiss="modal">Cancel</button>
                            <button type="submit" class="btn btn-sage fw-bold">Save & Publish Quiz</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>