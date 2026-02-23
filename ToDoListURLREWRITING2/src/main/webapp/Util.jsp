<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="Util.jsp">
Add new Items:<input type="text" name="theItem"/>
<input type="submit" value="submit">

</form>
<br>
<%
List<String> items=(List<String>)session.getAttribute("myToDoList");
if(items ==null){
	items=new ArrayList<String>();
session.setAttribute("myToDoList",items);
}
String theItem=request.getParameter("theItem");
if(theItem !=null){
	items.add(theItem);
}
%>
<hr>
<br><br>
<b>
To Do list Items:
</b>
<ol>
<%
for(String temp:items){
	out.println(temp+"");
}
%>
</ol>
<% 
Integer count=(Integer)session.getAttribute("count");
if(count==null){
	count=0;
}else{
	count=count+1;
}
session.setAttribute("count",count);
out.println("Count"+count);
%>
</body>
</html>