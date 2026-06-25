<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.tka.model.Product" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Product Details</title>

<style>

body{
    font-family: Arial;
    background: linear-gradient(to right,#4e73df,#1cc88a);
    margin:0;
}

h2{
text-align:center;
margin-top:30px;
color:white;
}

.product-container{
display:flex;
flex-wrap:wrap;
gap:25px;
justify-content:center;
margin-top:30px;
}

.product-card{
width:220px;
background:white;
border-radius:10px;
padding:15px;
text-align:center;
box-shadow:0 4px 10px rgba(0,0,0,0.2);
transition:0.3s;
}

.product-card:hover{
transform:scale(1.05);
}

.product-img{
width:180px;
height:180px;
object-fit:cover;
}

.category{
color:gray;
font-size:14px;
}

.price{
font-weight:bold;
color:#e67e22;
}

.btn{
display:inline-block;
margin-top:10px;
padding:6px 12px;
background:#e74a3b;
color:white;
text-decoration:none;
border-radius:5px;
}

</style>

</head>
<body>

<h2>All Products</h2>

<%
List<Product> list = (List<Product>) request.getAttribute("product");
%>

<div class="product-container">

<%
if(list != null){
for(Product p : list){
%>

<div class="product-card">

<img src="${pageContext.request.contextPath}/images/<%=p.getImagepath()%>" class="product-img">

<h3><%=p.getPname()%></h3>

<p class="category"><%=p.getCategory()%></p>

<p class="price">₹ <%=p.getPrice()%></p>

</div>

<%
}
}
%>

</div>

<br><br>
<center>
<a class="btn" href="/">Back To Home</a>
</center>

</body>
</html>