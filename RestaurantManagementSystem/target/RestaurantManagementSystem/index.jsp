
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Our Restaurant</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <nav class="navbar">
        <div class="logo">Food Corner</div>

        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/index.jsp">Home</a>

            <a href="${pageContext.request.contextPath}/food">Menu</a>

            <a href="${pageContext.request.contextPath}/login.jsp">Login</a>

            <a href="${pageContext.request.contextPath}/register.jsp">Register</a>
        </div>
    </nav>

    <section class="hero">
        <h1>Welcome to Our Restaurant</h1>

        <p>Delicious food, fresh ingredients and amazing taste!</p>

        <a href="${pageContext.request.contextPath}/food" class="btn">
            Explore Our Menu
        </a>
    </section>

    <section class="menu-section">
        <h2>Why Choose Us?</h2>

        <p>
            Enjoy delicious meals prepared with fresh ingredients
            and served with love.
        </p>
    </section>

    <footer class="footer">
        <p>© 2026 Food Corner. All Rights Reserved.</p>
    </footer>

</body>
</html>


