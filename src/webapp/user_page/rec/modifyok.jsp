<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>
<%@ page import="ezen.dto.*" %>
<%@ page import="java.util.*" %>
<%
request.setCharacterEncoding("UTF-8");
recVO vo = new recVO(request);
vo.setrNo((String)request.getParameter("rNo"));
recDTO dto = new recDTO();
if( dto.Update(vo) != false )
{
	%>
	{
		"result" : "OK",
		"rNo" : <%= vo.getrNo() %>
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