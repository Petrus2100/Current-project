<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.Date"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Current convert</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
	<ul>
		<li><a href="#home" class="active">Home</a></li>
		<li><a href="about.jsp">About</a></li>
		<li><a href="contact.jsp">Contact</a></li>
	</ul>

	<div class="coin-menu">
		<h2>Current Converter</h2>

		<form action="${pageContext.request.contextPath}/converter" method="GET">
    
    <label for="amount">Amount:</label> 
    <input type="number" id="amount" name="amount" step="0.01" 
           value="<%= request.getAttribute("valorDigitado") != null ? request.getAttribute("valorDigitado") : "" %>" required> 
    <br> <br> 

    <!-- MOEDA DE ORIGEM -->
    <label for="from">From:</label> 
    <select id="from" name="from" required>
        <option value="BRL" <%="BRL".equals(request.getParameter("from")) ? "selected" : ""%>>Brazilian Real (BRL)</option>
        <option value="USD" <%="USD".equals(request.getParameter("from")) ? "selected" : ""%>>US Dollar (USD)</option>
        <option value="EUR" <%="EUR".equals(request.getParameter("from")) ? "selected" : ""%>>Euro (EUR)</option>
        <option value="AUD" <%="AUD".equals(request.getParameter("from")) ? "selected" : ""%>>Australian Dollar (AUD)</option>
        <option value="CAD" <%="CAD".equals(request.getParameter("from")) ? "selected" : ""%>>Canadian Dollar (CAD)</option>
        <option value="CNY" <%="CNY".equals(request.getParameter("from")) ? "selected" : ""%>>Yuan Chinese (CNY)</option>
        <option value="JPY" <%="JPY".equals(request.getParameter("from")) ? "selected" : ""%>>Japanese Yen (JPY)</option>
        <option value="CHF" <%="CHF".equals(request.getParameter("from")) ? "selected" : ""%>>Swiss Franc (CHF)</option>
        <option value="GBP" <%="GBP".equals(request.getParameter("from")) ? "selected" : ""%>>UK Libras (GBP)</option>
    </select> 
    <br> <br> 

    <label for="to">To:</label> 
    <select id="to" name="to" required>
        <option value="BRL" <%="BRL".equals(request.getParameter("to")) ? "selected" : ""%>>Brazilian Real (BRL)</option>
        <option value="USD" <%="USD".equals(request.getParameter("to")) ? "selected" : ""%>>US Dollar (USD)</option>
        <option value="EUR" <%="EUR".equals(request.getParameter("to")) ? "selected" : ""%>>Euro (EUR)</option>
        <option value="AUD" <%="AUD".equals(request.getParameter("to")) ? "selected" : ""%>>Australian Dollar (AUD)</option>
        <option value="CAD" <%="CAD".equals(request.getParameter("to")) ? "selected" : ""%>>Canadian Dollar (CAD)</option>
        <option value="CNY" <%="CNY".equals(request.getParameter("to")) ? "selected" : ""%>>Yuan Chinese (CNY)</option>
        <option value="JPY" <%="JPY".equals(request.getParameter("to")) ? "selected" : ""%>>Japanese Yen (JPY)</option>
        <option value="CHF" <%="CHF".equals(request.getParameter("to")) ? "selected" : ""%>>Swiss Franc (CHF)</option>
        <option value="GBP" <%="GBP".equals(request.getParameter("to")) ? "selected" : ""%>>UK Libras (GBP)</option>
    </select> 
    <br> <br> 

    <input type="submit" value="Convert">
</form>

		<%
		if (request.getAttribute("resultado") != null) {
			double res = (Double) request.getAttribute("resultado");
			String valorOriginal = (String) request.getAttribute("valorDigitado");
		%>
		<div class="resultado-box">
			<h3>Conversion result:</h3>
			<p>
				The converted value <strong><%=valorOriginal%></strong> is: <strong><%=String.format("%.2f", res)%></strong>
			</p>
		</div>
		<%
		}
		%>
	</div>

	<footer>
		<p>&copy; 2026 CurrentConverter. All rights reserved.</p>
	</footer>

</body>
</html>