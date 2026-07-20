<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<span class="sMenu">
	<ul>
		<a href="javascript:setDIV('.main', './rec/list.jsp?type=R&rCFlag=false');"><li class="btn ezen green">진행구인</li></a>
		<a href="javascript:setDIV('.main', './rec/list.jsp?type=R&rCFlag=true');"><li class="btn ezen green">마감구인</li></a>
		<a href="javascript:setDIV('.main', './com/list.jsp?type=C');"><li class="btn ezen silver">업체목록</li></a>
		<a href="javascript:setDIV('.main', './rec/list.jsp?type=R');"><li class="btn ezen silver">구인목록</li></a>
		<a href="javascript:setDIV('.main', './rec/list.jsp?type=R&rCate=A');"><li class="btn ezen green">IT개발자</li></a>
		<a href="javascript:setDIV('.main', './rec/list.jsp?type=R&rCate=B');"><li class="btn ezen green">디자이너</li></a>
		<a href="javascript:setDIV('.main', './rec/list.jsp?type=R&rCate=C');"><li class="btn ezen green">건축설계</li></a>
		<a href="javascript:setDIV('.main', './rec/list.jsp?type=R&rCate=D');"><li class="btn ezen green">회계세무</li></a>
	</ul>
</span>
