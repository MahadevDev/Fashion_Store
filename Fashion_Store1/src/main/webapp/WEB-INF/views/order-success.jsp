
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Order Successful</title>

    <style>
        *{
            margin:0;
            padding:0;
            box-sizing:border-box;
            font-family:Arial, sans-serif;
        }

        body{
            display:flex;
            justify-content:center;
            align-items:center;
            min-height:100vh;
            background:linear-gradient(135deg, #f8fafc, #e2e8f0);
            padding:20px;
        }

        .success-card{
            width:420px;
            background:#ffffff;
            border-radius:20px;
            padding:40px;
            text-align:center;
            box-shadow:0 20px 40px rgba(0,0,0,0.08);
            animation:fadeIn 0.6s ease;
        }

        .checkmark-box{
            width:90px;
            height:90px;
            margin:0 auto 20px;
            border-radius:50%;
            background:#22c55e;
            display:flex;
            align-items:center;
            justify-content:center;
            animation:pop 0.5s ease;
        }

        .checkmark{
            color:white;
            font-size:42px;
            font-weight:bold;
        }

        h1{
            font-size:28px;
            color:#111827;
            margin-bottom:12px;
        }

        .message{
            color:#6b7280;
            font-size:16px;
            line-height:1.6;
            margin-bottom:20px;
        }

        .order-box{
            background:#f9fafb;
            border:1px solid #e5e7eb;
            padding:15px;
            border-radius:12px;
            margin-bottom:25px;
        }

        .order-label{
            font-size:14px;
            color:#6b7280;
        }

        .order-id{
            font-size:22px;
            font-weight:bold;
            color:#111827;
            margin-top:8px;
        }

        .btn-group{
            display:flex;
            gap:15px;
            justify-content:center;
            margin-top:20px;
        }

        .btn{
            text-decoration:none;
            padding:12px 22px;
            border-radius:10px;
            font-size:15px;
            font-weight:600;
            transition:0.3s;
        }

        .home-btn{
            background:#111827;
            color:white;
        }

        .home-btn:hover{
            transform:translateY(-2px);
        }

        .orders-btn{
            background:#e60023;
            color:white;
        }

        .orders-btn:hover{
            transform:translateY(-2px);
        }

        @keyframes fadeIn{
            from{
                opacity:0;
                transform:translateY(20px);
            }
            to{
                opacity:1;
                transform:translateY(0);
            }
        }

        @keyframes pop{
            from{
                transform:scale(0);
            }
            to{
                transform:scale(1);
            }
        }
    </style>
</head>

<body>

<div class="success-card">

    <div class="checkmark-box">
        <div class="checkmark">✓</div>
    </div>

    <h1>Order Placed Successfully!</h1>

    <p class="message">
        Thank you for shopping with us.
        Your payment has been confirmed and your order is now being processed.
    </p>

    <div class="order-box">
        <div class="order-label">Order ID</div>
        <div class="order-id">
            #<%= request.getAttribute("orderId") %>
        </div>
    </div>

    <div class="btn-group">
        <a href="<%=request.getContextPath()%>/home" class="btn home-btn">
            Continue Shopping
        </a>

        <a href="<%=request.getContextPath()%>/orders" class="btn orders-btn">
            View Orders
        </a>
    </div>

</div>

</body>
</html>
