<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="bean.Student" %>
<%@include file="../header.html" %>
<%@include file="../header.jsp" %>


<h2>科目新規登録</h2>
<c:choose>
	<c:when test="${param.mode == 'new'}">
		<form action="SubjectList.action" method="post">
			<input type="hidden" name="mode" value="insert">
			科目コード：<input type="text" name="cd"><br>
			科目名：<input type="text" name="name"><br>
			<input type="submit" value="登録">
		</form><br>

		<a href="../auth/SubjectList.action">← 一覧へ戻る</a>

	</c:when>
	<c:when test="${not empty subject}">

<h2>科目変更</h2>

<form action="SubjectList.action" method="post">
<input type="hidden" name="mode" value="update">

科目コード：<input type="text" name="cd" value="${subject.subjectCd}" readonly>

<br>

科目名：
<input type="text"
       name="name"
       value="${subject.subjectName}">

<br>

<input type="submit"
       value="変更完了">

</form>

<br>

<a href="SubjectList.action">
← 一覧へ戻る
</a>

</c:when>

<c:otherwise>

<h2>科目管理</h2>

<a href="SubjectList.action?mode=new">
新規登録
</a>

<br>
<br>

<p>
</p>

<table border="1">

<tr>
<th>科目コード</th>
<th>科目名</th>
<th>変更</th>
<th>削除</th>
</tr>

<c:forEach var="subject" items="${subject}">

<tr>
	<td>${subject.cd}</td>
	<td>${subject.name}</td>

<td>

<form action="SubjectList.action" method="get">

<input type="hidden" name="mode" value="edit">

<input type="hidden" name="cd" value="${subject.cd}">

<input type="submit" value="変更">

</form>

</td>

<td>

<form action="SubjectList.action" method="post">

<input type="hidden" name="mode" value="delete">

<input type="hidden" name="cd" value="${subject.cd}">

<input type="submit" value="削除">

</form>

</td>

</tr>

</c:forEach>

</table>

</c:otherwise>

</c:choose>


<%@include file="../footer.jsp" %>
<%@include file="../footer.html" %>