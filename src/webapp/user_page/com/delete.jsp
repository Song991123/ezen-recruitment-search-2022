<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>
<%@ page import="ezen.dto.*" %>
<%@ page import="java.util.*" %>
<%
request.setCharacterEncoding("UTF-8");
String cNo = request.getParameter("cNo");
comDTO dto = new comDTO();
if( dto.Delete(cNo) != false )
{
	%>
	{
		"result" : "OK"
<%-- 		"lastNo" : <%= vo.getcNo() %> --%>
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