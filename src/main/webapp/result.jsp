<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
       <h2>Fraud Result:</h2>

<%
   String result = (String) request.getAttribute("fraudType");

   if(result.equals("SAFE")) {
%>
      <h2 style="color:green;">Transaction is SAFE ✔</h2>
<%
   } else {
%>
      <h2 style="color:red;">FRAUD DETECTED 🚨</h2>
      <h3>Rule Violated: <%= result %></h3>
<%
   }
%>
       
</body>
</html>