<%@ page language="java" contentType="text/html; charset=EUC-KR"
    pageEncoding="EUC-KR"%>
<%@ page import="ezen.vo.*" %>
<%@ page import="ezen.dto.*" %>
<%
request.setCharacterEncoding("UTF-8");
String rNo = request.getParameter("rNo");
recDTO dto = new recDTO();
if( dto.Delete(rNo) != false )
{
	%>
	{
		"result" : "OK"
	}
	<%
}else
{
	%>
	{
		"result" : "ERROR"
	}
	<%
};
%>