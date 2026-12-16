<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.net.URLEncoder, java.util.Date" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ввод данных</title>
</head>
<body>
<%
    request.setCharacterEncoding("UTF-8");
    String name = request.getParameter("username");
    String color = request.getParameter("color");

    // Если форма отправлена, обрабатываем данные
    if (name != null && !name.trim().isEmpty()) {
        // 1. Сохраняем имя и цвет в Cookie
        Cookie nameCookie = new Cookie("username", URLEncoder.encode(name, "UTF-8"));
        Cookie colorCookie = new Cookie("color", color);
        nameCookie.setMaxAge(3600); // время жизни 1 час
        colorCookie.setMaxAge(3600);
        response.addCookie(nameCookie);
        response.addCookie(colorCookie);

        // 2. Обновляем переменные сессии
        // session — неявный объект JSP, объявлять HttpSession не нужно
        Integer counter = (Integer) session.getAttribute("counter");
        counter = (counter == null) ? 1 : counter + 1;
        session.setAttribute("counter", counter);
        session.setAttribute("lastAccess", new Date());

        // 3. Передаем управление другой JSP-странице
        response.sendRedirect("show.jsp");
        return;
    }
%>
    <h2>Введите данные</h2>
    <form action="index.jsp" method="post">
        Имя пользователя:<br>
        <input type="text" name="username" required><br><br>
        Цвет страницы вывода:<br>
        <select name="color">
            <option value="red">Красный</option>
            <option value="green">Зеленый</option>
            <option value="blue">Синий</option>
        </select><br><br>
        <input type="submit" value="Отправить">
    </form>
</body>
</html>