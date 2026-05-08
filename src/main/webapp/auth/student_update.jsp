<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="bean.Student" %>
<%@include file="../header.html" %>
<%@include file="../header.jsp" %>
    
<h2>学生情報変更</h2>
<form action="StudentUpdateExecute.action" method="get">
	<div>
		<label>入学年度</label><br>
		<input name="ent_year" value="${ent_year}" readonly />
	</div>
	<div>
		<label>学生番号</label><br>
		<input type="text" value="${no}" name="no" readonly />
	</div>
	<div>
		<label>氏名</label><br>
		<input type="text" name="name" value="${name}" required maxlength="30" />
	</div>
	<div>
		<label>クラス</label><br>
		<select name="class_num">
			<c:forEach var="num" items="${class_num_set}">
				<option value="${num}" <c:if test="${num==class_num}">selected</c:if>>${num }</option>
			</c:forEach>
		</select>
	</div>
	<div>
		<label >在学中</label>
		<input type="checkbox" name="is_attend" <c:if test="${is_attend }">checked</c:if> />
	</div>
	<div>
		<input type="submit" name="login" value="変更"/>
	</div>
</form>
<a href="StudentList.action">戻る</a>

<%@include file="../footer.jsp" %>
<%@include file="../footer.html" %>