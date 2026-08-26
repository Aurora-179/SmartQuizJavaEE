<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
    <!-- Top Navigation Bar -->
    <nav class="navbar navbar-expand-lg border-bottom sticky-top shadow-sm no-print navbar-custom">
        <div class="container-fluid px-4">
            <!-- Brand Logo -->
            <a class="navbar-brand d-flex align-items-center gap-2 font-bold" href="#" onclick="navigateToHome()">
                <i class="fa-solid fa-graduation-cap fs-3 text-sage pulse-icon"></i>
                <span class="fs-4 fw-bold tracking-tight text-dark">Smart Quiz System</span>
            </a>

            <!-- Navbar Toggler for Mobile -->
            <button class="navbar-toggler border-0" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>

            <!-- Navigation Links -->
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-menu navbar-nav me-auto ms-lg-4 fw-semibold small">
                    <li class="nav-item"><a class="nav-link active" href="#" onclick="navigateToHome()">Home</a></li>
                    <li class="nav-item"><a class="nav-link" href="#practiceSection" onclick="navigateToHome()">Practice Quizzes</a></li>
                    <li class="nav-item"><a class="nav-link" id="nav-community" href="#" onclick="showCommunityView()"><i class="fa-solid fa-comments text-sage me-1"></i> Community Hub</a></li>
                    <li class="nav-item"><a class="nav-link" href="#featuresSection" onclick="navigateToHome()">Features</a></li>
                    <li class="nav-item"><a class="nav-link" href="#aboutSection" onclick="navigateToHome()">About Us</a></li>
                    <li class="nav-item"><a class="nav-link" href="#contactSection" onclick="navigateToHome()">Contact Us</a></li>
                </ul>

                <!-- User Auth status, Theme Toggle & Actions -->
                <div class="d-flex align-items-center gap-3">
                    <!-- Light / Dark Mode Toggle Button -->
                    <button class="btn btn-outline-sage btn-sm fw-bold rounded-pill px-3" onclick="toggleThemeMode()" id="themeToggleBtn">
                        <i class="fa-solid fa-sun me-1"></i> <span id="themeDisplay">Light Mode</span>
                    </button>

                    <!-- Logged In User Badge -->
                    <div id="currentUserBadge" class="d-none badge-user px-3 py-1.5 rounded-pill border small">
                        <i class="fa-solid fa-user-circle text-sage me-1 fs-6"></i>
                        <span id="userNameDisplay" class="fw-bold text-dark">User</span>
                        <span id="userRoleBadge" class="badge bg-sage text-white ms-1">Role</span>
                    </div>

                    <!-- Guest Login Action Button -->
                    <div id="navGuestLinks">
                        <button onclick="showLoginModal()" class="btn btn-sage btn-sm fw-bold shadow-sm">
                            <i class="fa-solid fa-right-to-bracket me-1"></i> Sign In / Portal Access
                        </button>
                    </div>

                    <!-- Logout Button -->
                    <button id="logoutBtn" onclick="handleLogout()" class="d-none btn btn-outline-danger btn-sm shadow-sm fw-bold">
                        <i class="fa-solid fa-right-from-bracket me-1"></i> Logout
                    </button>
                </div>
            </div>
        </div>
    </nav>