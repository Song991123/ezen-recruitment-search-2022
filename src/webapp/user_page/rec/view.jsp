<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>    
<%@ page import="ezen.dto.*" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Arrays" %>
<%
request.setCharacterEncoding("UTF-8");
searchVO	search	= new searchVO(request);
String		rNo		= request.getParameter("rNo");

//구인, 업체 정보를 읽어 들인다.
recDTO dto = new recDTO();
recVO vo  = dto.Read(rNo);
if(vo == null)
{
	response.sendRedirect("../index.jsp");
	return;
}

%>
<!-- 폼 시작 ================================================================ -->
<script src="./js/write_rec.js"></script>
<form name="search" method="get" action="">
	<!-- 상세 검색 ========================================================== -->
	<div class="mBX">
		<!-- <div id="searchDetail" class="mBXBX bx whbk" style="text-align:left;display: none;"> -->
		<div id="searchDetail" class="mBXBX bx whbk" style="text-align:left;">
			<!-- 상세 검색 1 ================================================ -->
			<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
				<!-- 업체명 ================================================= -->
				<div>
					<div class="fmKey R06"><b>업체명</b></div>
					<div class="fmValue R15 PL1" id="" type="text"><%= vo.getVoName() %></div>
					<!-- <div class="btn ezen silver">검색</div> -->
				</div>
			</div>
			<!-- 상세 검색 2 ================================================ -->
			<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
				<!-- 카테고리 =============================================== -->
				<div class="line">
					<div class="fmKey R06"><b>카테고리</b></div>
					<div class="fmValue R10 PL1" id="" type="text">
					<%
						if(vo.getrCate() =='A')
						{
							%>IT / 개발자<%
						}
						else if(vo.getrCate() =='B')
						{
							%>디자이너<%
						}
						else if(vo.getrCate() =='C')
						{
							%>건축 / 설계<%
						}
						else
						{
							%>세무 / 회계<%
						}
					%>
					</div>
<!-- 					<select class="fmValue R10 PL1"  name="rCate" id="rCate"> -->
<%-- 						<option value="A" <%=(vo.getrCate() =='A') ? "selected" : ""%>>IT / 개발자</option> --%>
<%-- 						<option value="B" <%=(vo.getrCate() =='B') ? "selected" : ""%>>디자이너</option> --%>
<%-- 						<option value="C" <%=(vo.getrCate() =='C') ? "selected" : ""%>>건축 / 설계</option> --%>
<%-- 						<option value="D" <%=(vo.getrCate() =='D') ? "selected" : ""%>>세무 / 회계</option> --%>
<!-- 					</select> -->
				</div>
				<!-- 담당자명 =============================================== -->
				<div class="line">				
					<div class="fmKey R06"><b>담당자명</b></div>
					<div class="fmValue R10 PL1" id=""><%= vo.getrMName() %></div>
				</div>				
				<!-- 전화번호 =============================================== -->
				<div class="line">
					<div class="fmKey R06"><b>전화번호</b></div>
					<div class="fmValue R10 PL1" id="">
					<%
						String PhoneNum = "&nbsp;";
						//전화번호 하이픈 넣기
						if(vo.getrMTel()!= null){
							PhoneNum = new StringBuilder(vo.getrMTel()).insert(vo.getrMTel().length()-4, "-").insert(vo.getrMTel().length()-8, "-").toString();
							out.print(PhoneNum);
						}
						else
						{
							out.print(PhoneNum);
						}
					%>
					</div>
					<!-- <input class="fmValue R04 CM" id="" type="text" value="0000"> -->
					<!-- <input class="fmValue R04 CM" id="" type="text" value="0000"> -->
				</div>
				<!-- 이메일 ================================================= -->
				<div class="line">
					<div class="fmKey R06"><b>이메일</b></div>
					<div class="fmValue R15 PL1" id=""><%= vo.getrMEmail()!=null? vo.getrMEmail():"&nbsp;" %></div>
					<!--@
					<input class="fmValue R10 PL1" id="" type="text" value="ezenac.co.kr">  -->
					<!-- <div class="btn ezen silver">직접입력</div> -->
				</div>
				<!-- 채용공고명 -->
				<div class="line">
					<div class="fmKey R06"><b>채용공고명</b></div>
					<div class="fmValue R30 PL1" id=""><%= vo.getrTitle() %></div>
				</div>
				<!-- 담당업무 -->
				<div class="line">
					<div class="fmKey R06"><b>담당업무</b></div>
					<div class="fmValue R30 PL1" id=""><%= vo.getrWorks()%></div>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>경력</b>
					</div>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="B" <%= (vo.getrCrr()!=null && vo.getrCrr().contains("B")) ? "checked" : "" %> disabled/><label for="">신입</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="D" <%= (vo.getrCrr()!=null && vo.getrCrr().contains("D")) ? "checked" : "" %> disabled/><label for="">무관</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="C" <%= (vo.getrCrr()!=null && vo.getrCrr().contains("C")) ? "checked" : "" %> disabled/><label for="">경력</label></span>
					<span class="R15 MD">
						<div class="fmValue R03 RT" style="text-align:center;"><%= vo.getrCrrMin() %></div>년 ~
						<div class="fmValue R03 RT" style="text-align:center;"><%= vo.getrCrrMax() %></div>년
					</span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>학력</b>
					</div>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="A" <%= (vo.getrEdu()!=null && vo.getrEdu().contains("A")) ? "checked" : "" %> disabled/><label for="">고졸</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="B" <%= (vo.getrEdu()!=null && vo.getrEdu().contains("B")) ? "checked" : "" %> disabled/><label for="">초대졸</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="C" <%= (vo.getrEdu()!=null && vo.getrEdu().contains("C")) ? "checked" : "" %> disabled/><label for="">학사</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="D" <%= (vo.getrEdu()!=null && vo.getrEdu().contains("D")) ? "checked" : "" %> disabled/><label for="">석사</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="E" <%= (vo.getrEdu()!=null && vo.getrEdu().contains("E")) ? "checked" : "" %> disabled/><label for="">박사</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="checkbox" value="F" <%= (vo.getrEdu()!=null && vo.getrEdu().contains("F")) ? "checked" : "" %> disabled/><label for="">무관</label></span>
				</div>
				<div class="line">
					<div class="fmKey R06"><b>고용형태</b></div>
					<div class="fmKey R30 MD"><input id="" class="checkbox" type="checkbox" value="A" <%= (vo.getrEType()!= null && vo.getrEType().contains("A")) ? "checked" : "" %> disabled/><label for="">기간의 정함이 없는 근로</label></div><br>
