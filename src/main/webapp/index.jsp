<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" import="model.*" import="java.util.List"
	import="java.util.ArrayList"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style type="text/css">
img {
	margin: 1px;
	padding: auto;
	width: 30px;
	height: 30px;
}
</style>
<script type="text/javascript">
	function switchImg(imgElement) {
		const pushX = imgElement.getAttribute("data-X");
		const pushY = imgElement.getAttribute("data-Y");
		window.location.href = 'MineServlet?pushX=' + pushX + '&pushY=' + pushY;
	}
</script>
</head>
<body>
	<%
	for (int x = 0; x < 16; x++) {
		for (int y = 0; y < 16; y++) {
	%>
	<img src="img/NomalMasu.png" data-X="<%=x%>" data-Y="<%=y%>" alt="#"
		onclick="switchImg(this);">
	<%	}	%>
	<br />
	<%	}	%>

</body>
</html>