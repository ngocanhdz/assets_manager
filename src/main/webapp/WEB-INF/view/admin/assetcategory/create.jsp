<%@page contentType="text/html" pageEncoding="UTF-8" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
            <%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
                <!DOCTYPE html>
                <html lang="en">

                <head>
                    <meta charset="utf-8" />
                    <meta http-equiv="X-UA-Compatible" content="IE=edge" />
                    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
                    <title>Create Asset Category</title>
                    <link href="/css/styles.css" rel="stylesheet" />
                    <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js"
                        crossorigin="anonymous"></script>
                    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
                </head>

                <body class="sb-nav-fixed">
                    <jsp:include page="../layout/header.jsp" />
                    <div id="layoutSidenav">
                        <jsp:include page="../layout/sidebar.jsp" />
                        <div id="layoutSidenav_content">
                            <main>
                                <h1 class="mt-4">Tạo loại tài sản</h1>
                                <ol class="breadcrumb mb-4">
                                    <li class="breadcrumb-item active"><a href="/admin">Dashboard</a></li>
                                    <li class="breadcrumb-item active"><a href="/admin/asset-category">Danh sách loại
                                            tài
                                            sản</a>
                                    </li>
                                    <li class="breadcrumb-item active">Tạo loại hàng hóa</li>
                                </ol>
                                <div class="container mt-5">
                                    <div class="row">
                                        <div class="col-md-6 col-12 mx-auto">
                                            <h3>Tạo loại tài sản</h3>
                                            <hr />
                                            <form:form method="post" action="/admin/asset-category/create"
                                                modelAttribute="newAssetCategory">

                                                <div class="mb-3">
                                                    <label class="form-label">Mã loại tài sản:</label>
                                                    <c:set var="codeHasBindError">
                                                        <form:errors path="code" cssClass="invalid-feedback" />
                                                    </c:set>
                                                    <form:input type="text"
                                                        class="form-control ${not empty codeHasBindError ? 'is-invalid':''}"
                                                        path="code" />
                                                    ${codeHasBindError}
                                                </div>

                                                <div class="mb-3">
                                                    <label class="form-label">Tên loại tài sản:</label>
                                                    <c:set var="nameHasBindError">
                                                        <form:errors path="name" cssClass="invalid-feedback" />
                                                    </c:set>
                                                    <form:input type="text"
                                                        class="form-control ${not empty nameHasBindError ?'is-invalid':''}"
                                                        path="name" />
                                                    ${nameHasBindError}
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Tài sản quản lý theo:</label>
                                                    <c:set var="mangageTypeHasBindError">
                                                        <form:errors path="mangageType" />
                                                    </c:set>
                                                    <div
                                                        class="border rounded p-3 ${not empty mangageTypeHasBindError ? 'border-danger' : ''}">
                                                        <div class="form-check">
                                                            <form:radiobutton path="mangageType" value="true"
                                                                id="stateTrue" class="form-check-input" />
                                                            <label class="form-check-label" for="stateTrue">Số
                                                                lượng</label>
                                                        </div>
                                                        <div class="form-check">
                                                            <form:radiobutton path="mangageType" value="false"
                                                                id="stateFalse" class="form-check-input" />
                                                            <label class="form-check-label" for="stateFalse">Mã thiết
                                                                bị</label>
                                                        </div>
                                                    </div>
                                                    <div class="invalid-feedback d-block">
                                                        ${mangageTypeHasBindError}
                                                    </div>
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Loại tài sản này thuộc nhóm:</label>
                                                    <c:set var="assetGroupHasBindError">
                                                        <form:errors path="assetGroup" />
                                                    </c:set>
                                                    <div
                                                        class="border rounded p-3 ${not empty assetGroupHasBindError ? 'border-danger' : ''}">
                                                        <c:forEach var="assetGroup" items="${assetGroups}">
                                                            <div class="form-check">
                                                                <form:radiobutton path="assetGroup"
                                                                    value="${assetGroup.name}" id="${assetGroup.name}"
                                                                    class="form-check-input" />
                                                                <label class="form-check-label"
                                                                    for="${assetGroup.name}">${assetGroup.name}</label>
                                                            </div>
                                                        </c:forEach>
                                                    </div>
                                                    <div class="invalid-feedback d-block">
                                                        ${assetGroupHasBindError}
                                                    </div>
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Ghi chú:</label>
                                                    <form:textarea rows="4" cols="50" class="form-control"
                                                        path="note" />
                                                </div>
                                                <div class="row">
                                                    <div class="col">
                                                        <button type="submit" class="btn btn-primary">Tạo</button>
                                                    </div>
                                                </div>
                                            </form:form>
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