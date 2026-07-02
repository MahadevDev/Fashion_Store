<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Add Product</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/admin-form.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="admin-form-page">

    <div class="admin-form-card">

        <h1>Add Product</h1>

        <form action="${pageContext.request.contextPath}/admin/add-product"
              method="post">

            <!-- PRODUCT NAME -->

            <input type="text"
                   name="name"
                   placeholder="Product Name"
                   required>

            <!-- BRAND -->

            <input type="text"
                   name="brand"
                   placeholder="Brand"
                   required>

            <!-- DESCRIPTION -->

            <textarea name="description"
                      placeholder="Description"
                      required></textarea>

            <!-- PRICE -->

            <input type="number"
                   name="price"
                   placeholder="Price"
                   required>

            <!-- CATEGORY -->

            <input type="number"
                   name="categoryId"
                   placeholder="Category ID"
                   required>

            <!-- IMAGE INPUT -->

            <input type="text"
                   name="imageUrl"
                   id="imageInput"
                   placeholder="Image filename e.g. shirt.jpg"
                   required>

            <!-- IMAGE PREVIEW -->

            <img id="previewImage"
                 src=""
                 alt="Preview"
                 style="width:180px;
                        margin-top:15px;
                        border-radius:12px;
                        display:none;
                        border:1px solid #ddd;">

            <!-- BUTTON -->

            <button type="submit">
                Add Product
            </button>

        </form>

    </div>

</section>

<!-- IMAGE PREVIEW SCRIPT -->

<script>

    const imageInput =
            document.getElementById("imageInput");

    const previewImage =
            document.getElementById("previewImage");

    imageInput.addEventListener("input", function () {

        const imageName = imageInput.value;

        previewImage.src =
            "${pageContext.request.contextPath}/assets/images/" + imageName;

        previewImage.style.display = "block";
    });

</script>

</body>
</html>