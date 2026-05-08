<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="bean.Student" %>
<%@include file="../header.html" %>
<%@include file="../header.jsp" %>

<h2>学生管理</h2>
<div>
<a href="../auth/StudentCreate.action">新規登録</a>
</div>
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
	<label >クラス</label>
	<select name="f2">
		<option value="0">--------</option>
		<c:forEach var="num" items="${classnum}">
			<option value="${num}">${num}</option>
		</c:forEach>
	</select>
	
	<label>在学中</label>
	<input type="checkbox" name="f3"/>						
	<button>絞込み</button>
	<div>${errors.get("f1")}</div>
</form>

<c:choose>
	<c:when test="${student.size()>0 }">
		<div>検索結果：${student.size() }件</div>
			<table>
				<tr>
					<th>入学年度</th>
					<th>学生番号</th>
					<th>氏名</th>
					<th>クラス</th>
					<th>在学中</th>
					<th></th>
					<th></th>
				</tr>
				<c:forEach var="student" items="${student}">
					<tr>
						<td>${student.ent_year}</td>
						<td>${student.no}</td>
						<td>${student.name}</td>
						<td>${student.class_num}</td>
						<td>
						<c:choose>
							<c:when test="${student.is_attend}">
								◯
							</c:when>
							<c:otherwise>
								×
							</c:otherwise>
						</c:choose>
						</td>
						<td><a href="StudentUpdate.action?no=${student.no}">変更</a></td>
					</tr>
				</c:forEach>
			</table>
	</c:when>
	<c:otherwise>
		<div>学生情報が存在しませんでした。</div>
	</c:otherwise>
</c:choose>

<%@include file="../footer.jsp" %>
<%@include file="../footer.html" %>



<!--<table>
	<tr>
		<th>入学年度</th>
		<th>学生番号</th>
		<th>氏名</th>
		<th>クラス</th>
		<th>在学中</th>
		<th><th>
	</tr>
<c:forEach var="student" items="${list}">
     <tr>
     	<td>${student.ent_year}</td>
      	<td>${student.no}</td>
        <td>${student.name}</td>
        <td>${student.class_num}</td>
        <td>${student.is_attend ? "〇" : "×"}</td>
        <td><a href="">変更</a></td>
	</tr>
    </c:forEach>-->

<!--  <h2>学生管理</h2>
<div>
<a href="">新規登録</a>
</div>
	<label>入学年度</label>
	<select name="f1">
		<option value="0">--------</option>
		<option value="1">2020</option>
		<option value="2">2021</option>
		<option value="3">2022</option>
		<option value="4">2023</option>
		<option value="5">2024</option>
	</select>
	<label>クラス</label>
	<select name="f2">
		<option value="0">--------</option>
		<option value="101">101</option>
		<option value="102">102</option>
		<option value="201">201</option>
		<option value="202">202</option>		
	</select>
	
	<label>在学中</label>
	<input type="checkbox" name="f3">						
	<button>絞込み</button>
</form>
<c:choose>
	<c:when test="${list.size()>0 }">
		<div>検索結果：${list.size() }件</div>
			<table>
				<tr>
					<th>入学年度</th>
					<th>学生番号</th>
					<th>氏名</th>
					<th>クラス</th>
					<th>在学中</th>
					<th></th>
					<th></th>
				</tr>
				<c:forEach var="student" items="${list}">
					<tr>
						<td>${student.ent_year}</td>
						<td>${student.no}</td>
						<td>${student.name}</td>
						<td>${student.class_num}</td>
						<td>${student.is_attend ? "〇" : "×"}</td>
						
						<td><a href="">変更</a></td>
					</tr>
				</c:forEach>
			</table>
	</c:when>
	<c:otherwise>
		<div>学生情報が存在しませんでした。</div>
	</c:otherwise>
</c:choose> -->

