```jsp id="l8ut92"
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Processing Payment</title>

    <style>
        body{
            display:flex;
            justify-content:center;
            align-items:center;
            height:100vh;
            font-family:Arial, sans-serif;
            background:#f5f5f5;
            margin:0;
        }

        .box{
            background:white;
            padding:50px;
            border-radius:15px;
            text-align:center;
            box-shadow:0 5px 20px rgba(0,0,0,.15);
        }

        .loader{
            width:60px;
            height:60px;
            border:6px solid #ddd;
            border-top:6px solid #e60023;
            border-radius:50%;
            margin:auto;
            animation:spin 1s linear infinite;
        }

        @keyframes spin{
            100%{
                transform:rotate(360deg);
            }
        }

        h2{
            margin-top:20px;
        }

        p{
            color:#666;
        }
    </style>

    <script>
        setTimeout(function () {
            // Redirect to OrderSuccessServlet (NOT JSP directly)
            window.location.href =
                "<%= request.getContextPath() %>/orderSuccess";
        }, 3000);
    </script>

</head>

<body>

<div class="box">
    <div class="loader"></div>

    <h2>Processing Payment...</h2>

    <p>Please wait while we confirm your order.</p>
</div>

</body>
</html>
```
