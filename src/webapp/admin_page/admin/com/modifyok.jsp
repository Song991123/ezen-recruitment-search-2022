<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>
<%@ page import="ezen.dto.*" %>
<%@ page import="java.util.*" %>
<%
request.setCharacterEncoding("UTF-8");
comVO vo = new comVO(
	request.getParameter("cNo"),
	request.getParameter("cName"),
	request.getParameter("cID"),
	request.getParameter("cAddr_pre")+":"+
	request.getParameter("cAddr_post"),
	request.getParameter("cWeb")
);
comDTO dto = new comDTO();
if( dto.Update(vo) != false )
{
	%>
	{
		"result" : "OK",
		"cNo"	 : <%= vo.getcNo() %>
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