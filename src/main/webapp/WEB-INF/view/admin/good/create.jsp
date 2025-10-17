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
                    <title>Create Good</title>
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
                                <h1 class="mt-4">Tạo hàng hóa</h1>
                                <ol class="breadcrumb mb-4">
                                    <li class="breadcrumb-item active"><a href="/admin">Dashboard</a></li>
                                    <li class="breadcrumb-item active"><a href="/admin/good">Danh sách hàng hóa</a>
                                    </li>
                                    <li class="breadcrumb-item active">Tạo hàng hóa</li>
                                </ol>
                                <div class="container mt-5">
                                    <div class="row">
                                        <div class="col-md-6 col-12 mx-auto">
                                            <h3>Tạo hàng hóa</h3>
                                            <hr />
                                            <form:form method="post" action="/admin/good/create"
                                                modelAttribute="newGood">

                                                <div class="mb-3">
                                                    <label class="form-label">Mã hàng hóa:</label>
                                                    <c:set var="codeHasBindError">
                                                        <form:errors path="code" cssClass="invalid-feedback" />
                                                    </c:set>
                                                    <form:input type="text"
                                                        class="form-control ${not empty codeHasBindError ? 'is-invalid':''}"
                                                        path="code" />
                                                    ${codeHasBindError}
                                                </div>

                                                <div class="mb-3">
                                                    <label class="form-label">Tên hàng hóa:</label>
                                                    <c:set var="nameHasBindError">
                                                        <form:errors path="name" cssClass="invalid-feedback" />
                                                    </c:set>
                                                    <form:input type="text"
                                                        class="form-control ${not empty nameHasBindError ?'is-invalid':''}"
                                                        path="name" />
                                                    ${nameHasBindError}
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Loại hàng hóa/dịch vụ:</label>
                                                    <div class="form-check">
                                                        <form:radiobutton path="type" value="true" id="typeTrue"
                                                            class="form-check-input" onchange="toggleGroups()" />
                                                        <label class="form-check-label" for="typeTrue">Hàng hóa</label>
                                                    </div>
                                                    <div class="form-check">
                                                        <form:radiobutton path="type" value="false" id="typeFalse"
                                                            class="form-check-input" onchange="toggleGroups()" />
                                                        <label class="form-check-label" for="typeFalse">Dịch vụ</label>
                                                    </div>
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Nhóm:</label>
                                                    <form:select path="group" class="form-select">
                                                        <form:option value="">-- Chọn nhóm --</form:option>
                                                    </form:select>
                                                </div>

                                                <div class="mb-3">

                                                    <script>
                                                        function toggleGroups() {
                                                            const goodGroups = [
                                                                { value: "CNTT", label: "CNTT" },
                                                                { value: "XD tòa nhà/XD CSHT", label: "XD tòa nhà/XD CSHT" }
                                                            ];
                                                            const serviceGroups = [
                                                                { value: "Viễn thông", label: "Viễn thông" },
                                                                { value: "NCSX", label: "NCSX" },
                                                                { value: "Mua sắm TSCĐ", label: "Mua sắm TSCĐ" },
                                                                { value: "Khác", label: "Khác" }
                                                            ];
                                                            const groupSelect = document.getElementById('group');                                                            // Clear existing options
                                                            groupSelect.innerHTML = '<option value="">-- Chọn nhóm --</option>';

                                                            // Get selected type
                                                            const isGood = document.getElementById('typeTrue').checked;

                                                            // Add appropriate options based on type
                                                            const groups = isGood ? goodGroups : serviceGroups;
                                                            groups.forEach(group => {
                                                                const option = document.createElement('option');
                                                                option.value = group.value;
                                                                option.text = group.label;
                                                                groupSelect.appendChild(option);
                                                            });
                                                        }

                                                        // Initialize groups on page load
                                                        document.addEventListener('DOMContentLoaded', toggleGroups);
                                                    </script>

                                                </div>
                                                <div class="mb-3"><label class="form-label">tài sản này thuộc
                                                        loại:</label>
                                                    <c:set var="assetCategoryHasBindError">
                                                        <form:errors path="assetCategory" />
                                                    </c:set>
                                                    <div
                                                        class="border rounded p-3 ${not empty assetCategoryHasBindError ? 'border-danger' : ''}">
                                                        <c:forEach var="assetCategory" items="${assetCategories}">
                                                            <div class="form-check">
                                                                <form:radiobutton path="assetCategory"
                                                                    value="${assetCategory.name}"
                                                                    id="${assetCategory.name}"
                                                                    class="form-check-input" />
                                                                <label class="form-check-label"
                                                                    for="${assetCategory.name}">${assetCategory.name}</label>
                                                            </div>
                                                        </c:forEach>
                                                    </div>
                                                    <div class="invalid-feedback d-block">
                                                        ${assetCategoryHasBindError}
                                                    </div>
                                                </div>
                                                <div class="mb-3"><label class="form-label">tài sản này thuộc
                                                        dòng:</label>
                                                    <c:set var="assetLineHasBindError">
                                                        <form:errors path="assetLine" />
                                                    </c:set>
                                                    <div
                                                        class="border rounded p-3 ${not empty assetLineHasBindError ? 'border-danger' : ''}">
                                                        <c:forEach var="assetLine" items="${assetLines}">
                                                            <div class="form-check">
                                                                <form:radiobutton path="assetLine"
                                                                    value="${assetLine.name}" id="${assetLine.name}"
                                                                    class="form-check-input" />
                                                                <label class="form-check-label"
                                                                    for="${assetLine.name}">${assetLine.name}</label>
                                                            </div>
                                                        </c:forEach>
                                                    </div>
                                                    <div class="invalid-feedback d-block">
                                                        ${assetLineHasBindError}
                                                    </div>
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Đơn vị tính:</label>
                                                    <c:set var="unitHasBindError">
                                                        <form:errors path="unit" cssClass="invalid-feedback" />
                                                    </c:set>
                                                    <form:select path="unit"
                                                        class="form-select ${not empty unitHasBindError ? 'is-invalid':''}">
                                                        <form:option value="">-- Chọn đơn vị tính --</form:option>
                                                        <c:forEach var="unit" items="${units}">
                                                            <form:option value="${unit.name}">${unit.name}</form:option>
                                                        </c:forEach>
                                                    </form:select>
                                                    <div class="invalid-feedback">
                                                        ${unitHasBindError}
                                                    </div>
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Đối tác:</label>
                                                    <c:set var="partnerHasBindError">
                                                        <form:errors path="partner" cssClass="invalid-feedback" />
                                                    </c:set>
                                                    <form:select path="partner" multiple="true"
                                                        class="form-select ${not empty partnerHasBindError ? 'is-invalid':''}"
                                                        style="height: 100px;">
                                                        <c:forEach var="partner" items="${partners}">
                                                            <form:option value="${partner.name}">${partner.name}
                                                            </form:option>
                                                        </c:forEach>
                                                    </form:select>
                                                    <div class="form-text">Giữ phím Ctrl để chọn nhiều đối tác</div>
                                                    <div class="invalid-feedback">
                                                        ${partnerHasBindError}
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