<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
        <!-- ==================== PROTECTED ADMIN DASHBOARD ==================== -->
        <section id="view-admin-dashboard" class="d-none space-y-4 fade-in">
            <div class="card border-0 shadow-sm rounded-4 p-4 mb-4 d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center gap-3">
                <div>
                    <h3 class="fw-bold mb-1 text-dark">Admin Control Panel</h3>
                    <p class="text-muted mb-0 small">Manage student and teacher user records, assign department credentials, and dispatch slips.</p>
                </div>
                <div class="d-flex gap-2">
                    <button onclick="openAddTeacherModal()" class="btn btn-outline-sage fw-bold rounded-3 shadow-sm">
                        <i class="fa-solid fa-chalkboard-user me-1"></i> Register Teacher
                    </button>
                    <button onclick="openAddStudentModal()" class="btn btn-sage fw-bold rounded-3 shadow-sm">
                        <i class="fa-solid fa-user-plus me-1"></i> Register Student
                    </button>
                </div>
            </div>

            <!-- Teachers Directory Table -->
            <div class="card border-0 shadow-sm rounded-4 overflow-hidden mb-4">
                <div class="card-header bg-body-tertiary d-flex justify-content-between align-items-center py-3">
                    <h6 class="fw-bold mb-0 text-dark">Registered Faculty Teachers</h6>
                    <span class="badge bg-sage rounded-pill" id="totalTeachersCount">0 Teachers</span>
                </div>
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-light text-uppercase small">
                            <tr>
                                <th>Teacher Name</th>
                                <th>Email Address</th>
                                <th>Assigned Department</th>
                                <th>Assigned Password</th>
                            </tr>
                        </thead>
                        <tbody id="adminTeacherTableBody">
                            <!-- Dynamic teacher rows -->
                        </tbody>
                    </table>
                </div>
            </div>

            <!-- Student Directory Table -->
            <div class="card border-0 shadow-sm rounded-4 overflow-hidden">
                <div class="card-header bg-body-tertiary d-flex justify-content-between align-items-center py-3">
                    <h6 class="fw-bold mb-0 text-dark">Registered Student Accounts</h6>
                    <span class="badge bg-secondary rounded-pill" id="totalStudentsCount">0 Students</span>
                </div>
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-light text-uppercase small">
                            <tr>
                                <th>Roll No</th>
                                <th>Student Name</th>
                                <th>Email Address</th>
                                <th>Academic Scope (Year - Major)</th>
                                <th>Password</th>
                                <th>Status</th>
                                <th class="text-end">Actions</th>
                            </tr>
                        </thead>
                        <tbody id="adminStudentTableBody">
                            <!-- Dynamic student rows -->
                        </tbody>
                    </table>
                </div>
            </div>
        </section>