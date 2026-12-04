

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Customer Registration - Food Treasure</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #f5f5f5;
    margin: 0;
    padding: 20px;
}

.container {
    background: white;
    max-width: 450px;
    margin: 40px auto;
    padding: 25px;
    border-radius: 10px;
    box-shadow: 0 3px 10px rgba(0,0,0,0.15);
}

h1 {
    text-align: center;
    color: #333;
}

input {
    width: 95%;
    padding: 12px;
    margin: 10px 0;
    border: 1px solid #ccc;
    border-radius: 5px;
    box-sizing: border-box;
}

button {
    background: #ff6600;
    color: white;
    padding: 12px;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    width: 100%;
    font-size: 16px;
    margin-top: 10px;
}

button:hover {
    background: #cc5200;
}

p {
    text-align: center;
}

a {
    color: #ff6600;
    text-decoration: none;
}
</style>
</head>

<body>

<div class="container">

    <h1>Create Account</h1>

    <% if (request.getParameter("error") != null) { %>
        <p style="color:red;">Registration failed. Please try again.</p>
    <% } %>

    <form action="<%= request.getContextPath() %>/register"
          method="post">

        <input type="text"
               name="name"
               placeholder="Enter Your Name"
               required>

        <input type="email"
               name="email"
               placeholder="Enter Your Email"
               required>

        <input type="password"
               name="password"
               placeholder="Enter Password"
               required>

        <input type="tel"
               name="phone"
               placeholder="Enter Mobile Number"
               pattern="[0-9]{10}"
               maxlength="10"
               required>

        <button type="submit">Register</button>

    </form>

    <p>
        Already have an account?
        <a href="<%= request.getContextPath() %>/login.jsp">Login</a>
    </p>

</div>

</body>
</html>
