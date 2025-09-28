<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" import="model.*" import="java.util.List"
	import="java.util.ArrayList"%>
<%
Masu[][] masuMaps = (Masu[][]) session.getAttribute("masuMaps");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style type="text/css">
body{
	
}
img {
	margin: 1px;
	padding: auto;
	width: 30px;
	height: 30px;
}
</style>
<script type="text/javascript">
	function switchImg(imgElement) {
		const MasuX = imgElement.getAttribute("data-X");
		const MasuY = imgElement.getAttribute("data-Y");
		window.location.href='MineServlet?pushX='+MasuX+'&pushY='+MasuY;
	}
</script>
</head>
<body>
<%if (masuMaps==null){%>
<p>MasuMapsがNullです</p>
<%}else { %>
	<%	for (int x = 0; x < masuMaps.length; x++) {
		for (int y = 0; y < masuMaps[x].length; y++) {%>
	<img src=<%=masuMaps[x][y].getImgPath() %> data-X="<%=x%>" data-Y="<%=y%>" alt="#"
		onclick="switchImg(this);">
	<%	}	%>
	<br />
	<%	}	%>
<%} %>
</body>
</html>