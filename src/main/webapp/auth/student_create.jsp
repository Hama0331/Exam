<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="bean.Student" %>
<%@include file="../header.html" %>
<%@include file="../header.jsp" %>

<h2>学生登録</h2>
<form action="StudentCreateExecute.action" method="get">
	<div>
		<label>入学年度</label>
		<select name="ent_year">
			<option value="0">--------</option>
			<option value="2024">2024</option>
			<option value="2025">2025</option>
			<option value="2026">2026</option>
			<option value="2027">2027</option>
			<option value="2028">2028</option>
		</select>
	</div>
	<div >${errors.get("1") }</div>
	<div>
		<label>学生番号</label><br>
		<input type="text" name="no" value="${no}" required maxlength="10" placeholder="学生番号を入力してください" />
		</div>
			<div>${errors.get("2")}</div>
			<div>
				<label>氏名</label><br>
				<input type="text" name="name" value="${name}" required maxlength="30" placeholder="氏名を入力してください" />
			</div>
			<div>
				<label>クラス</label>
				<select name="class_num">
					<c:forEach var="num" items="${classnum}">
						<option value="${num}">${num}</option>
					</c:forEach>
				</select>
			</div>
				<div>
					<button name="end">登録して終了</button>
				</div>
</form>
<a href="StudentList.action">戻る</a>

<%@include file="../footer.jsp" %>
<%@include file="../footer.html" %>