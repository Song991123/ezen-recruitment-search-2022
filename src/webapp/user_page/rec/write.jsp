<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<script src="./js/write_rec.js"></script>
<!-- 폼 시작 ================================================================ -->
<form name="recruit_form" method="get" id="recruit_form">
	<!-- 상세 검색 ========================================================== -->
	<div class="mBX" id="W">
		<!-- <div id="searchDetail" class="mBXBX bx whbk" style="text-align:left;display: none;"> -->
		<div id="searchDetail" class="mBXBX bx whbk" style="text-align:left;">
			<!-- 상세 검색 1 ================================================ -->
			<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
				<!-- 업체명 ================================================= -->
				<div>
					<div class="fmKey R06"><b>업체명(*)</b></div>
					<input class="fmValue R15 PL1 basic" id="cName" name="cName" type="text" value="이젠IT아카데미">
					<!--<div class="btn ezen silver">검색</div>  -->
					<input type="hidden" name="cNo" id="cNo" value="">
					<a href="javascript:CheckCompany();"><div class="btn ezen green">검색하기</div></a>
					<div class="fmValue R15 PL1" id="msg" style="display: none;">&nbsp;</div>
				</div>
			</div>
			<!-- 상세 검색 2 ================================================ -->
			<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
				<!-- 카테고리 =============================================== -->
				<div class="line">
					<div class="fmKey R06"><b>카테고리</b></div>
					<select class="fmValue R10 PL1 basic"  name="rCate" id="rCate">
						<option value="A" selected>IT / 개발자</option>
						<option value="B">디자이너</option>
						<option value="C">건축 / 설계</option>
						<option value="D">세무 / 회계</option>
					</select>
				</div>
				<!-- 담당자명 =============================================== -->
				<div class="line">
					<div class="fmKey R06"><b>담당자명(*)</b></div>
					<input class="fmValue R10 PL1 basic" id="rMName" name="rMName" type="text" value="전우치">
				</div>
				<!-- 전화번호 =============================================== -->
				<div class="line">
					<div class="fmKey R06"><b>전화번호(*)</b></div>
					<input class="fmValue R10 CM basic" id="rMTel" name="rMTel" type="text" value="010-1234-5678" maxlength="13">
				</div>
				<!-- 이메일 ================================================= -->
				<div class="line">
					<div class="fmKey R06"><b>이메일</b></div>
					<input class="fmValue R15 PL1" id="rMEmail" name="rMEmail" type="text" value="test@email.com"></div>
				<!-- 채용공고명 -->
				<div class="line">
					<div class="fmKey R06"><b>채용공고명(*)</b></div>
					<input class="fmValue R30 PL1 basic" id="rTitle" name="rTitle" type="text" value="파이썬 개발자 모집">
				</div>
				<!-- 담당업무 -->
				<div class="line">
					<div class="fmKey R06"><b>담당업무(*)</b></div>
					<input class="fmValue R30 PL1 basic" id="rWorks" name="rWorks" type="text" value="파이썬 개발">
				</div>
				<div class="line">
					<div class="fmKey R06"><b>경력</b></div>
					<span class="fmKey R05 MD"><input id="rCrr_B" name="rCrr" class="checkbox" type="checkbox" value="B" /><label for="">신입</label></span>
					<span class="fmKey R05 MD"><input id="rCrr_D" name="rCrr" class="checkbox" type="checkbox" value="D" /><label for="">무관</label></span>
					<span class="fmKey R05 MD"><input id="rCrr_C" name="rCrr" class="checkbox" type="checkbox" value="C"/><label for="">경력</label></span>
					<input class="fmValue R03 RT" id="rCrr_Mn" name="rCrrMin" type="number" min="0" max="99" value="0" disabled>년 ~
					<input class="fmValue R03 RT" id="rCrr_Mx" name="rCrrMax"  type="number" min="1" max="99" value="0" disabled>년
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>학력</b>
					</div>
					<span class="fmKey R05 MD"><input id="rEdu_A" name="rEdu" class="checkbox" type="checkbox" value="A" /><label for="">고졸</label></span>
					<span class="fmKey R05 MD"><input id="rEdu_B" name="rEdu" class="checkbox" type="checkbox" value="B" /><label for="">초대졸</label></span>
					<span class="fmKey R05 MD"><input id="rEdu_C" name="rEdu" class="checkbox" type="checkbox" value="C" checked/><label for="">학사</label></span>
					<span class="fmKey R05 MD"><input id="rEdu_D" name="rEdu" class="checkbox" type="checkbox" value="D" checked/><label for="">석사</label></span>
					<span class="fmKey R05 MD"><input id="rEdu_E" name="rEdu" class="checkbox" type="checkbox" value="E" /><label for="">박사</label></span>
					<span class="fmKey R05 MD"><input id="rEdu_F" name="rEdu" class="checkbox" type="checkbox" value="F" /><label for="">무관</label></span>
				</div>
				<div class="line">
					<div class="fmKey R06"><b>고용형태</b></div>	<div class="fmKey R30 MD"><input  name="rEType" id="rEType_A" class="checkbox" type="checkbox" value="A" checked/><label for="">기간의 정함이 없는 근로</label></div><br>
					<!-- <div class="fmKey R06"></div>					<div class="fmKey R30 MD"><input  name="rEType" id="rEType_B" class="checkbox" type="checkbox" value="B" /><label for="">계약기간의 정함이 없는 근로계약(시간(선택)제)</label></div><br>
					<div class="fmKey R06"></div>					<div class="fmKey R30 MD"><input  name="rEType" id="rEType_C" class="checkbox" type="checkbox" value="C" /><label for="">기간의 정함이 있는 근로계약</label></div><br>
					<div class="fmKey R06"></div>					<div class="fmKey R30 MD"><input  name="rEType" id="rEType_D" class="checkbox" type="checkbox" value="D" /><label for="">기간의 정함이 있는 근로계약(시간(선택)제)</label></div><br> -->
					<div class="fmKey R06"></div>					<div class="fmKey R30 MD"><input  name="rEType" id="rEType_B" class="checkbox" type="checkbox" value="B" /><label for="">파견근로</label></div>
				</div>
				<div class="line">
					<div class="fmKey R06"><b>급여(*)</b></div>
					<select class="fmValue R08 CT" name="rPType" id="rPType">
						<option id="rPType_value_A" name="rPType_value" value="A">연봉</option>
						<option id="rPType_value_B" name="rPType_value" value="B" selected>월급</option>
						<option id="rPType_value_C" name="rPType_value" value="C">면접 후 결정</option>
					</select>
					<span class="R20 CM ML1">
						<input id="rPMin" name="rPMin" class="fmValue R04 RT" type="number" min="0" max="9999" value="300"><label for=""> 만원</label> ~
						<input id="rPMax" name="rPMax" class="fmValue R04 RT" type="number" min="1" max="9999" value="500"> 만원
					</span>
					<div class="fmKey R06"></div> 상여금 &nbsp;<input id="rPBonus" name="rPBonus" class="fmValue R04 RT" type="number" min="0" max="9999" value="300"><label for=""> %</label>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>근무형태</b>
					</div>
					<span class="fmKey R05 MD"><input id="rDType_5" name="rDType" class="checkbox" type="radio" value="5" checked/><label for="">주 5일</label></span>
					<span class="fmKey R05 MD"><input id="rDType_6" name="rDType" class="checkbox" type="radio" value="6" /><label for="">주 6일</label></span>
					<span class="fmKey R05 MD"><input id="rDType_4" name="rDType" class="checkbox" type="radio" value="4" /><label for="">주 4일</label></span>
					<span class="fmKey R05 MD"><input id="rDType_3" name="rDType" class="checkbox" type="radio" value="3" /><label for="">주 3일</label></span>
					<span class="fmKey R05 MD"><input id="rDType_2" name="rDType" class="checkbox" type="radio" value="2" /><label for="">주 2일</label></span>
					<span class="fmKey R05 MD"><input id="rDType_1" name="rDType" class="checkbox" type="radio" value="1" /><label for="">주 1일</label></span>
					<span class="fmKey R05 MD"><input id="rDType_7" name="rDType" class="checkbox" type="radio" value="7" /><label for="">주 7일</label></span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>근무시간(*)</b>
					</div>
					<input id="rWSTime" name="rWSTime" class="fmValue R08 RT SBasic" type="time" value="09:00"> ~
					<input id="rWETime" name="rWETime" class="fmValue R08 RT SBasic" type="time" value="18:00">
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>식비제공</b>
					</div>
					<span class="fmKey R05 MD"><input id="rMeal_0" name="rMeal" class="radio" type="radio" value="0" /><label for="">미지급</label></span>
					<span class="fmKey R04 MD"><input id="rMeal_1" name="rMeal" class="radio" type="radio" value="1" checked/><label for="">1식</label></span>
					<span class="fmKey R04 MD"><input id="rMeal_2" name="rMeal" class="radio" type="radio" value="2" /><label for="">2식</label></span>
					<span class="fmKey R04 MD"><input id="rMeal_3" name="rMeal" class="radio" type="radio" value="3" /><label for="">3식</label></span>
					<span class="fmKey R08 MD"><input id="rMeal_4" name="rMeal" class="radio" type="radio" value="4" /><label for="">중식비 지급</label></span>
				</div>

				<div class="line">
					<div class="fmKey R06">
						<b>기타우대사항</b>
					</div>
					<span>
						<span class="fmKey R08 MD"><input id="rEtc_A" name="rEtc" class="checkbox" type="checkbox" value="A" /><label for="">문서작성</label></span>
						<span class="fmKey R08 MD"><input id="rEtc_B" name="rEtc" class="checkbox" type="checkbox" value="B" /><label for="">스프레드시트</label></span>
						<span class="fmKey R08 MD"><input id="rEtc_C" name="rEtc" class="checkbox" type="checkbox" value="C" /><label for="">프레젠테이션</label></span>
						<span class="fmKey R08 MD"><input id="rEtc_D" name="rEtc" class="checkbox" type="checkbox" value="D" checked/><label for="">운전면허</label></span>
						<span class="fmKey R08 MD"><input id="rEtc_E" name="rEtc" class="checkbox" type="checkbox" value="E" checked/><label for="">차량소지</label></span>
						<span class="fmKey R08 MD"><input id="rEtc_F" name="rEtc" class="checkbox" type="checkbox" value="F" /><label for="">고용촉진장려금</label></span>
						<span class="fmKey R08 MD"><input id="rEtc_G" name="rEtc" class="checkbox" type="checkbox" value="G" /><label for="">보훈취업지원</label></span>
						<span class="fmKey R08 MD"><input id="rEtc_H" name="rEtc" class="checkbox" type="checkbox" value="H" /><label for="">회계프로그램</label></span>
					</span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>시작일(*)</b>
					</div>
					<input class="SBasic" type="date" id="rSDate" name="rSDate">
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>마감일(*)</b>
					</div>
					<input class="SBasic" type="date" id="rEDate" name="rEDate">
					<span class="fmKey R04 MD"><input id="rRegular" class="checkbox" name="rRegular" type="checkbox" value="1" /><label for="">상시</label></span>
				</div>
				<div class="line">
					<span><div class="fmKey R06"><b>자격증</b></div><input class="fmValue R15 PL1" id="rLicense" name="rLicense" type="text" value=""><div class="btn ezen silver ML1" onclick="append($(this))">+</div><br></span>
					<span><div class="fmKey R06"></div><input class="fmValue R15 PL1" id="rLicense" name="rLicense" type="text" value="운전면허"><div class="btn ezen silver ML1" onclick='destory($(this))'>-</div><br></span>
					<span><div class="fmKey R06"></div><input class="fmValue R15 PL1" id="rLicense" name="rLicense" type="text" value="정보처리"><div class="btn ezen silver ML1" onclick='destory($(this))'>-</div><br></span>
				</div>
				<div class="line">
					<span><div class="fmKey R06"><b>전공</b></div><input class="fmValue R15 PL1" id="rMajor" type="text" value=""><div class="btn ezen silver ML1" onclick="append($(this))"> + </div><br></span>
					<span><div class="fmKey R06"></div><input class="fmValue R15 PL1" id="rMajor" name="rMajor" type="text" value="컴퓨터"		><div class="btn ezen silver ML1" onclick='destory($(this))'> - </div><br></span>
					<span><div class="fmKey R06"></div><input class="fmValue R15 PL1" id="rMajor" name="rMajor" type="text" value="소프트웨어"	><div class="btn ezen silver ML1" onclick='destory($(this))'> - </div><br></span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>병역</b>
					</div>
					<span class="fmKey R05 MD"><input id="rMil_0" name="rMil" class="checkbox" type="radio" value="0" /><label for="">무관</label></span>
					<span class="fmKey R05 MD"><input id="rMil_1" name="rMil" class="checkbox" type="radio" value="1" checked/><label for="">군필</label></span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>추천</b>
					</div>
					<span class="fmKey R10 MD"><input id="rTeam" name="rTeam" class="checkbox" type="checkbox" value="1" checked/><label for="">취업 지원팀 추천</label></span>
					<span class="fmKey R10 MD"><input id="rTeacher" name="rTeacher" class="checkbox" type="checkbox" value="1" checked/><label for="">관련 수업 강사 추천</label></span>
				</div>
				<div class="RT">
					<a href="./index.jsp"><div class="btn ezen silver">메인으로</div></a>
					<a href="javascript:setDIV('.main', './rec/list.jsp?type=R');"><div class="btn ezen silver">목록으로</div></a>
					<a href="javascript:SetClear();"><div class="btn ezen silver">초기화</div></a>
					<a href="javascript:DoSubmit('W');"><div class="btn ezen green">등록하기</div></a>
				</div>
			</div>
		</div>
	</div>
</form>
<!-- 폼 끝 ================================================================== -->