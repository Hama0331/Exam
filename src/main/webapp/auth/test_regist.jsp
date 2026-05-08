<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="bean.Student" %>
<%@include file="../header.html" %>
<%@include file="../header.jsp" %>

<h2>成績管理</h2>

<form method="get">
	<label>入学年度</label>
	<select name="f1">
		<option value="0">--------</option>
		<option value="2020">2020</option>
		<option value="2021">2021</option>
		<option value="2022">2022</option>
		<option value="2023">2023</option>
		<option value="2024">2024</option>
	</select>
	<label>クラス</label>
	<select name="f2">
		<option value="0">--------</option>
		<c:forEach var="num" items="${classnum}">
			<option value="${num}">${num}</option>
		</c:forEach>
	</select>

<%@include file="../footer.jsp" %>
<%@include file="../footer.html" %>