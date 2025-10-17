<%@page contentType="text/html" pageEncoding="UTF-8" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
            <div id="layoutSidenav_nav">
                <nav class="sb-sidenav accordion navbar-dark" style="background-color: #b32535;" id="sidenavAccordion">
                    <div class="sb-sidenav-menu">
                        <div class="nav">
                            <div class="sb-sidenav-menu-heading" style="color: rgba(255,255,255,.85)">Features</div>
                            <a class="nav-link text-white" href="/admin/dashboard">
                                <div class="sb-nav-link-icon"><i class="fas fa-tachometer-alt text-white"></i></div>
                                Dashboard
                            </a>
                            <a class="nav-link text-white" href="/admin/user">
                                <div class="sb-nav-link-icon"><i class="fas fa-user text-white"></i></div>
                                Người dùng
                            </a>
                            <a class="nav-link text-white" href="/admin/partner">
                                <div class="sb-nav-link-icon"><i class="fas fa-handshake text-white"></i></div>
                                Đối tác
                            </a>
                            <a class="nav-link text-white" href="/admin/asset-group">
                                <div class="sb-nav-link-icon"><i class="fas fa-layer-group text-white"></i></div>
                                Nhóm tài sản
                            </a>
                            <a class="nav-link text-white" href="/admin/asset-category">
                                <div class="sb-nav-link-icon"><i class="fas fa-sitemap text-white"></i></div>
                                Loại tài sản
                            </a>
                            <a class="nav-link text-white" href="/admin/asset-line">
                                <div class="sb-nav-link-icon"><i class="fas fa-cubes text-white"></i></div>
                                Dòng tài sản
                            </a>

                            <a class="nav-link text-white" href="/admin/good">
                                <div class="sb-nav-link-icon"><i class="fas fa-box text-white"></i></div>
                                Hàng hóa
                            </a>
                        </div>
                    </div>
                    <div class="sb-sidenav-footer" style="background-color: #962130; color: rgba(255,255,255,.85)">
                        <div class="small">Logged in as:</div>
                        <span class="fw-semibold">Admin</span>
                    </div>
                </nav>
            </div>