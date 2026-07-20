<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<script src="./js/write.js"></script>
<!-- 폼 시작 ================================================================ -->
<form name="search" method="get" id="search">
	<!-- 상세 검색 ========================================================== -->
	<div class="mBX"  id="W">
		<div id="searchDetail" class="mBXBX bx whbk" style="text-align:left;">
			<!-- 상세 검색 1 ================================================ -->
			<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
				<!-- 업체명 ================================================= -->
				<div class="line">
					<div class="fmKey R06"><b>업체명</b></div>
					<input class="fmValue R15 PL1" id="cName" name="cName" type="text" value="이젠컴퓨터디자인서비스">
				</div>
				<!-- 사업자번호 ============================================= -->
				<div class="line">
					<div class="fmKey R06"><b>사업자번호</b></div>
					<input class="fmValue R15 PL1" id="cID" name="cID" type="text" value="123-12-12345" maxlength="12">
					<a href="javascript:CheckCID('W');"><div class="btn ezen silver">중복검사</div></a>
					<div class="fmValue R15 PL1" id="msg" style="display: none;">&nbsp;</div>
				</div>
				<!-- 업체 주소 ============================================== -->
				<div class="line">
					<div class="fmKey R06"><b>업체 주소</b></div>
					<input class="fmValue R20 PL1" id="cAddr_pre" name="cAddr_pre" type="text" value="전북 전주시 덕진구 백제대로 572">
					<div class="btn ezen silver">주소검색</div><br>
					<div class="fmKey R06"></div>
 					<input class="fmValue R20 PL1" id="cAddr_post" name="cAddr_post" type="text" value="4층">
				</div>
				<!-- 업체 사이트 ============================================ -->
				<div class="line">
					<div class="fmKey R06"><b>업체 사이트</b></div>
					<input class="fmValue R20 PL1" id="cWeb" name="cWeb" type="text" value="https://jj.ezenac.co.kr/">
				</div>
				<div class="RT">
					<a href="./index.jsp"><div class="btn ezen silver">메인으로</div></a>
					<a href="javascript:setDIV('.main', './com/list.jsp?type=C');"><div class="btn ezen silver">목록으로</div></a>
					<a href="javascript:SetClear();"><div class="btn ezen silver">초기화</div></a>
					<a href="javascript:DoSubmit('W');"><div class="btn ezen green">등록하기</div></a>
				</div>
			</div>
		</div>
	</div>
</form>
<!-- 폼 끝 ================================================================== -->