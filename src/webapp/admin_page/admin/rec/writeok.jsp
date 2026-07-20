<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>
<%@ page import="ezen.dto.*" %>
<%@ page import="java.util.*" %>
<%
request.setCharacterEncoding("UTF-8");
searchVO search = new searchVO(request);

recVO vo = new recVO(request);
vo.PrintInfo();
recDTO dto = new recDTO();
if( dto.Insert(vo) != false )
{
	%>
	{
		"result" : "OK",
		"lastNo" : <%= vo.getrNo() %>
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