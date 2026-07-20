<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!-- 상세 검색 ========================================================== -->
<div class="mBX">
	<div id="searchDetailBtn" style="margin-left: 1.7rem;margin-bottom: 0.4rem;">
		<div class="ezen btn green">상세 검색 &nbsp; +</div>
	</div>
	<div id="searchDetail" class="mBXBX bx whbk" style="text-align:left;display: none;">
	<!-- <div id="searchDetail" class="mBXBX bx whbk" style="text-align:left;"> -->
		<!-- 상세 검색 1 ================================================ -->
		<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
			<!-- 업체명 ================================================= -->
			<div class="line">
				<div class="fmKey R06"><b>업체명</b></div>
				<input class="fmValue R15 PL1" id="" type="text" value="이젠컴퓨터디자인서비스">
				<div class="btn ezen silver">검색</div>
			</div>
			<!-- 사업자번호 ============================================= -->
			<div class="line">
				<div class="fmKey R06"><b>사업자번호</b></div>
				<input class="fmValue R15 PL1" id="" type="text" value="000000000000000">
				<div class="btn ezen silver">검색</div>
			</div>
			<!-- 업체 주소 ============================================== -->
			<div class="line">
				<div class="fmKey R06"><b>업체 주소</b></div>
				<input class="fmValue R20 PL1" id="" type="text" value="전북 전주시 덕진구 백제대로 572 4층">
				<div class="btn ezen silver">검색</div>
			</div>
			<!-- 업체 사이트 ============================================ -->
			<div>
				<div class="fmKey R06"><b>업체 사이트</b></div>
				<input class="fmValue R20 PL1" id="" type="text" value="https://jj.ezenac.co.kr/">
				<div class="btn ezen silver">검색</div>
			</div>
		</div>
		<!-- 상세 검색 2 ================================================ -->
		<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
			<!-- 담당자명 =============================================== -->
			<div class="line">
				<div class="fmKey R06"><b>담당자명</b></div>
				<input class="fmValue R10 PL1" id="" type="text" value="고필곤">
				<div class="btn ezen silver">검색</div>
			</div>
			<!-- 전화번호 =============================================== -->
			<div class="line">
				<div class="fmKey R06"><b>전화번호</b></div>
				<input class="fmValue R03 CM" id="" type="text" value="010">
				<input class="fmValue R04 CM" id="" type="text" value="0000">
				<input class="fmValue R04 CM" id="" type="text" value="0000">
				<div class="btn ezen silver">검색</div>
			</div>
			<!-- 이메일 ================================================= -->
			<div class="line">
				<div class="fmKey R06"><b>이메일</b></div>
				<input class="fmValue R10 PL1" id="" type="text" value="reaver75">
				@
				<input class="fmValue R10 PL1" id="" type="text" value="ezenac.co.kr">
				<div class="btn ezen silver">직접입력</div> <div class="btn ezen silver">검색</div>
			</div>
			<!-- 채용공고명 -->
			<div class="line">
				<div class="fmKey R06"><b>채용공고명</b></div>
				<input class="fmValue R30 PL1" id="" type="text" value="『데이터사이언스 전문가 양성사업』근로자 모집 공고">
				<div class="btn ezen silver">검색</div>
			</div>
			<!-- 담당업무 -->
			<div>
				<div class="fmKey R06"><b>담당업무</b></div>
				<input class="fmValue R30 PL1" id="" type="text" value="빅데이터 플랫폼 개발·분석 및 데이터 마케터 업무">
				<div class="btn ezen silver">검색</div>
			</div>
		</div>
		<!-- 상세 검색 3 ================================================ -->
		<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
			<div class="line">
				<div class="fmKey R06">
					<b>경력</b>
				</div>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="A" /><label for="">전체</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="B" /><label for="">신입</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="D" /><label for="">무관</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="C" checked/><label for="">경력</label></span>
				<span class="R15 MD">
					<input class="fmValue R03 RT" type="number" min="0" max="99" value="1">년 ~
					<input class="fmValue R03 RT" type="number" min="1" max="99" value="10">년
				</span>
			</div>
			<div class="line">
				<div class="fmKey R06">
					<b>학력</b>
				</div>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="" /><label for="">전체</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="A" /><label for="">고졸</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="B" /><label for="">초대졸</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="C" checked/><label for="">학사</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="D" checked/><label for="">석사</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="E" /><label for="">박사</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="F" checked/><label for="">무관</label></span>
			</div>
			<div class="line">
				<div class="fmKey R06"><b>고용형태</b></div>
				<div class="fmKey R30 MD"><input id="" class="checkbox" type="checkbox" value="A" checked/><label for="">기간의 정함이 없는 근로</label></div><br>
				<div class="fmKey R06"></div>
				<div class="fmKey R30 MD"><input id="" class="checkbox" type="checkbox" value="B" /><label for="">계약기간의 정함이 없는 근로계약(시간(선택)제)</label></div><br>
				<div class="fmKey R06"></div>
				<div class="fmKey R30 MD"><input id="" class="checkbox" type="checkbox" value="C" s/><label for="">기간의 정함이 있는 근로계약</label></div><br>
				<div class="fmKey R06"></div>
				<div class="fmKey R30 MD"><input id="" class="checkbox" type="checkbox" value="D" checked/><label for="">기간의 정함이 있는 근로계약(시간(선택)제)</label></div><br>
				<div class="fmKey R06"></div>
				<div class="fmKey R30 MD"><input id="" class="checkbox" type="checkbox" value="E" checked/><label for="">파견근로</label></div>
			</div>
			<div class="line">
				<div class="fmKey R06"><b>급여</b></div>
				<select class="fmValue R05 CT" name="">
					<option value="A">연봉</option>
					<option value="B" selected>월급</option>
					<option value="C">주급</option>
					<option value="D">일급</option>
					<option value="E">시급</option>
				</select>
				<span class="R20 CM ML1">
					<input class="fmValue R04 RT" type="number" min="0" max="9999" value="250"><label for=""> 만원</label> ~
					<input class="fmValue R04 RT" type="number" min="1" max="9999" value="1000"> 만원
				</span>
				<span class="fmKey R08 MD ML1">
					<input id="" class="checkbox" type="checkbox" value="F" checked/><label for="">면접 후 결정</label>
				</span>
			</div>
			<div class="line">
				<div class="fmKey R06">
					<b>근무형태</b>
				</div>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="5" checked/><label for="">주 5일</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="6" /><label for="">주 6일</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="4" checked/><label for="">주 4일</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="3" /><label for="">주 3일</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="2" /><label for="">주 2일</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="1" /><label for="">주 1일</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="7" /><label for="">주 7일</label></span>
			</div>
			<div class="line">
				<div class="fmKey R06">
					<b>식비제공</b>
				</div>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="0" /><label for="">미지급</label></span>
				<span class="fmKey R04 MD"><input id="" class="checkbox" type="checkbox" value="1" checked/><label for="">1식</label></span>
				<span class="fmKey R04 MD"><input id="" class="checkbox" type="checkbox" value="2" /><label for="">2식</label></span>
				<span class="fmKey R04 MD"><input id="" class="checkbox" type="checkbox" value="3" /><label for="">3식</label></span>
				<span class="fmKey R08 MD"><input id="" class="checkbox" type="checkbox" value="4" checked/><label for="">중식비 지급</label></span>
			</div>

			<div class="line">
				<div class="fmKey R06">
					<b>기타우대사항</b>
				</div>
				<span>
					<span class="fmKey R08 MD">
						<input id="" class="checkbox" type="checkbox" value="A" />
						<label for="">문서작성</label>
					</span>
					<span class="fmKey R08 MD">
						<input id="" class="checkbox" type="checkbox" value="B" />
						<label for="">스프레드시트</label>
					</span>
					<span class="fmKey R08 MD">
						<input id="" class="checkbox" type="checkbox" value="C" />
						<label for="">프레젠테이션</label>
					</span>
					<span class="fmKey R08 MD">
						<input id="" class="checkbox" type="checkbox" value="D" />
						<label for="">운전면허</label>
					</span>
					<span class="fmKey R08 MD">
						<input id="" class="checkbox" type="checkbox" value="E" />
						<label for="">차량소지</label>
					</span>
					<span class="fmKey R08 MD">
						<input id="" class="checkbox" type="checkbox" value="F" />
						<label for="">고용촉진장려금</label>
					</span>
					<span class="fmKey R08 MD">
						<input id="" class="checkbox" type="checkbox" value="G" />
						<label for="">보훈취업지원</label>
					</span>
					<span class="fmKey R08 MD">
						<input id="" class="checkbox" type="checkbox" value="H" />
						<label for="">회계프로그램</label>
					</span>
				</span>
			</div>
			<div class="line">
				<div class="fmKey R06">
					<b>마감일</b>
				</div>
				<input type="date" name=""> ~ <input type="date" name=""><br>
				<div class="fmKey R06"></div>
				<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">전체</label></span>
				<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">오늘</label></span>
				<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">내일</label></span>
				<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">3일</label></span>
				<span class="fmKey R06 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">1주 이내</label></span>
				<span class="fmKey R06 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">2주 이내</label></span>
				<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">한달</label></span>
				<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">상시</label></span>
			</div>
			<div class="line">
				<div class="fmKey R06">
					<b>등록일</b>
				</div>
				<input type="date" name=""> ~ <input type="date" name=""><br>
				<div class="fmKey R06"></div>
				<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">전체</label></span>
				<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">오늘</label></span>
				<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">3일</label></span>
				<span class="fmKey R06 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">1주 이내</label></span>
				<span class="fmKey R06 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">2주 이내</label></span>
				<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">한달</label></span>
			</div>
			<div class="line">
				<div class="fmKey R06"><b>자격증</b></div>
				<input class="fmValue R15 PL1" id="" type="text" value="">
				<div class="btn ezen silver">+</div>
				<br>
				<div class="fmKey R06"></div>
				<input class="fmValue R15 PL1" id="" type="text" value="정보처리 산업기사">
				<div class="btn ezen silver">-</div>
				<br>
				<div class="fmKey R06"></div>
				<input class="fmValue R15 PL1" id="" type="text" value="정보처리 기사">
				<div class="btn ezen silver">-</div>
			</div>
			<div class="line">
				<div class="fmKey R06"><b>전공</b></div>
				<input class="fmValue R15 PL1" id="" type="text" value="">
				<div class="btn ezen silver">+</div>
				<br>
				<div class="fmKey R06"></div>
				<input class="fmValue R15 PL1" id="" type="text" value="소프트웨어공학">
				<div class="btn ezen silver">-</div>
			</div>
			<div class="line">
				<div class="fmKey R06">
					<b>병역</b>
				</div>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="A" checked/><label for="">무관</label></span>
				<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="B" /><label for="">군필</label></span>
			</div>
			<div class="line">
				<div class="fmKey R06">
					<b>추천</b>
				</div>
				<span class="fmKey R10 MD"><input id="" class="checkbox" type="checkbox" value="A" /><label for="">취업 지원팀 추천</label></span>
				<span class="fmKey R10 MD"><input id="" class="checkbox" type="checkbox" value="B" checked/><label for="">관련 수업 강사 추천</label></span>
			</div>
			<div class="RT">
				<a href="#"><div class="btn ezen silver">초기화</div></a>
				<a href="./rec/list.html"><div class="btn ezen green">검색하기</div></a>
			</div>
		</div>
	</div>
</div>