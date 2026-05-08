<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@include file="../header.html" %>
<%@include file="../header.jsp" %>

<form action="LoginExecute.action" method="post">
<p>ログイン名<input type="text" name="id" required></p>
<p>パスワード<input type="password" name="password" required></p>
<p><input type="submit" value="ログイン"></p>
</form>

<c:if test="${not empty message}">
    <p>${message}</p>
</c:if>

<%@include file="../footer.jsp" %>
<%@include file="../footer.html" %>