<!-- 					<div class="fmKey R06"></div> -->
<%-- 					<div class="fmKey R30 MD"><input id="" class="checkbox" type="checkbox" value="B" <%= (vo.getrEType()!= null && vo.getrEType().contains("B")) ? "checked" : "" %> disabled/><label for="">계약기간의 정함이 없는 근로계약 (시간(선택)제)</label></div><br> --%>
<!-- 					<div class="fmKey R06"></div> -->
<%-- 					<div class="fmKey R30 MD"><input id="" class="checkbox" type="checkbox" value="C" <%= (vo.getrEType()!= null && vo.getrEType().contains("C")) ? "checked" : "" %> disabled/><label for="">기간의 정함이 있는 근로계약</label></div><br> --%>
<!-- 					<div class="fmKey R06"></div> -->
<%-- 					<div class="fmKey R30 MD"><input id="" class="checkbox" type="checkbox" value="D" <%= (vo.getrEType()!= null && vo.getrEType().contains("D")) ? "checked" : "" %> disabled/><label for="">기간의 정함이 있는 근로계약 (시간(선택)제)</label></div><br> --%>
<!-- 					<div class="fmKey R06"></div> -->
<%-- 					<div class="fmKey R30 MD"><input id="" class="checkbox" type="checkbox" value="E" <%= (vo.getrEType()!= null && vo.getrEType().contains("E")) ? "checked" : "" %> disabled/><label for="">파견근로</label></div> --%>
					<div class="fmKey R06"></div>
					<div class="fmKey R30 MD"><input id="" class="checkbox" type="checkbox" value="B" <%= (vo.getrEType()!= null && vo.getrEType().contains("B")) ? "checked" : "" %> disabled/><label for="">파견근로</label></div>
				</div>
				<div class="line">
					<div class="fmKey R06"><b>급여</b></div>
					<span>
						<div class="fmValue R05 CT" id="rPType" name="rPType">
						<%
							if(vo.getrPType().contains("A"))
							{
								%>연봉<%
							}
							else if(vo.getrPType().contains("B"))
							{
								%>월급<%
							}
							else
							{
								%>면접 후 결정<%
							}
						%>
						
						</div>
					</span>
					<span class="R20 CM ML1">
						<div class="fmValue R04 RT" style="text-align:center;"><%= vo.getrPMin()!= 0 ? vo.getrPMin(): "&nbsp;"%></div>만원 ~
						<div class="fmValue R04 RT" style="text-align:center;"><%= vo.getrPMax()!= 0 ? vo.getrPMax(): "&nbsp;"%></div> 만원
					</span>
					<div class="fmKey R06"></div> 상여금 &nbsp;
					<div id="rPBonus" name="rPBonus" class="fmValue R04 RT"><%=vo.getrPBonus()!= 0 ? vo.getrPBonus():"&nbsp;"%></div><label for=""> %</label>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>근무형태</b>
					</div>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="radio" value="5" <%= (vo.getrDType()!= null && vo.getrDType().contains("5")) ? "checked" : ""%> disabled/><label for="">주 5일</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="radio" value="6" <%= (vo.getrDType()!= null && vo.getrDType().contains("6")) ? "checked" : ""%> disabled/><label for="">주 6일</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="radio" value="4" <%= (vo.getrDType()!= null && vo.getrDType().contains("4")) ? "checked" : ""%> disabled/><label for="">주 4일</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="radio" value="3" <%= (vo.getrDType()!= null && vo.getrDType().contains("3")) ? "checked" : ""%> disabled/><label for="">주 3일</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="radio" value="2" <%= (vo.getrDType()!= null && vo.getrDType().contains("2")) ? "checked" : ""%> disabled/><label for="">주 2일</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="radio" value="1" <%= (vo.getrDType()!= null && vo.getrDType().contains("1")) ? "checked" : ""%> disabled/><label for="">주 1일</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="radio" value="7" <%= (vo.getrDType()!= null && vo.getrDType().contains("7")) ? "checked" : ""%> disabled/><label for="">주 7일</label></span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>근무시간</b>
					</div>
					<span class="R20 CM ML1">
						<input id="rWSTime" name="rWSTime" class="fmValue R08 RT basic" type="time" value="<%=vo.getrWSTime()!=null?vo.getrWSTime().toString().substring(0,5):"" %>" disabled> ~
						<input id="rWETime" name="rWETime" class="fmValue R08 RT basic" type="time" value="<%=vo.getrWETime()!=null?vo.getrWETime().toString().substring(0,5):"" %>" disabled>
					</span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>식비제공</b>
					</div>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="radio" value="0" <%= (vo.getrMeal()!=null && vo.getrMeal().contains("0")) ? "checked" : ""%> disabled/><label for="">미지급</label></span>
					<span class="fmKey R04 MD"><input id="" class="checkbox" type="radio" value="1" <%= (vo.getrMeal()!=null && vo.getrMeal().contains("1")) ? "checked" : ""%> disabled/><label for="">1식</label></span>
					<span class="fmKey R04 MD"><input id="" class="checkbox" type="radio" value="2" <%= (vo.getrMeal()!=null && vo.getrMeal().contains("2")) ? "checked" : ""%> disabled/><label for="">2식</label></span>
					<span class="fmKey R04 MD"><input id="" class="checkbox" type="radio" value="3" <%= (vo.getrMeal()!=null && vo.getrMeal().contains("3")) ? "checked" : ""%> disabled/><label for="">3식</label></span>
					<span class="fmKey R08 MD"><input id="" class="checkbox" type="radio" value="4" <%= (vo.getrMeal()!=null && vo.getrMeal().contains("4")) ? "checked" : ""%> disabled/><label for="">중식비 지급</label></span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>기타우대사항</b>
					</div>
					<span>
						<span class="fmKey R08 MD">
							<input id="" class="checkbox" type="checkbox" value="A" <%= (vo.getrEtc()!=null && vo.getrEtc().contains("A")) ? "checked" : ""%> disabled/>
							<label for="">문서작성</label>
						</span>
						<span class="fmKey R08 MD">
							<input id="" class="checkbox" type="checkbox" value="B" <%= (vo.getrEtc()!=null && vo.getrEtc().contains("B")) ? "checked" : ""%> disabled/>
							<label for="">스프레드시트</label>
						</span>
						<span class="fmKey R08 MD">
							<input id="" class="checkbox" type="checkbox" value="C" <%= (vo.getrEtc()!=null && vo.getrEtc().contains("C")) ? "checked" : ""%> disabled/>
							<label for="">프레젠테이션</label>
						</span>
						<span class="fmKey R08 MD">
							<input id="" class="checkbox" type="checkbox" value="D" <%= (vo.getrEtc()!=null && vo.getrEtc().contains("D")) ? "checked" : ""%> disabled/>
							<label for="">운전면허</label>
						</span>
						<span class="fmKey R08 MD">
							<input id="" class="checkbox" type="checkbox" value="E" <%= (vo.getrEtc()!=null && vo.getrEtc().contains("E")) ? "checked" : ""%> disabled/>
							<label for="">차량소지</label>
						</span>
						<span class="fmKey R08 MD">
							<input id="" class="checkbox" type="checkbox" value="F" <%= (vo.getrEtc()!=null && vo.getrEtc().contains("F")) ? "checked" : ""%> disabled/>
							<label for="">고용촉진장려금</label>
						</span>
						<span class="fmKey R08 MD">
							<input id="" class="checkbox" type="checkbox" value="G" <%= (vo.getrEtc()!=null && vo.getrEtc().contains("G")) ? "checked" : ""%> disabled/>
							<label for="">보훈취업지원</label>
						</span>
						<span class="fmKey R08 MD">
							<input id="" class="checkbox" type="checkbox" value="H" <%= (vo.getrEtc()!=null && vo.getrEtc().contains("H")) ? "checked" : ""%> disabled/>
							<label for="">회계프로그램</label>
						</span>
					</span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>시작일</b>
					</div>
					<input type="date" name="" value="<%= vo.getrSDate() %>" disabled>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>마감일</b>
					</div>
					<input type="date" name="" value="<%= vo.getrEDate() %>" disabled>
					<span class="fmKey R06 MD"><input id="" class="checkbox" name="EndDate" type="checkbox" value="" <%= vo.isrRegular() ? "checked" : ""%> disabled/><label for="">상시</label></span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>마감여부</b>
					</div>
					<input type="date" name="rCDate" id="rCDate" value="<%= vo.getrCDate() %>" disabled>
					<span class="fmKey R06 MD"><input id="rCFlag" class="checkbox" name="rCFlag" type="checkbox" value="" <%= vo.isrCFlag() ? "checked" : ""%> disabled/><label for="">마감처리</label></span>
				</div>
				<div class="line">
					<div class="fmKey R06"><b>자격증</b></div>
					<div class="fmValue R30 PL1" id=""><%= (vo.getrLicense()!= null)? vo.getrLicense().replace(":", " / ") : "&nbsp;"%></div>
					<br>
					
					<!-- <div class="btn ezen silver">-</div> -->
				</div>
				<div class="line">
					<div class="fmKey R06"><b>전공</b></div>
					<div class="fmValue R30 PL1" id=""><%= (vo.getrMajor()!= null)? vo.getrMajor().replace(":", " / ") : "&nbsp;"%></div>
					<!-- <div class="btn ezen silver">-</div> -->
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>병역</b>
					</div>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="radio" value="A" <%= vo.isrMil() ? "checked" : ""%> disabled/><label for="">무관</label></span>
					<span class="fmKey R05 MD"><input id="" class="checkbox" type="radio" value="B" <%= vo.isrMil() ? "" : "checked"%> disabled/><label for="">군필</label></span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>추천</b>
					</div>
					<span class="fmKey R10 MD"><input id="" class="checkbox" type="checkbox" value="A" <%= vo.isrTeam() ? "checked" : ""%> disabled/><label for="">취업 지원팀 추천</label></span>
					<span class="fmKey R10 MD"><input id="" class="checkbox" type="checkbox" value="B" <%= vo.isrTeacher() ? "checked" : ""%> disabled/><label for="">관련 수업 강사 추천</label></span>
				</div>
				<div class="RT">
					<a href="./index.jsp"><div class="btn ezen silver">메인으로</div></a>
<!-- 					<a href="javascript:history.back();"><div class="btn ezen silver">목록으로</div></a> -->
 					<a href="javascript:setDIV('.main', './rec/list.jsp?type=R&<%= search.GetListLink() %>');"><div class="btn ezen silver">목록으로</div></a>
<%-- 					<a href="javascript:setDIV('.main', './rec/modify.jsp?rNo=<%= vo.getrNo() %>');"><div class="btn ezen green">수정하기</div></a> --%>
				</div>
			</div>
		</div>
	</div>
</form>
<!-- 폼 끝 ================================================================== -->