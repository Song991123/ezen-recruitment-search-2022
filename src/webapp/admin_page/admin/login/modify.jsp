<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>
<%@ page import="ezen.dto.*" %>
<script src="./js/pwmodify.js"></script>
<%
accVO login = (accVO)session.getAttribute("login");
if( login == null )
{
	response.sendRedirect("../index.html");
}

%>
<div class="mBX CM">
	<div class="mBXBX bx RePw whbk">
		<div class="head-popup">비밀번호 변경</div>
		<form id="changePW" name="changePW" method="post">
<%-- 			<input class="fmValue R10 CM basic" id="user_id" name="user_id" type="text" data-field-name="아이디" placeholder="아이디" value="<%= login.getaID() %>" maxlength=41><br> --%>
			<input class="fmValue R10 CM basic" id="user_pw" name="user_pw" type="password" data-field-name="기존 비밀번호" placeholder="기존 비밀번호" maxlength=32><br>
			<input class="fmValue R10 CM basic" id="new_pw" name="new_pw" type="password" data-field-name="새로운 비밀번호" placeholder="새로운 비밀번호" maxlength=32><br>
			<input class="fmValue R10 CM basic" id="new_pw_Check" name="new_pw_Check" type="password" data-field-name="새로운 비밀번호" placeholder="새로운 비밀번호 확인" maxlength=32><br>
			<a href="javascript:DoChPassword();"><span class="ezen btn green" style="width:145.38px">비밀번호 변경</span></a>
		</form>
	</div>
</div>