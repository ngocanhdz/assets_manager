<%@page contentType="text/html" pageEncoding="UTF-8" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
            <!DOCTYPE html>
            <html lang="en">

            <head>
                <meta charset="utf-8" />
                <meta http-equiv="X-UA-Compatible" content="IE=edge" />
                <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
                <meta name="description" content="Hỏi Dân IT - Dự án laptopshop" />
                <meta name="author" content="Hỏi Dân IT" />
                <title>assetLine</title>
                <link href="/css/styles.css" rel="stylesheet" />
                <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>
            </head>

            <body class="sb-nav-fixed">
                <jsp:include page="../layout/header.jsp" />
                <div id="layoutSidenav">
                    <jsp:include page="../layout/sidebar.jsp" />
                    <div id="layoutSidenav_content">
                        <main>
                            <h1 class="mt-4">Thông tin hàng hóa</h1>
                            <ol class="breadcrumb mb-4">
                                <li class="breadcrumb-item active"><a href="/admin">Dashboard</a></li>
                                <li class="breadcrumb-item active"><a href="/admin/asset-line">Danh sách hàng hóa</a>
                                </li>
                                <li class="breadcrumb-item active">Thông tin chi tiết</li>
                            </ol>
                            <div class="container mt-5">
                                <div class="row">
                                    <div class="col-12 mx-auto">
                                        <div class="d-flex justify-content-between">
                                            <h3>Thông tin chi tiết: ${id} </h3>
                                        </div>
                                        <hr />
                                        <div class="card w-75 border-dark">
                                            <div class="card-header">
                                                ID: ${good.id}
                                            </div>
                                            <ul class="list-group list-group-flush">
                                                <li class="list-group-item">Mã hàng hóa: ${good.code}</li>
                                                <li class="list-group-item">Tên hàng hóa: ${good.name}</li>
                                                <li class="list-group-item">Loại hàng hóa/ dịch vụ: ${good.type ? 'hàng
                                                    hóa' : 'dịch vụ'}</li>

                                                <li class="list-group-item">Nhóm ${good.type ? 'hàng
                                                    hóa' : 'dịch vụ'}: ${good.group}</li>
                                                <li class="list-group-item">Loại tài sản: ${good.assetCategory.name}
                                                </li>
                                                <li class="list-group-item">Dòng tài sản: ${good.assetLine.name}</li>
                                                <li class="list-group-item">Đơn vị tính: ${good.unit.name}</li>

                                                <li class="list-group-item">Trạng thái: ${good.state ? 'Hiệu lực'
                                                    :'Hết hiệu lực'}</li>

                                                <li class="list-group-item">
                                                    <div class="border rounded p-3">Đối tác:
                                                        <c:forEach var="goodPartner" items="${goodPartners}">
                                                            <div>${goodPartner.partner.name}</div>
                                                        </c:forEach>
                                                        <div>
                                                </li>
                                                <li class="list-group-item">Ghi chú: ${good.note}</li>
                                            </ul>

                                        </div>
                                        <a href="/admin/good" class="btn btn-primary mt-3">Quay lại</a>
                                    </div>
                                </div>
                            </div>
                        </main>
                        <jsp:include page="../layout/footer.jsp" />
                    </div>
                </div>
                <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"
                    crossorigin="anonymous"></script>
                <script src="js/scripts.js"></script>
                <script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.8.0/Chart.min.js"
                    crossorigin="anonymous"></script>
                <script src="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/umd/simple-datatables.min.js"
                    crossorigin="anonymous"></script>
            </body>