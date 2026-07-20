<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>
<%@ page import="ezen.dto.*" %>
<%@ page import="java.util.*" %>
<%
request.setCharacterEncoding("UTF-8");

String uid  = request.getParameter("user_id");     //아이디
String upw  = request.getParameter("user_pw");     //비번
out.print("uid : " + uid);

accDTO dto		= new accDTO();
accVO loginVO	= dto.Login(uid, upw);
if( loginVO != null)
{
	//로그인 성공
	loginVO.PrintInfo();
	session.setAttribute("login", loginVO);
	response.sendRedirect("../index.jsp");
}else
{
	//로그인 실패
	response.sendRedirect("../../index.html");
}
%>