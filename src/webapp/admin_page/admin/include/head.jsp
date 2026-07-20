<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>
<%
accVO login = (accVO)session.getAttribute("login");
String name = "";
if( login == null )
{
	response.sendRedirect("../index.html");
}else
{
	name = login.getaName();
}
%>
<!-- HEAD START ================================================================= -->
<div class="head CM">
	<!-- 로고 -->
	<span class="logo CM">
		<a href="./index.jsp">
			<img src="./image/logo-new2208.png" style="width: 7rem" />
		</a>
	</span>
	<!-- 타이틀 -->
	<span class="title CM" id="navText"> 채용 알선 검색 시스템 </span>
	<!-- 사용자계정 버튼 자리 -->
	<span style="right: 1rem">
		<!-- 계정 유형 표시 -->
		<!-- <span class="btn rd">
			관리자
		</span> -->
		<!-- 사용자 이름 표시 -->
<!-- 		<a href="https://member.ezenac.co.kr/ezen/member/member_info.asp"> -->
		<a href="javascript:setDIV('.main', './login/modify.jsp');">
			<span class="ezen btn white"> <%= name %> </span>
		</a>
		<!-- 로그아웃 버튼 표시 -->
		<a href="./login/logout.jsp">
			<span class="ezen btn green"> 로그아웃 </span>
		</a>
	</span>
</div>
<!-- HEAD END =================================================================== -->
