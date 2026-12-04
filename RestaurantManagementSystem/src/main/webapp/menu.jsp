<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head> 
<meta charset="UTF-8">
<title>Restaurant Food Menu</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #f5f5f5;
    margin: 0;
    padding: 20px;
}

h1 {
    text-align: center;
    color: #333;
}

.food-container {
    display: flex;
    justify-content: center;
    flex-wrap: wrap;
    gap: 25px;
    margin-top: 30px;
}

.food-card {
    background: white;
    width: 260px;
    padding: 15px;
    text-align: center;
    border-radius: 12px;
    box-shadow: 0 3px 10px rgba(0,0,0,0.15);
}

.food-card img {
    width: 100%;
    height: 190px;
    object-fit: cover;
    border-radius: 10px;
}

.price {
    color: #e65c00;
    font-size: 20px;
    font-weight: bold;
}

button {
    background: #ff6600;
    color: white;
    border: none;
    padding: 9px 15px;
    border-radius: 5px;
    cursor: pointer;
    margin: 3px;
}

button:hover {
    background: #cc5200;
}

.cart {
    background: white;
    max-width: 600px;
    margin: 35px auto;
    padding: 20px;
    border-radius: 10px;
    box-shadow: 0 3px 10px rgba(0,0,0,0.1);
}

.cart h2 {
    text-align: center;
}

.cart-item {
    display: flex;
    justify-content: space-between;
    align-items: center;
    gap: 8px;
    margin: 15px 0;
    border-bottom: 1px solid #ddd;
    padding-bottom: 10px;
}

.quantity button {
    padding: 5px 10px;
}

.total {
    text-align: center;
    color: #e65c00;
    font-size: 24px;
    font-weight: bold;
}
</style>
</head>

<body>

<h1>Welcome to Our Food Menu</h1>

<div class="food-container">

    <div class="food-card">
        <img src="${pageContext.request.contextPath}/images/ChickenBriyani.jpg"
             alt="Chicken Biryani">
        <h3>Chicken Biryani</h3>
        <p class="price">₹250</p>
        <button onclick="addToCart(1, 'Chicken Biryani', 250)">
            Add to Cart
        </button>
    </div>

    <div class="food-card">
        <img src="${pageContext.request.contextPath}/images/PannerButterMasala.jpg"
             alt="Paneer Butter Masala">
        <h3>Paneer Butter Masala</h3>
        <p class="price">₹180</p>
        <button onclick="addToCart(2, 'Paneer Butter Masala', 180)">
            Add to Cart
        </button>
    </div>

    <div class="food-card">
        <img src="${pageContext.request.contextPath}/images/VegfriedRice.jpg"
             alt="Veg Fried Rice">
        <h3>Veg Fried Rice</h3>
        <p class="price">₹150</p>
        <button onclick="addToCart(3, 'Veg Fried Rice', 150)">
            Add to Cart
        </button>
    </div>

    <div class="food-card">
        <img src="${pageContext.request.contextPath}/images/ChoclateIcream.jpg"
             alt="Ice Cream">
        <h3>Ice Cream</h3>
        <p class="price">₹80</p>
        <button onclick="addToCart(4, 'Ice Cream', 80)">
            Add to Cart
        </button>
    </div>

    <div class="food-card">
        <img src="${pageContext.request.contextPath}/images/SpringRolls.jpg"
             alt="Spring Rolls">
        <h3>Spring Rolls</h3>
        <p class="price">₹120</p>
        <button onclick="addToCart(5, 'Spring Rolls', 120)">
            Add to Cart
        </button>
    </div>

</div>

<div class="cart">

    <h2>My Shopping Cart</h2>

    <div id="cartItems">
        No items added yet.
    </div>

    <hr>

    <p class="total">
        Total: ₹<span id="total">0</span>
    </p>

    <button onclick="clearCart()">Clear Cart</button>

    <button onclick="goToCheckout()">Proceed to Checkout</button>

</div>

<script>

let cart = JSON.parse(sessionStorage.getItem("cart")) || [];

function addToCart(foodId, name, price) {

    let existingItem = cart.find(function(item) {
        return item.food_id === foodId;
    });

    if (existingItem) {
        existingItem.quantity++;
    } else {
        cart.push({
            food_id: foodId,
            name: name,
            price: price,
            quantity: 1
        });
    }

    displayCart();
}

function increaseQuantity(index) {
    cart[index].quantity++;
    displayCart();
}

function decreaseQuantity(index) {

    cart[index].quantity--;

    if (cart[index].quantity <= 0) {
        cart.splice(index, 1);
    }

    displayCart();
}

function removeItem(index) {
    cart.splice(index, 1);
    displayCart();
}

function clearCart() {
    cart = [];
    displayCart();
}

function displayCart() {

    let cartHTML = "";
    let total = 0;

    cart.forEach(function(item, index) {

        let itemTotal = item.price * item.quantity;
        total += itemTotal;

        cartHTML +=
            '<div class="cart-item">' +
                '<div>' +
                    '<strong>' + item.name + '</strong><br>' +
                    '₹' + item.price + ' x ' + item.quantity +
                    ' = ₹' + itemTotal +
                '</div>' +
                '<div class="quantity">' +
                    '<button onclick="decreaseQuantity(' + index + ')">−</button> ' +
                    item.quantity + ' ' +
                    '<button onclick="increaseQuantity(' + index + ')">+</button>' +
                '</div>' +
                '<button onclick="removeItem(' + index + ')">Remove</button>' +
            '</div>';
    });

    document.getElementById("cartItems").innerHTML =
        cart.length === 0 ? "No items added yet." : cartHTML;

    document.getElementById("total").innerText = total;

    sessionStorage.setItem("cart", JSON.stringify(cart));
}

function goToCheckout() {

    if (cart.length === 0) {
        alert("Please add items to your cart!");
        return;
    }

    window.location.href =
        "${pageContext.request.contextPath}/checkout.jsp";
}

displayCart();

</script>
<p>
    Menu User ID: <%= session.getAttribute("userId") %>
</p>

</body>
</html>