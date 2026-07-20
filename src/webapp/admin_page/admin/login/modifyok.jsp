<%@ page language="java" contentType="text/html; charset=EUC-KR"
    pageEncoding="EUC-KR"%>
<%@ page import="ezen.vo.*" %>
<%@ page import="ezen.dto.*" %>
<%
request.setCharacterEncoding("UTF-8");

accVO login = (accVO)session.getAttribute("login");
if( login == null )
{
	response.sendRedirect("../index.html");
}

login.setaPw((String)request.getParameter("user_pw"));

login.PrintInfo();
accDTO dto = new accDTO();

int Result = dto.PwUpdate(login, (String)request.getParameter("new_pw"));

if( Result == dto.PW_NOT_MATCH)
{
	%>
	{
		"result" : "PW_NOT_MATCH"
	}
	<%
}
else if(Result == dto.PW_ERROR || Result == dto.DB_ERROR)
{
	%>
	{
		"result" : "ERROR"
	}
	<%
}
else if(Result == dto.PW_CHANGE_FAIL)
{
	%>
	{
		"result" : "PW_CHANGE_FAIL"
	}
	<%
}
else if(Result == dto.PW_CHANGE_OK)
{
	%>
	{
		"result" : "OK"
	}
	<%
	session.removeAttribute("login");
}


%>