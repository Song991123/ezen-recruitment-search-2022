<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>    
<%@ page import="ezen.dto.*" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Arrays" %>
<%
request.setCharacterEncoding("UTF-8");
comDTO dto = new comDTO();
int cNo = dto.find(request);
if( cNo == 0 ) { %> { "result" : "ERROR" } <% }
else { %> { "result" : "OK", "cNo" : <%= cNo %> } <% };
%>
