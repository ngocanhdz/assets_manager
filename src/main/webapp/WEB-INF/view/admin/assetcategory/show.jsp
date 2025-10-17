<%@page contentType="text/html" pageEncoding="UTF-8" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
            <%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
                <!DOCTYPE html>
                <html lang="en">

                <head>
                    <meta charset="utf-8" />
                    <meta http-equiv="X-UA-Compatible" content="IE=edge" />
                    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
                    <title>Loại tài sản</title>
                    <link href="/css/styles.css" rel="stylesheet" />
                    <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js"
                        crossorigin="anonymous"></script>
                </head>

                <body class="sb-nav-fixed">
                    <jsp:include page="../layout/header.jsp" />
                    <div id="layoutSidenav">
                        <jsp:include page="../layout/sidebar.jsp" />
                        <div id="layoutSidenav_content">
                            <main>
                                <h1 class="mt-4">Quản lý loại tài sản</h1>
                                <ol class="breadcrumb mb-4">
                                    <li class="breadcrumb-item active"><a href="/admin">Dashboard</a></li>
                                    <li class="breadcrumb-item active">Danh sách loại tài sản</li>
                                </ol>
                                <div class="container mt-5">
                                    <div class="row">
                                        <div class="col-12 mx-auto">
                                            <div class="d-flex justify-content-between">
                                                <h3>Danh sách loại tài sản</h3>
                                                <sec:authorize access="hasRole('ADMIN')">
                                                    <div><a href="/admin/asset-category/export"
                                                            class="btn btn-success me-2">Xuất
                                                            file
                                                            Excel</a>
                                                        <a href="/admin/asset-category/create"
                                                            class="btn btn-primary">Tạo mới
                                                            loại
                                                            tài
                                                            sản</a>
                                                    </div>
                                                </sec:authorize>

                                            </div>
                                            <hr />
                                            <table class="table table-bordered table-hover">
                                                <thead>
                                                    <tr>
                                                        <th scope="col">Mã loại</th>
                                                        <th scope="col">Tên loại</th>
                                                        <th scope="col">Trạng thái</th>
                                                        <th scope="col">Quản lý theo</th>
                                                        <th scope="col">Nhóm</th>


                                                        <th scope="col">Thao tác</th>
                                                    </tr>
                                                </thead>
                                                <style>
                                                    .inactive-row {
                                                        opacity: 0.5;
                                                    }
                                                </style>
                                                <tbody>
                                                    <c:forEach var="assetCategory" items="${assetCategories}">
                                                        <tr
                                                            class="${not assetCategory.assetGroup.state ? 'inactive-row' : ''}">
                                                            <th scope="row">${assetCategory.code}</th>
                                                            <td>${assetCategory.name}</td>
                                                            <td>${assetCategory.state ? 'Hiệu lực' : 'Hết hiệu lực'}
                                                            </td>
                                                            <td>${assetCategory.mangageType ? 'Số lượng' : 'Mã thiết
                                                                bị'}
                                                            </td>
                                                            <td>${assetCategory.assetGroup.name}</td>
                                                            <td>
                                                                <a href="/admin/asset-category/${assetCategory.id}"
                                                                    class="btn btn-success">View</a>
                                                                <sec:authorize access="hasRole('ADMIN')">
                                                                    <a href="/admin/asset-category/update/${assetCategory.id}"
                                                                        class="btn btn-warning mx-2">Update</a>
                                                                    <a href="/admin/asset-category/delete/${assetCategory.id}"
                                                                        class="btn btn-danger">Delete</a>
                                                                </sec:authorize>
                                                            </td>
                                                        </tr>
                                                    </c:forEach>

                                                </tbody>
                                            </table>
                                        </div>
                                    </div>
                                </div>
                            </main>
                            <jsp:include page="../layout/footer.jsp" />
                        </div>
                    </div>
                    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"
                        crossorigin="anonymous"></script>
                    <script src="/js/scripts.js"></script>
                    <script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.8.0/Chart.min.js"
                        crossorigin="anonymous"></script>
                    <script src="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/umd/simple-datatables.min.js"
                        crossorigin="anonymous"></script>
                </body>

                </html>