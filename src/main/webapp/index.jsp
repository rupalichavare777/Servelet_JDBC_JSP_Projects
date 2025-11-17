<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
        <form action="process" method="post">
   Transaction ID: <input type="text" name="txId"><br>
   Amount: <input type="text" name="amount"><br>
   Location: <input type="text" name="location"><br>
   Merchant: <input type="text" name="merchant"><br>
   Time (HH:MM): <input type="text" name="time"><br>
   <button type="submit">Submit</button>
</form>
</body>
</html>