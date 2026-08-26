<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
        <!-- ==================== COMMUNITY GROUP CHAT BOX SECTION ==================== -->
        <section id="view-community-hub" class="d-none fade-in space-y-4">
            <div class="card border-0 shadow-sm rounded-4 p-4 mb-3 bg-white">
                <div class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center gap-3">
                    <div>
                        <h3 class="fw-bold mb-1 text-dark"><i class="fa-solid fa-comments text-sage me-2"></i> Campus Community Group Chat</h3>
                        <p class="text-muted mb-0 small">Open discussion forum for Students, Faculty Teachers, and Administrators.</p>
                    </div>
                    <span class="badge bg-sage-light text-sage px-3 py-2 rounded-pill fw-bold border border-sage-subtle">
                        <i class="fa-solid fa-circle text-success me-1"></i> Live Chat Active
                    </span>
                </div>
            </div>

            <div class="row g-4">
                <!-- Chat Info & Pinned Announcements Sidebar -->
                <div class="col-lg-4">
                    <div class="card border-0 shadow-sm rounded-4 p-4 bg-white mb-4">
                        <h5 class="fw-bold mb-3 text-dark"><i class="fa-solid fa-shield-halved text-sage me-2"></i> Group Chat Info</h5>
                        <p class="text-muted small leading-relaxed mb-3">
                            Welcome to the official University Community Chat! Share questions, study tips, or course inquiries here.
                        </p>
                        
                        <div class="alert alert-warning border-0 rounded-3 small mb-0 space-y-1">
                            <strong class="text-dark d-block"><i class="fa-solid fa-user-shield me-1"></i> Admin Controls Available:</strong>
                            <p class="mb-0 text-secondary" style="font-size:12px;">
                                System Administrators can post official announcements, pin key messages to the header, and delete inappropriate content.
                            </p>
                        </div>
                    </div>

                    <!-- Pinned Header Message Container -->
                    <div class="card border-0 shadow-sm rounded-4 p-3 bg-white">
                        <h6 class="fw-bold mb-2 text-dark d-flex align-items-center">
                            <i class="fa-solid fa-thumbtack text-danger me-2"></i> Pinned Announcement
                        </h6>
                        <div id="pinnedMessageContainer" class="pinned-box p-3 rounded-3 small text-muted">
                            <em>No message pinned at the moment.</em>
                        </div>
                    </div>
                </div>

                <!-- Chat Messages Stream & Input -->
                <div class="col-lg-8">
                    <div class="card border-0 shadow-sm rounded-4 p-3 bg-white">
                        <div class="border-bottom pb-3 mb-3 d-flex justify-content-between align-items-center">
                            <h6 class="fw-bold mb-0 text-dark"><i class="fa-solid fa-users text-sage me-2"></i> Public Discussion Stream</h6>
                            <span class="text-muted small" id="chatMessageCount">3 Messages</span>
                        </div>

                        <!-- Chat Messages List -->
                        <div id="chatMessagesContainer" class="chat-box-container mb-3">
                            <!-- Dynamic Messages rendered via JS -->
                        </div>

                        <!-- Message Input Panel -->
                        <div class="bg-body-tertiary p-3 rounded-4 border">
                            <!-- Admin Switch Option for Official Announcements -->
                            <div id="adminAnnouncementOption" class="d-none mb-2 form-check form-switch"><input class="form-check-input" type="checkbox" id="adminAnnouncementToggle">
                                <label class="form-check-label small fw-bold text-warning-emphasis cursor-pointer" for="adminAnnouncementToggle">
                                    <i class="fa-solid fa-bullhorn me-1"></i> Post as Official System Announcement (Admin Highlight)
                                </label>
                            </div>

                            <form onsubmit="handleSendChatMessage(event)" class="d-flex gap-2">
                                <input type="text" id="chatInputMessage" class="form-control form-control-lg rounded-3 fs-6" placeholder="Type your message here..." required autocomplete="off">
                                <button type="submit" class="btn btn-sage fw-bold px-4 rounded-3 shadow-sm">
                                    <i class="fa-solid fa-paper-plane me-1"></i> Send
                                </button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </section>