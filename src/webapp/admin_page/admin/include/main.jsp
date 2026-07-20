<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<script>
	$(function(){
		$("#searchKeyBX").focus();
		$("#searchDetailBtn").click(function(){
			$("#searchDetail").toggle();
		});
	});
</script>
<!-- 알람 아이콘 출력 부분 -->
<div class="mBX CM">
	<div class="mBXBX bx" style="text-align:left;">
		<!-- 알람 아이콘<br> -->
		<div class="CM">
			<div class="bx wh">
				<span class="bx CM iconX bl">등&nbsp;&nbsp;록<br>190건</span>&nbsp;&nbsp;
				<span class="bx CM iconX grn">진&nbsp;&nbsp;행<br>70건</span>&nbsp;&nbsp;
				<span class="bx CM iconX rd">임&nbsp;&nbsp;박<br>10건</span>&nbsp;&nbsp;
				<span class="bx CM iconX yl">마&nbsp;&nbsp;감<br>110건</span>
			</div>
		</div>
	</div>
</div>
<!-- 폼 시작 ================================================================ -->
<form name="search" method="get">
	<!-- 키워드 검색 창 ===================================================== -->
	<div class="mBX CM">
		<div class="mBXBX bx">
			<!-- 검색폼 ===================================================== -->
			<div class="searchform">
				<input id="searchKeyBX" type="text"><button>검색</button>
			</div>
		</div>
	</div>
	<!-- 상세 검색 ========================================================== -->
	<div class="mBX">
		<div id="searchDetailBtn" style="margin-left: 1.7rem;margin-bottom: 0.4rem;">
			<div class="ezen btn green">상세 검색 &nbsp; +</div>
		</div>
		<div id="searchDetail" class="mBXBX bx whbk" style="text-align:left;display: none;">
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
				<!-- <table border="0" style="width: calc(var(--mBXBX) - 3rem);">
					<tr>
						<td colspan="5">
							<form name="modify" method="post" action="modifyok.html" align="right"
							onsubmit="return CheckSubmit();">
							<input type="button" value="메인으로 ">
							<input type="button" value="목록으로">
							<input type="button" value="초기화">
							<input type="submit" value="수정하기">
						</td>
					</tr>
				</table> -->
			</div>
		</div>
	</div>
</form>
<!-- 폼 끝 ================================================================== -->
<!-- 모든 검색 결과 리스트 ================================================== -->
<div class="mBX CM">
	<div class="mBXBX bx whbk" style="text-align:left;">
		<div class="fmKey R06"><b>검색 결과</b></div>
		<div class="fmKey R06"><b>100건</b></div>
		<!-- 검색 정렬 ====================================================== -->
		<div style="float:right;">
			<select title="정렬방식 선택" class="medium" onchange="sortOption(this.value)">
				<option value="0" selected"="">최근등록일순</option>
				<option value="11">예전등록일순</option>
				<option value="1">회사명(ㄱ→ㅎ)</option>
				<option value="2">회사명(ㅎ→ㄱ)</option>
				<option value="3">임금높은순</option>
				<option value="4">임금낮은순</option>
				<option value="5">학력높은순</option>
				<option value="6">학력낮은순</option>
				<option value="7">경력많은순</option>
				<option value="8">경력적은순</option>
				<option value="9">마감일순(오늘~)</option>
				<option value="10">마감일순(상시~)</option>
			</select>
			<select title="보기 갯수 선택" class="medium" onchange="sortOption(this.value)">
				<option value="0" selected"="">10개</option>
				<option value="11">30개</option>
				<option value="11">50개</option>
				<option value="11">100개</option>
			</select>
			<!-- 일괄수정버튼 -->
			<!-- <a href="#"><div class="btn ezen green">일괄수정</div></a> -->
		</div>
		<div style="clear:both;"></div>
	</div>
