<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>

    <title>Checkout</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/checkout.css?v=5">

</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="checkout-page">

    <div class="checkout-container">

        <h1 class="checkout-title">Checkout</h1>

        <form id="checkoutForm"
              action="${pageContext.request.contextPath}/place-order"
              method="post">

            <div class="checkout-grid">

                <div class="checkout-left">

                    <div class="checkout-card">

    <h2>Delivery Address</h2>

    <input type="text"
           name="fullName"
           placeholder="Full Name"
           required>

    <input type="text"
           name="phone"
           placeholder="Phone Number"
           required>

    <input type="text"
           name="alternatePhone"
           placeholder="Alternative Phone Number"
           required>

    <input type="text"
           name="houseNo"
           placeholder="House No / Building Name"
           required>

    <input type="text"
           name="street"
           placeholder="Street / Area / Locality"
           required>

    <input type="text"
           name="landmark"
           placeholder="Landmark"
           required>

    <input type="text"
           name="city"
           placeholder="City"
           required>

    <input type="text"
           name="state"
           placeholder="State"
           required>

    <input type="text"
           name="pincode"
           placeholder="Pincode"
           required>

    <textarea name="deliveryAddress"
              placeholder="Complete Address"
              required></textarea>

    <select name="paymentMethod"
            id="paymentMethod">

        <option value="COD">
            Cash On Delivery
        </option>

        <option value="ONLINE">
            Online Payment
        </option>

    </select>

    <button type="button"
            onclick="openPaymentPopup()"
            class="place-order-btn">

        Place Order

    </button>

</div>




                    </div>

                </div>

            </div>

        </form>

    </div>

</section>

<div id="paymentPopup" class="payment-popup">

    <div class="payment-box">

        <div class="payment-title">

            💳 Select Payment Method

            <span onclick="closePaymentPopup()">×</span>

        </div>

        <div class="payment-option"
             onclick="processPayment()">

            💳

            <div>
                <h3>Credit/Debit Card</h3>
                <p>Visa, Mastercard, Rupay</p>
            </div>

        </div>

        <div class="payment-option"
             onclick="processPayment()">

            📱

            <div>
                <h3>UPI</h3>
                <p>Google Pay, PhonePe, Paytm</p>
            </div>

        </div>

        <div class="payment-option"
             onclick="processPayment()">

            🏦

            <div>
                <h3>Net Banking</h3>
                <p>All major banks</p>
            </div>

        </div>

        <button id="processingBtn"
                class="processing-btn"
                style="display:none;">

            Processing...

        </button>

    </div>

</div>

<script>

    function openPaymentPopup(){

        let payment =
            document.getElementById("paymentMethod").value;

        if(payment === "COD"){

            document.getElementById("checkoutForm")
                    .submit();

        }else{

            document.getElementById("paymentPopup")
                    .style.display = "flex";
        }
    }

    function closePaymentPopup(){

        document.getElementById("paymentPopup")
                .style.display = "none";
    }

    function processPayment(){

        let btn =
            document.getElementById("processingBtn");

        btn.style.display = "block";

        setTimeout(function(){

            document.getElementById("checkoutForm")
                    .submit();

        },1500);
    }

</script>

</body>
</html>