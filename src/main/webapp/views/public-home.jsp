<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
        <!-- ==================== PUBLIC HOME PAGE (GUEST PRACTICE MODE) ==================== -->
        <section id="view-public-home" class="space-y-5 fade-in">
            <!-- Hero Banner -->
            <div class="hero-card p-5 rounded-4 shadow-sm border border-sage-subtle position-relative overflow-hidden">
                <div class="hero-circle-bg"></div>
                <div class="row align-items-center position-relative z-1">
                    <div class="col-lg-8">
                        <span class="badge bg-sage-light text-sage fw-bold mb-2 px-3 py-1.5 rounded-pill shadow-xs border border-sage-subtle">
                            <i class="fa-solid fa-sparkles me-1"></i> Academic Examination & Learning System
                        </span>
                        <h1 class="fw-extrabold mb-3 display-5 text-dark">Smart Quiz Management System</h1>
                        <p class="lead mb-4 text-secondary fs-6 leading-relaxed">
                            Practice open academic quizzes freely without logging in. Official course examinations are strictly protected with 6-digit access codes, Anti-Cheating guards, and pre-enrolled scope restrictions for students.
                        </p>
                        <a href="#practiceSection" class="btn btn-sage btn-lg font-bold shadow-sm">
                            <i class="fa-solid fa-book-open me-2"></i> Explore Practice Quizzes
                        </a>
                        <button onclick="showCommunityView()" class="btn btn-outline-sage btn-lg font-bold shadow-sm">
                                <i class="fa-solid fa-comments me-2"></i> Join Community Chat
                        </button>
                    </div>
                    <div class="col-lg-4 text-center d-none d-lg-block">
                        <div class="floating-illustration">
                            <i class="fa-solid fa-laptop-code text-sage opacity-75" style="font-size: 8.5rem;"></i>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Public Practice Quizzes List -->
            <div id="practiceSection" class="pt-3">
                <div class="d-flex align-items-center justify-content-between mb-3 border-start border-4 border-sage ps-3">
                    <div>
                        <h4 class="fw-bold mb-0 text-dark">📖 Available Practice Quizzes</h4>
                        <small class="text-muted">Open Practice Quizzes Created by System & Faculty Instructors (Free Unlimited Access)</small>
                    </div>
                    <span class="badge bg-sage-light text-sage rounded-pill px-3 py-1 fw-bold border border-sage-subtle">No Login Required</span>
                </div>

                <!-- Search Bar for Practice Quizzes -->
                <div class="mb-4">
                    <div class="input-group shadow-sm rounded-3">
                        <span class="input-group-text bg-body border-end-0"><i class="fa-solid fa-magnifying-glass text-muted"></i></span>
                        <input type="text" id="practiceSearchInput" onkeyup="filterPracticeQuizzes()" placeholder="Search practice quizzes by title or subject name..." class="form-control border-start-0 py-2">
                    </div>
                </div>

                <div id="practiceQuizContainer" class="row g-4">
                    <!-- Dynamic Practice Quizzes -->
                </div>
            </div>

            <!-- FEATURES SECTION -->
            <div id="featuresSection" class="pt-4 border-top">
                <div class="text-center mb-4">
                    <span class="badge bg-sage-light text-sage fw-bold px-3 py-1 rounded-pill border border-sage-subtle">System Highlights</span>
                    <h3 class="fw-bold mt-2 text-dark">Platform Features</h3>
                    <p class="text-muted small">Designed for security, course enrollment control, and easy analytics.</p>
                </div><div class="row g-4">
                    <div class="col-md-4">
                        <div class="card border-0 shadow-sm rounded-4 p-4 h-100 hover-lift bg-body-tertiary">
                            <div class="icon-box bg-sage-light text-sage rounded-3 p-3 fs-3 mb-3 d-inline-block border border-sage-subtle">
                                <i class="fa-solid fa-shield-cat"></i>
                            </div>
                            <h5 class="fw-bold text-dark">Anti-Cheating Control</h5>
                            <p class="text-secondary small mb-0">Monitors tab switching or window minimization during exams. Automatic termination triggered on multiple violations.</p>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="card border-0 shadow-sm rounded-4 p-4 h-100 hover-lift bg-body-tertiary">
                            <div class="icon-box bg-sage-light text-sage rounded-3 p-3 fs-3 mb-3 d-inline-block border border-sage-subtle">
                                <i class="fa-solid fa-user-graduate"></i>
                            </div>
                            <h5 class="fw-bold text-dark">Pre-Enrolled Scope Guard</h5>
                            <p class="text-secondary small mb-0">Students can only access quizzes relevant to their Year & Major (IST,CE, ECE, PrE, AME) with 6-digit access codes.</p>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="card border-0 shadow-sm rounded-4 p-4 h-100 hover-lift bg-body-tertiary">
                            <div class="icon-box bg-sage-light text-sage rounded-3 p-3 fs-3 mb-3 d-inline-block border border-sage-subtle">
                                <i class="fa-solid fa-comments"></i>
                            </div>
                            <h5 class="fw-bold text-dark">Community Group Chat</h5>
                            <p class="text-secondary small mb-0">Real-time collaboration hub for students, faculty, and admins with official announcements & message pinning.</p>
                        </div>
                    </div>
                </div>
            </div>

            <!-- ABOUT US SECTION -->
            <div id="aboutSection" class="pt-4 border-top">
                <div class="card border-0 shadow-sm rounded-4 p-5 bg-sage-light border-sage-subtle">
                    <div class="row align-items-center g-4">
                        <div class="col-lg-7">
                            <span class="badge bg-white text-sage fw-bold mb-2 px-3 py-1 rounded-pill border border-sage-subtle">About Our Platform</span>
                            <h3 class="fw-bold text-dark mb-3">Empowering Technological Education</h3>
                            <p class="text-secondary leading-relaxed mb-3">
                                Smart Quiz System is built to deliver streamlined academic assessments for technological university departments including IST, CE, ECE, PrE, and AME.
                            </p>
                            <p class="text-secondary leading-relaxed mb-0">
                                With structured pre-enrolled major courses from 1st Year to 6th Year, students can securely undertake official exams or practice freely across open modules.
                            </p>
                        </div>
                        <div class="col-lg-5 text-center">
                            <i class="fa-solid fa-building-columns text-sage opacity-75" style="font-size: 7rem;"></i>
                        </div>
                    </div>
                </div>
            </div>

            <!-- CONTACT US SECTION -->
            <div id="contactSection" class="pt-4 border-top">
                <div class="text-center mb-4">
                    <span class="badge bg-sage-light text-sage fw-bold px-3 py-1 rounded-pill border border-sage-subtle">Get In Touch</span>
                    <h3 class="fw-bold mt-2 text-dark">Contact Us</h3><p class="text-muted small">Have questions or need account support? Send us a message.</p>
                </div>
                <div class="row g-4 justify-content-center">
                    <div class="col-lg-4">
                        <div class="card border-0 shadow-sm rounded-4 p-4 h-100 bg-body-tertiary space-y-3">
                            <div class="d-flex align-items-center gap-3">
                                <i class="fa-solid fa-location-dot text-sage fs-4"></i>
                                <div>
                                    <h6 class="fw-bold mb-0">Location</h6>
                                    <small class="text-muted">Faculty of Information Science & Tech</small>
                                </div>
                            </div>
                            <div class="d-flex align-items-center gap-3">
                                <i class="fa-solid fa-envelope text-sage fs-4"></i>
                                <div>
                                    <h6 class="fw-bold mb-0">Email Support</h6>
                                    <small class="text-muted">support@smartquiz.edu.mm</small>
                                </div>
                            </div>
                            <div class="d-flex align-items-center gap-3">
                                <i class="fa-solid fa-phone text-sage fs-4"></i>
                                <div>
                                    <h6 class="fw-bold mb-0">Phone</h6>
                                    <small class="text-muted">+95 9 123 456 789</small>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-6">
                        <div class="card border-0 shadow-sm rounded-4 p-4 bg-body-tertiary">
                            <form onsubmit="alert('Thank you! Your message has been sent to the system administrator.'); event.preventDefault();">
                                <div class="mb-3">
                                    <label class="form-label small fw-bold">Your Full Name</label>
                                    <input type="text" required placeholder="John Doe" class="form-control">
                                </div>
                                <div class="mb-3">
                                    <label class="form-label small fw-bold">Email Address</label>
                                    <input type="email" required placeholder="name@mail.com" class="form-control">
                                </div>
                                <div class="mb-3">
                                    <label class="form-label small fw-bold">Message</label>
                                    <textarea rows="3" required placeholder="Write your inquiry..." class="form-control"></textarea>
                                </div>
                                <button type="submit" class="btn btn-sage fw-bold w-100">Send Message</button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </section>