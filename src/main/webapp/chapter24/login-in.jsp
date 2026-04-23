<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@include file="../chapter25/menu.jsp" %>    

<form action="Login.action" method="post">
<p>ログイン名<input type="text" name="login"></p>
<p>パスワード<input type="password" name="passwprd"></p>
<p><input type="submit" value="ログイン"></p>
</form>

<%@include file="../footer.html" %>