</div>
<!-- 추천 알선 리스트 ======================================================= -->
<div class="mBX CM">
	<div class="mBXBX bx whbk" style="text-align:left;">
		<div class="fmKey R06"><b>추천 알선</b></div>
		<div class="fmKey R06"><b>20건</b></div>
		<div style="float:right;">
			<a href="#"><div class="btn ezen silver">일괄선택</div></a>
			<a href="#"><div class="btn ezen green">일괄수정</div></a>
		</div>
		<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem); background-color:mistyrose">
			<!-- 추천 알선 3건 ============================================== -->
			<table>
				<thead>
					<tr>
						<th></th>
						<th>업체명</th>
						<th>채용공고명 / 담당업무 / 지원자격</th>
						<th>근무조건</th>
						<th>등록 마감일</th>
						<th></th>
					</tr>
				</thead>
				<tbody>
					<tr>
						<td><input type="checkbox" title="대한수중공사 기업 비교"></td>
						<td>
							<a href="javascript:setDIV('.main', './com/view.jsp?cNo=1');" class="cp_name">
								이젠IT아카데미
							</a>
							<div>
								<span>학원</span>
								<span>강사</span>
							</div>
						</td>
						<td>
							<div>
								<div>
									<a href="javascript:setDIV('.main', './rec/view.jsp?rNo=1020');">
										자바 개발자 모집
									</a>
								</div>

								<p class="mt10" id="jobContLine1">담당업무 :  잠수기능원으로서 잠수기능사 이상의 자격증 소지자를 모집합니다. (기타 자격증 소지자는 우대 - 우대사항 참고) - 잠수공무팀원으로...</p>
								<p>
									<em>
										경력2년
									</em>
									<em>학력무관</em>
									<em>
										인천광역시 중구 축항대로86번길
									</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>
									<strong>월급</strong>
									<!-- 금액단위 설정 -->
									250만원 ~ 250만원
								</p>
								<p>
									<em>비정규</em>
									<em>주5일</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>D-14</p>
								<p>
									22/09/16 등록<br>
									<span>22/09/30 마감</span>
								</p>
							</div>
						</td>
						<td width="100px" style="text-align: center;">
							<a href="#"><div class="btn ezen green">수정하기</div></a>
						</td>
					</tr>
					<tr>
						<td><input type="checkbox" title="대한수중공사 기업 비교"></td>
						<td>
							<a href="" class="cp_name" title="새창 열림" onclick="">
								대한수중공사
							</a>
							<div>
								<span>학원</span>
								<span>강사</span>
							</div>
						</td>
						<td>
							<div>
								<div>
									<a href="" title="새창 열림" onclick="">
										잠수사  모집 - 신입 및 경력 2년 이상
									</a>
								</div>

								<p class="mt10" id="jobContLine1">담당업무 :  잠수기능원으로서 잠수기능사 이상의 자격증 소지자를 모집합니다. (기타 자격증 소지자는 우대 - 우대사항 참고) - 잠수공무팀원으로...</p>
								<p>
									<em>
										경력2년
									</em>
									<em>학력무관</em>
									<em>
										인천광역시 중구 축항대로86번길
									</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>
									<strong>월급</strong>
									<!-- 금액단위 설정 -->
									250만원 ~ 250만원
								</p>
								<p>
									<em>비정규</em>
									<em>주5일</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>D-14</p>
								<p>
									22/09/16 등록<br>
									<span>22/09/30 마감</span>
								</p>
							</div>
						</td>
						<td width="100px" style="text-align: center;">
							<a href="#"><div class="btn ezen green">수정하기</div></a>
						</td>
					</tr>
					<tr>
						<td><input type="checkbox" title="대한수중공사 기업 비교"></td>
						<td>
							<a href="" class="cp_name" title="새창 열림" onclick="">
								대한수중공사
							</a>
							<div>
								<span>학원</span>
								<span>강사</span>
							</div>
						</td>
						<td>
							<div>
								<div>
									<a href="" title="새창 열림" onclick="">
										잠수사  모집 - 신입 및 경력 2년 이상
									</a>
								</div>

								<p class="mt10" id="jobContLine1">담당업무 :  잠수기능원으로서 잠수기능사 이상의 자격증 소지자를 모집합니다. (기타 자격증 소지자는 우대 - 우대사항 참고) - 잠수공무팀원으로...</p>
								<p>
									<em>
										경력2년
									</em>
									<em>학력무관</em>
									<em>
										인천광역시 중구 축항대로86번길
									</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>
									<strong>월급</strong>
									<!-- 금액단위 설정 -->
									250만원 ~ 250만원
								</p>
								<p>
									<em>비정규</em>
									<em>주5일</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>D-14</p>
								<p>
									22/09/16 등록<br>
									<span>22/09/30 마감</span>
								</p>
							</div>
						</td>
						<td width="100px" style="text-align: center;">
							<a href="#"><div class="btn ezen green">수정하기</div></a>
						</td>
					</tr>
				</tbody>
			</table>
		</div>
	</div>
