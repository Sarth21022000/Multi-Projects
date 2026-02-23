<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%!
  int p1=1000;
  int p2=500;
  int p3=10000;
  int p4=5000;
%>

<%
   int i1=Integer.parseInt(request.getParameter("i1"));
   int i2=Integer.parseInt(request.getParameter("i2"));
   int i3=Integer.parseInt(request.getParameter("i3"));
   int i4=Integer.parseInt(request.getParameter("i4"));
   
   int carttotal=calculateTotal(i1,i2,i3,i4);
%>

<%!
     int calculateTotal(int i1, int i2, int i3, int i4){
       int total=(i1*p1)+(i2*p2)+(i3*p3)+(i4*p4);
       return total;
    }
%>

<p>your total cart value: <%=carttotal %></p>

</body>
</html>