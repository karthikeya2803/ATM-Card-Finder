<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.facebook.User"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Info</title>
<link rel="stylesheet" type="text/css" href="home.css">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
<style>
table {
    margin-top:14%;
    margin-bottom:14%;
	width: 100%;
	border-collapse: collapse;
	background-color: white;
}

th, td {
	padding: 12px 15px;
	border: 1px solid #ddd;
	text-align: left;
}

th {
	background-color: #007BFF;
	color: white;
}

tr:hover {
	background-color: #f1f1f1;
}

</style>
</head>
<body>
  <header>
        <nav style="margin: 0;" class="bg-primary"> 
            <ul>
                <li id="logos" style="margin-right: 70%;">ATM CARD FINDER</li>
                <li class="mains.html" >  <a href="login.html" class="text-decoration-none" style="padding-right: 0;color:white;margin-right:0">Back</a> </li>
                
            </ul>
        </nav>
    </header>
    <% User us=(User)session.getAttribute("user"); %>
    <% if(us!=null) { %>
    <div class="table container-fluid">
    <table border="3" class="container-fluid">
     <thead>
        <tr>
            <th> ATM Card Number </th>
            <th> Name </th>
            <th> Mobile Number </th>
        </tr>
     </thead>
     <tbody> 
        <tr>
            <td><%=us.getAtm() %> </td>
            <td><%=us.getName() %></td>
            <td><%=us.getPhnumber() %></td>
        </tr>
     </tbody>            
    </table>
    </div>
    <% } %>
    
    
    <div class="bg-primary foot">
        <h4 class="p-2 text-light">Connect with us:</h4>
        <div class="connect d-flex justify-content-evenly col-5">
            <img width="5%" height="5%" src="https://upload.wikimedia.org/wikipedia/commons/9/95/Instagram_logo_2022.svg" alt="">
            <img width="5%" height="5%" src="https://img.freepik.com/free-vector/new-2023-twitter-logo-x-icon-design_1017-45418.jpg?semt=ais_hybrid&w=740" alt="">
            <img width="5%" height="5%" src="https://store-images.s-microsoft.com/image/apps.30645.9007199266245907.cb06f1f9-9154-408e-b4ef-d19f2325893b.ac3b465e-4384-42a8-9142-901c0405e1bc" alt="">
            <img width="5%" height="8%" src="https://upload.wikimedia.org/wikipedia/commons/thumb/0/09/YouTube_full-color_icon_%282017%29.svg/512px-YouTube_full-color_icon_%282017%29.svg.png?20240107144800" alt="" >
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
    
</body>
</html>