</div>
<!-- 일반 알선 리스트 ======================================================= -->
<div class="mBX CM">
	<div class="mBXBX bx whbk" style="text-align:left;">
		<div class="fmKey R06"><b>일반 알선</b></div>
		<div class="fmKey R06"><b>80건</b></div>
		<div style="float:right;">
			<a href="#"><div class="btn ezen silver">일괄선택</div></a>
			<a href="#"><div class="btn ezen green">일괄수정</div></a>
		</div>
		<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
			<!-- 일반 알선 5건 ============================================== -->
			<table>
				<thead>
					<tr>
						<th></th>
						<th>업체명</th>
						<th>채용공고명 / 담당업무 / 지원자격</th>
						<th>근무조건</th>
						<th>등록 마감일</th>
						<th></th>
					</tr>
				</thead>
				<tbody>
					<tr>
						<td><input type="checkbox" title="대한수중공사 기업 비교"></td>
						<td>
							<a href="" class="cp_name" title="새창 열림" onclick="">
								대한수중공사
							</a>
							<div>
								<span>학원</span>
								<span>강사</span>
							</div>
						</td>
						<td>
							<div>
								<div>
									<a href="" title="새창 열림" onclick="">
										잠수사  모집 - 신입 및 경력 2년 이상
									</a>
								</div>

								<p class="mt10" id="jobContLine1">담당업무 :  잠수기능원으로서 잠수기능사 이상의 자격증 소지자를 모집합니다. (기타 자격증 소지자는 우대 - 우대사항 참고) - 잠수공무팀원으로...</p>
								<p>
									<em>
										경력2년
									</em>
									<em>학력무관</em>
									<em>
										인천광역시 중구 축항대로86번길
									</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>
									<strong>월급</strong>
									<!-- 금액단위 설정 -->
									250만원 ~ 250만원
								</p>
								<p>
									<em>비정규</em>
									<em>주5일</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>D-14</p>
								<p>
									22/09/16 등록<br>
									<span>22/09/30 마감</span>
								</p>
							</div>
						</td>
						<td width="100px" style="text-align: center;">
							<a href="#"><div class="btn ezen green">수정하기</div></a>
						</td>
					</tr>
					<tr>
						<td><input type="checkbox" title="대한수중공사 기업 비교"></td>
						<td>
							<a href="" class="cp_name" title="새창 열림" onclick="">
								대한수중공사
							</a>
							<div>
								<span>학원</span>
								<span>강사</span>
							</div>
						</td>
						<td>
							<div>
								<div>
									<a href="" title="새창 열림" onclick="">
										잠수사  모집 - 신입 및 경력 2년 이상
									</a>
								</div>

								<p class="mt10" id="jobContLine1">담당업무 :  잠수기능원으로서 잠수기능사 이상의 자격증 소지자를 모집합니다. (기타 자격증 소지자는 우대 - 우대사항 참고) - 잠수공무팀원으로...</p>
								<p>
									<em>
										경력2년
									</em>
									<em>학력무관</em>
									<em>
										인천광역시 중구 축항대로86번길
									</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>
									<strong>월급</strong>
									<!-- 금액단위 설정 -->
									250만원 ~ 250만원
								</p>
								<p>
									<em>비정규</em>
									<em>주5일</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>D-14</p>
								<p>
									22/09/16 등록<br>
									<span>22/09/30 마감</span>
								</p>
							</div>
						</td>
						<td width="100px" style="text-align: center;">
							<a href="#"><div class="btn ezen green">수정하기</div></a>
						</td>
					</tr>
					<tr>
						<td><input type="checkbox" title="대한수중공사 기업 비교"></td>
						<td>
							<a href="" class="cp_name" title="새창 열림" onclick="">
								대한수중공사
							</a>
							<div>
								<span>학원</span>
								<span>강사</span>
							</div>
						</td>
						<td>
							<div>
								<div>
									<a href="" title="새창 열림" onclick="">
										잠수사  모집 - 신입 및 경력 2년 이상
									</a>
								</div>

								<p class="mt10" id="jobContLine1">담당업무 :  잠수기능원으로서 잠수기능사 이상의 자격증 소지자를 모집합니다. (기타 자격증 소지자는 우대 - 우대사항 참고) - 잠수공무팀원으로...</p>
								<p>
									<em>
										경력2년
									</em>
									<em>학력무관</em>
									<em>
										인천광역시 중구 축항대로86번길
									</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>
									<strong>월급</strong>
									<!-- 금액단위 설정 -->
									250만원 ~ 250만원
								</p>
								<p>
									<em>비정규</em>
									<em>주5일</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>D-14</p>
								<p>
									22/09/16 등록<br>
									<span>22/09/30 마감</span>
								</p>
							</div>
						</td>
						<td width="100px" style="text-align: center;">
							<a href="#"><div class="btn ezen green">수정하기</div></a>
						</td>
					</tr>
					<tr>
						<td><input type="checkbox" title="대한수중공사 기업 비교"></td>
						<td>
							<a href="" class="cp_name" title="새창 열림" onclick="">
								대한수중공사
							</a>
							<div>
								<span>학원</span>
								<span>강사</span>
							</div>
						</td>
						<td>
							<div>
								<div>
									<a href="" title="새창 열림" onclick="">
										잠수사  모집 - 신입 및 경력 2년 이상
									</a>
								</div>

								<p class="mt10" id="jobContLine1">담당업무 :  잠수기능원으로서 잠수기능사 이상의 자격증 소지자를 모집합니다. (기타 자격증 소지자는 우대 - 우대사항 참고) - 잠수공무팀원으로...</p>
								<p>
									<em>
										경력2년
									</em>
									<em>학력무관</em>
									<em>
										인천광역시 중구 축항대로86번길
									</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>
									<strong>월급</strong>
									<!-- 금액단위 설정 -->
									250만원 ~ 250만원
								</p>
								<p>
									<em>비정규</em>
									<em>주5일</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>D-14</p>
								<p>
									22/09/16 등록<br>
									<span>22/09/30 마감</span>
								</p>
							</div>
						</td>
						<td width="100px" style="text-align: center;">
							<a href="#"><div class="btn ezen green">수정하기</div></a>
						</td>
					</tr>
					<tr>
						<td><input type="checkbox" title="대한수중공사 기업 비교"></td>
						<td>
							<a href="" class="cp_name" title="새창 열림" onclick="">
								대한수중공사
							</a>
							<div>
								<span>학원</span>
								<span>강사</span>
							</div>
						</td>
						<td>
							<div>
								<div>
									<a href="" title="새창 열림" onclick="">
										잠수사  모집 - 신입 및 경력 2년 이상
									</a>
								</div>

								<p class="mt10" id="jobContLine1">담당업무 :  잠수기능원으로서 잠수기능사 이상의 자격증 소지자를 모집합니다. (기타 자격증 소지자는 우대 - 우대사항 참고) - 잠수공무팀원으로...</p>
								<p>
									<em>
										경력2년
									</em>
									<em>학력무관</em>
									<em>
										인천광역시 중구 축항대로86번길
									</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>
									<strong>월급</strong>
									<!-- 금액단위 설정 -->
									250만원 ~ 250만원
								</p>
								<p>
									<em>비정규</em>
									<em>주5일</em>
								</p>
							</div>
						</td>
						<td>
							<div>
								<p>D-14</p>
								<p>
									22/09/16 등록<br>
									<span>22/09/30 마감</span>
								</p>
							</div>
						</td>
						<td width="100px" style="text-align: center;">
							<a href="#"><div class="btn ezen green">수정하기</div></a>
						</td>
					</tr>
				</tbody>
			</table>
		</div>
	</div>
</div>
<!-- 페이징 시작 ============================================================ -->
<div class="mBX CM" style="margin-bottom: 1rem;">
	<div class="mBXBX bx wh">
		첫페이지 | 1 | 2 | 3 | 4 | 마지막
	</div>
</div>
<!-- 페이징 끝 ============================================================== -->