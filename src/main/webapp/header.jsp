<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="bean.Teacher" %>
<%Teacher teacher = (Teacher) session.getAttribute("teacher");%>

<h1>得点管理システム</h1>
<% if (teacher != null) { %>
        <span><%= teacher.getName()%>様</span>
        <a href="../auth/Logout.action">ログアウト</a>
<% } %>
