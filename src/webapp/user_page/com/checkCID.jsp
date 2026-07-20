<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>    
<%@ page import="ezen.dto.*" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Arrays" %>
<%
request.setCharacterEncoding("UTF-8");
comDTO dto = new comDTO();
int cID = dto.OverLap(request);
if( cID == dto.COMID_ERROR ) { %> { "result" : "ERROR" } <% }
else if(cID == dto.COMID_OVERLAP) {%>{"result":"OVERLAP"}<%}
else { %> { "result" : "OK"} <% };
%>
