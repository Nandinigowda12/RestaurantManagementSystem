
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #f5f5f5;
    margin: 0;
    padding: 20px;
}

.container {
    background: white;
    max-width: 600px;
    margin: 30px auto;
    padding: 25px;
    border-radius: 10px;
    box-shadow: 0 3px 10px rgba(0,0,0,0.15);
}

h1, h2 {
    text-align: center;
    color: #333;
}

input, textarea {
    width: 95%;
    padding: 12px;
    margin: 10px 0;
    border: 1px solid #ccc;
    border-radius: 5px;
}

button {
    background: #ff6600;
    color: white;
    padding: 12px 20px;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    width: 100%;
}

button:hover {
    background: #cc5200;
}

#orderItems {
    margin: 20px 0;
}

.total {
    text-align: center;
    font-size: 23px;
    color: #e65c00;
    font-weight: bold;
}
</style>
</head>

<body>

<div class="container">

    <h1>Checkout</h1>

    <h2>Customer Details</h2>

  <form action="${pageContext.request.contextPath}/placeOrder"
      method="post" id="checkoutForm">

        <input type="text" id="name" name="name"
       placeholder="Enter Your Name" required>

<input type="tel" id="mobile" name="mobile"
       placeholder="Enter Mobile Number"
       pattern="[0-9]{10}" required>

<textarea id="address" name="address"
          placeholder="Enter Delivery Address"
          rows="4" required></textarea>
        <h2>Order Summary</h2>

        <div id="orderItems">
            Loading items...
        </div>

        <p class="total">
            Total: ₹<span id="total">0</span>
        </p>

        <button type="submit">Place Order</button>

    </form>

</div>

<script>


let cart = JSON.parse(sessionStorage.getItem("cart")) || [];

function displayOrder() {
    let html = "";
    let total = 0;

    cart.forEach(function(item) {
        let amount = item.price * item.quantity;
        total += amount;

        html += `
            <p>
                ${item.name} -
                ${item.quantity} x ₹${item.price}
                = ₹${amount}
            </p>
        `;
    });

    document.getElementById("orderItems").innerHTML =
        cart.length === 0 ? "Your cart is empty." : html;

    document.getElementById("total").innerText = total;
}

document.getElementById("checkoutForm").addEventListener("submit",
function(event) {

    if (cart.length === 0) {
        event.preventDefault();
        alert("Please add food items to your cart!");
        return;
    }

    // Send cart details to Java Servlet
    let cartInput = document.createElement("input");
    cartInput.type = "hidden";
    cartInput.name = "cartData";
    cartInput.value = JSON.stringify(cart);

    this.appendChild(cartInput);
});

displayOrder();


</script>
<h1>Checkout</h1>

<p>
    Logged in user ID:
    <%= session.getAttribute("userId") %>
</p>

<h2>Customer Details</h2>

</body>
</html>
