<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.net.URLDecoder, java.util.Date" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Результат</title>
</head>
<body>
<%
    // Чтение Cookie
    String name = "не задано";
    String color = "black";
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
        for (Cookie c : cookies) {
            if ("username".equals(c.getName())) {
                name = URLDecoder.decode(c.getValue(), "UTF-8");
            }
            if ("color".equals(c.getName())) {
                color = c.getValue();
            }
        }
    }

    // Чтение переменных сессии (session — неявный объект JSP)
    Integer counter = (Integer) session.getAttribute("counter");
    Date lastAccess = (Date) session.getAttribute("lastAccess");
%>
    <h2 style="color:<%=color%>">Содержимое Cookie и сессии</h2>
    <p style="color:<%=color%>">Имя из Cookie: <b><%=name%></b></p>
    <p style="color:<%=color%>">Цвет из Cookie: <b><%=color%></b></p>
    <p style="color:<%=color%>">Количество обращений (сессия): <b><%=counter%></b></p>
    <p style="color:<%=color%>">Дата последнего обращения (сессия): <b><%=lastAccess%></b></p>
    <a href="index.jsp">Вернуться на главную</a>
</body>
</html>