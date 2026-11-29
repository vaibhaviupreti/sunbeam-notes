<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<jsp:useBean id="lb" class="com.sunbeam.LoginBean" />
<jsp:setProperty name="lb" property="*" />

 <%
    lb.authenticate();
    if(lb.getUser() != null) {
        session.setAttribute("user", lb.getUser());
        if("voter".equals(lb.getRole()))
            response.sendRedirect("candlist");
        else if("admin".equals(lb.getRole()))
            response.sendRedirect("result");
    } else {
%>
        <h2>Login Failed</h2>
        <a href="index.jsp">Login Again</a>
<%
    }
%>