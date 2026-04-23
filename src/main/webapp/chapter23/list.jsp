<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<c:forEach var="p" items="${list}">
${p.id}:${p.name}:${p.price}<br>
</c:forEach>

<%@include file="../footer.html" %>