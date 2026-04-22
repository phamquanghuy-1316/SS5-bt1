<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
  <meta charset="UTF-8">
  <title>Trang chủ nhà hàng</title>
</head>
<body>
<h1 th:text="${restaurantName}"></h1>
<p th:text="${welcomeMessage}"></p>
</body>
</html>