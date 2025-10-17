<%@page contentType="text/html" pageEncoding="UTF-8" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
            <nav class="sb-topnav navbar navbar-expand navbar-dark" style="background-color: #dc3545;">
                <!-- Navbar Brand-->
                <a class="navbar-brand ps-3 fw-bold" href="/admin">Assets Manager</a>
                <!-- Sidebar Toggle-->
                <button class="btn btn-link btn-sm order-1 order-lg-0 me-4 me-lg-0" style="color: rgba(255,255,255,.85)"
                    id="sidebarToggle" href="#!"><i class="fas fa-bars"></i></button> <!-- Navbar Search-->
                <form class="d-none d-md-inline-block form-inline ms-auto me-0 me-md-3 my-2 my-md-0">
                    <div class="d-flex align-items-center">
                        <img src="/images/avatar/${sessionScope.avatar}" class="rounded-circle me-2"
                            style="width: 32px; height: 32px; object-fit: cover;" alt="User Avatar">
                        <span style="color: rgba(255,255,255,.85);" class="fw-semibold">Welcome,
                            ${sessionScope.fullName}</span>
                    </div>
                </form> <!-- Navbar-->
                <ul class="navbar-nav ms-auto ms-md-0 me-3 me-lg-4">
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" style="color: rgba(255,255,255,.85)" id="navbarDropdown"
                            href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                            <i class="fas fa-user fa-fw"></i>
                        </a>
                        <ul class="dropdown-menu dropdown-menu-end shadow" aria-labelledby="navbarDropdown">
                            <li>
                                <div class="dropdown-item d-flex align-items-center">
                                    <img src="/images/avatar/${sessionScope.avatar}" class="rounded-circle me-2"
                                        style="width: 32px; height: 32px; object-fit: cover;" alt="User Avatar">
                                    <div>
                                        <div class="fw-semibold">${sessionScope.fullName}</div>
                                    </div>
                                </div>
                            </li>
                            <li>
                                <hr class="dropdown-divider" />
                            </li>
                            <li><a class="dropdown-item" href="/admin/account">Quản lý tài khoản</a></li>
                            <li>
                                <hr class="dropdown-divider" />
                            </li>
                            <li>
                                <form method="post" action="/logout">
                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
                                    <div class="d-grid"><button type="submit" class="btn btn-danger">Đăng xuất</button>
                                </form>
                            </li>
                        </ul>
                    </li>
                </ul>
            </nav>