<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>
<%@ page import="ezen.dto.*" %>
<%@ page import="ezen.util.*" %>
<%@ page import="java.util.*" %>
<%
request.setCharacterEncoding("UTF-8");

// 리퀘스트로 검색된 알선 목록
searchVO	search	= new searchVO(request);
search.setrTeacher("0");
search.setrTeam("0");
paging		pager	= new paging(search);
listDTO		dto		= new listDTO(search);
dto.setWhere();
dto.GetRecList(search.getCurPage());

// 학원 추천 알선 목록 ezen
searchVO	eSearch	= new searchVO(request);
eSearch.setrCate("");
eSearch.setListCount(3);
eSearch.setrTeacher("1");
eSearch.setrTeam("1");
eSearch.setType("R");
eSearch.setSortCol("recNo");
eSearch.setSortOrder("desc");
eSearch.setKey("search");
eSearch.setValue("or");
eSearch.setrCFlag(search.getrCFlag());
paging		ePager	= new paging(eSearch);
listDTO		eDTO	= new listDTO(eSearch);
eDTO.setWhere();
eDTO.GetRecList(search.getCurPage());

// 추천 알선 목록 recommend
searchVO	rSearch	= new searchVO(request);
rSearch.setListCount(3);
rSearch.setrTeacher("1");
rSearch.setrTeam("1");
rSearch.setType("R");
rSearch.setSortCol("recNo");
rSearch.setSortOrder("desc");
rSearch.setKey("search");
rSearch.setValue("or");
rSearch.setrCate(search.getrCate());
rSearch.setrCFlag(search.getrCFlag());
paging		rPager	= new paging(rSearch);
listDTO		rDTO	= new listDTO(rSearch);
rDTO.setWhere();
rDTO.GetRecList(search.getCurPage());

// 각 목록 별 전체 게시물 수
int total	=  dto.GetTotal("R");
int etotal	= eDTO.GetTotal("R");
int rtotal	= rDTO.GetTotal("R");

//정렬 상태 표시를 위한 변수
int		listCount	= search.getListCount();
String	sortC		= search.getSortCol();
String	sortO		= search.getSortOrder();
String	sort		= "";

if( sortC.equals("comNo"	) && sortO.equals("desc")	) { sort = "new";		}
if( sortC.equals("comNo"	) && sortO.equals("asc")	) { sort = "old";		}
if( sortC.equals("comName"	) && sortO.equals("desc")	) { sort = "name_desc";	}
if( sortC.equals("comName"	) && sortO.equals("asc")	) { sort = "name";		}
%>
<script src="./js/list_rec.js"></script>
<script>
	$(function(){
		$("#searchDetailBtn").click(function(){
			$("#searchDetail").toggle();
		});
	});
</script>
<!-- 폼 시작 ================================================================ -->
<form name="search_form" method="get" id="search_form">
	<!-- 키워드 검색 창 ===================================================== -->
<!-- 	<div class="mBX CM">
		<div class="mBXBX bx">
			검색폼 =====================================================
			<div class="searchform">
				<input id="searchKeyBX" type="text"><button>검색</button>
			</div>
		</div>
	</div> -->
	<!-- 상세 검색 ========================================================== -->
	<div class="mBX">
		<div id="searchDetailBtn" style="margin-left: 1.7rem;margin-bottom: 0.4rem;">
			<div class="ezen btn green">상세 검색 &nbsp; +</div>
		</div>
		<div id="searchDetail" class="mBXBX bx whbk" style="text-align:left;display: none;">
			<!-- 상세 검색 1 ================================================ -->
			<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
				<!-- category =============================================== -->
				<div class="line">
					<div class="fmKey R06"><b>카테고리</b></div>
					<span class="fmKey R08 MD"><input name="rCate" id="rCate" class="checkbox" type="checkbox" value="A">IT / 개발자</span>
					<span class="fmKey R08 MD"><input name="rCate" id="rCate" class="checkbox" type="checkbox" value="B">디자이너</span>
					<span class="fmKey R08 MD"><input name="rCate" id="rCate" class="checkbox" type="checkbox" value="C">건축 / 설계</span>
					<span class="fmKey R08 MD"><input name="rCate" id="rCate" class="checkbox" type="checkbox" value="D">세무 / 회계</span>
				</div>
				<!-- 채용공고명 -->
				<div class="line">
					<div class="fmKey R06"><b>채용공고명</b></div>
					<input class="fmValue R20 PL1" id="rTitle" name="rTitle" type="text" value="">
				</div>
				<!-- 담당업무 -->
				<div class="line">
					<div class="fmKey R06"><b>담당업무</b></div>
					<input class="fmValue R20 PL1" id="rWorks" name="rWorks" type="text" value="">
				</div>
				<!-- 업체 주소 ============================================== -->
				<div class="line">
					<div class="fmKey R06"><b>업체 주소</b></div>
					<input class="fmValue R20 PL1" id="cAddr" name="cAddr" type="text" value="">
				</div>
				<div class="line">
					<div class="fmKey R06"><b>급여(*)</b></div>
					<select class="fmValue R08 CT" name="rPType" id="rPType">
						<option id="rPType_value_A" name="rPType_value" value="A">연봉</option>
						<option id="rPType_value_B" name="rPType_value" value="B">월급</option>
						<option id="rPType_value_C" name="rPType_value" value="C">면접 후 결정</option>
					</select>
					<span class="R20 CM ML1">
						<input id="rPMin" name="rPMin" class="fmValue R04 RT" type="number" min="0" max="9999" value=""><label for=""> 만원</label> ~
						<input id="rPMax" name="rPMax" class="fmValue R04 RT" type="number" min="1" max="9999" value=""> 만원
					</span>
					<div class="fmKey R06"></div> 상여금 &nbsp;<input id="rPBonus" name="rPBonus" class="fmValue R04 RT" type="number" min="0" max="9999" value=""><label for=""> %</label>
				</div>
				<!-- 업체명 ================================================= -->
				<div class="line">
					<div class="fmKey R06"><b>업체명</b></div>
					<input class="fmValue R15 PL1" id="cName" name="cName" type="text" value="">
				</div>
			</div>
			<!-- 상세 검색 2 ================================================ -->
			<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
				<div class="line">
					<span><div class="fmKey R06"><b>자격증</b></div><input class="fmValue R15 PL1" id="rLicense" name="rLicense" type="text" value=""></span>
				</div>
				<div class="line">
					<span><div class="fmKey R06"><b>전공</b></div><input class="fmValue R15 PL1" id="rMajor" type="text" value=""></span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>학력</b>
					</div>
					<span class="fmKey R05 MD"><input id="rEdu_A" name="rEdu" class="checkbox" type="checkbox" value="A" /><label for="">고졸</label></span>
					<span class="fmKey R05 MD"><input id="rEdu_B" name="rEdu" class="checkbox" type="checkbox" value="B" /><label for="">초대졸</label></span>
					<span class="fmKey R05 MD"><input id="rEdu_C" name="rEdu" class="checkbox" type="checkbox" value="C" /><label for="">학사</label></span>
					<span class="fmKey R05 MD"><input id="rEdu_D" name="rEdu" class="checkbox" type="checkbox" value="D" /><label for="">석사</label></span>
					<span class="fmKey R05 MD"><input id="rEdu_E" name="rEdu" class="checkbox" type="checkbox" value="E" /><label for="">박사</label></span>
					<span class="fmKey R05 MD"><input id="rEdu_F" name="rEdu" class="checkbox" type="checkbox" value="F" /><label for="">무관</label></span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>추천(*)</b>
					</div>
					<span class="fmKey R10 MD"><input id="" class="checkbox" type="checkbox" value="A" /><label for="">취업 지원팀 추천</label></span>
					<span class="fmKey R10 MD"><input id="" class="checkbox" type="checkbox" value="B" /><label for="">관련 수업 강사 추천</label></span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>마감일(*)</b>
					</div>
					~ <input type="date" id="rEDate" name="rEDate">
					<span class="fmKey R04 MD"><input id="rRegular" class="checkbox" name="rRegular" type="radio" value="1" /><label for="">상시</label></span>
				</div>
<!-- 					<div class="fmKey R06"></div>
					<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">전체</label></span>
					<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">오늘</label></span>
					<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">내일</label></span>
					<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">3일</label></span>
					<span class="fmKey R06 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">1주 이내</label></span>
					<span class="fmKey R06 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">2주 이내</label></span>
					<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">한달</label></span>
					<span class="fmKey R04 MD"><input id="" class="checkbox" name="EndDate" type="radio" value="" /><label for="">상시</label></span>
				</div> -->
				<div class="RT">
					<a href="./index.jsp"><div class="btn ezen silver">메인으로</div></a>
					<a href="javascript:SetClear();"><div class="btn ezen silver">초기화</div></a>
					<a href="javascript:Search();"><div class="btn ezen silver">검색</div></a>
				</div>
			</div>
		</div>
	</div>
</form>
<!-- 폼 끝 ================================================================== -->
<!-- 모든 검색 결과 리스트 ================================================== -->
<form name="sort" method="get">
<div class="mBX CM">
	<div class="mBXBX bx whbk" style="text-align:left;">
		<div class="fmKey R06"><b>검색 결과</b></div>
		<div class="fmKey R06"><b><%= total + rtotal %>건</b></div>
<%-- 		<div class="fmKey R06"><b><%= dto.GetTotal("C") %>건</b></div> --%>
		<!-- 검색 정렬 ====================================================== -->
		<div style="float:right;">
			<select title="정렬방식 선택" class="medium" name="sort" onchange="sortOption(this.name,this.value)">
				<option value="new" 		<%= sort.equals("new") ? "selected" : "" %>			>최근등록일순</option>
				<option value="old" 		<%= sort.equals("old") ? "selected" : "" %>			>예전등록일순</option>
				<option value="name" 		<%= sort.equals("name") ? "selected" : "" %>		>회사명(ㄱ→ㅎ)</option>
				<option value="name_desc" 	<%= sort.equals("name_desc") ? "selected" : "" %>	>회사명(ㅎ→ㄱ)</option>
			</select>
			<select title="보기 갯수 선택" class="medium" name="listCount" onchange="listcount(this)">
				<option value="10"  <%= (listCount ==  10 ) ? "selected" : "" %> >10개</option>
				<option value="30"  <%= (listCount ==  30 ) ? "selected" : "" %> >30개</option>
				<option value="50"  <%= (listCount ==  50 ) ? "selected" : "" %> >50개</option>
				<option value="100" <%= (listCount == 100 ) ? "selected" : "" %> >100개</option>
			</select>
		</div>
	</div>
</div>
</form>
<!-- 학원 추천 알선 리스트 ================================================== -->
<div class="mBX CM">
	<div class="mBXBX bx whbk" style="text-align:left;">
		<div class="fmKey R06"><b>학원 추천 알선</b></div>
		<div class="fmKey R06"><b><%= etotal %>건</b></div>
<!-- 		<div style="float:right;">
			<a href="#"><div class="btn ezen silver">일괄선택</div></a>
			<a href="#"><div class="btn ezen green">일괄수정</div></a>
		</div> -->
		<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem); background-color:aliceblue">
			<!-- 추천 알선 3건 ============================================== -->
			<table>
				<thead>
					<tr>
						<th>업체명</th>
						<th>채용공고명 / 담당업무 / 지원자격</th>
						<th>근무조건</th>
						<th>등록 마감일</th>
						<th></th>
					</tr>
				</thead>
				<tbody>
					<%
						if( etotal != 0 )
						{
							for( recVO vo : eDTO.GetRecListArray() )
							{
								%>
									<tr>
										<td>
											<%= vo.getCategoryTag() %><br>
											<a href="javascript:setDIV('.main', './com/view.jsp?cNo=<%= vo.getVoNO() %>');"><%= vo.getVoName() %></a>
										</td>
										<td>
											<div>
												<div><a href="javascript:setDIV('.main', './rec/view.jsp?<%= eSearch.GetViewLink(vo.getrNo()) %>');"><%= vo.getrTitle() %></a></div>
												<p class="mt10" id="jobContLine1"><%= vo.getrWorks() %></p>
												<p><%= vo.getrLicense()!=null?vo.getrLicense():"" %></p>
											</div>
										</td>
										<td>
											<div>
												<p>
												<%= vo.ListValue(vo.getPTypeTag()) %><br>
												<% 
													if(vo.getrPMin()!=0){
														%>
														<%= vo.getrPMin() %> ~ <%= vo.getrPMax() %>
														<%
													}
												%>
												</p>
												<p>
												</p>
											</div>
										</td>
										<td>
											<div><%= vo.getrEDate()!=null?vo.getrEDate():"마감되지 않음"  %>
											</div>
										</td>
										<td width="100px" style="text-align: center;">
											<a href="javascript:setDIV('.main', './rec/modify.jsp?rNo=<%= vo.getrNo() %>');"><div class="btn ezen green">수정하기</div></a>
										</td>
									</tr>
								<%
							}
						}
					%>
				</tbody>
			</table>
		</div>
	</div>
</div>
<!-- 추천 알선 리스트 ======================================================= -->
<div class="mBX CM">
	<div class="mBXBX bx whbk" style="text-align:left;">
		<div class="fmKey R06"><b>추천 알선</b></div>
		<div class="fmKey R06"><b><%= rtotal %>건</b></div>
		<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem); background-color:mistyrose">
			<!-- 추천 알선 3건 ============================================== -->
			<table>
				<thead>
					<tr>
						<th>업체명</th>
						<th>채용공고명 / 담당업무 / 지원자격</th>
						<th>근무조건</th>
						<th>등록 마감일</th>
						<th></th>
					</tr>
				</thead>
				<tbody>
					<%
						if( rtotal != 0 )
						{
							for( recVO vo : rDTO.GetRecListArray() )
							{
								%>
									<tr>
										<td>
											<%= vo.getCategoryTag() %><br>
											<a href="javascript:setDIV('.main', './com/view.jsp?cNo=<%= vo.getVoNO() %>');"><%= vo.getVoName() %></a>
										</td>
										<td>
											<div>
												<div><a href="javascript:setDIV('.main', './rec/view.jsp?<%= rSearch.GetViewLink(vo.getrNo()) %>');"><%= vo.getrTitle() %></a></div>
												<p class="mt10" id="jobContLine1"><%= vo.getrWorks() %></p>
												<p><%= vo.getrLicense()!=null?vo.getrLicense():"" %></p>
											</div>
										</td>
										<td>
											<div>
												<p>
												<%= vo.ListValue(vo.getPTypeTag()) %><br>
												<% 
													if(vo.getrPMin()!=0){
														%>
														<%= vo.getrPMin() %> ~ <%= vo.getrPMax() %>
														<%
													}
												%>
												</p>
												<p>
												</p>
											</div>
										</td>
										<td>
											<div><%= vo.getrEDate()!=null?vo.getrEDate():"마감되지 않음"  %>
											</div>
										</td>
										<td width="100px" style="text-align: center;">
											<a href="javascript:setDIV('.main', './rec/modify.jsp?rNo=<%= vo.getrNo() %>');"><div class="btn ezen green">수정하기</div></a>
										</td>
									</tr>
								<%
							}
						}
					%>
				</tbody>
			</table>
		</div>
	</div>
</div>
<!-- 일반 알선 리스트 ======================================================= -->
<div class="mBX CM">
	<div class="mBXBX bx whbk" style="text-align:left;">
		<div class="fmKey R06"><b>일반 알선</b></div>
		<div class="fmKey R06"><b><%= total %></b></div>
		<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
			<!-- 일반 알선 5건 ============================================== -->
			<table>
				<thead>
					<tr>
						<th>업체명</th>
						<th>채용공고명 / 담당업무 / 지원자격</th>
						<th>근무조건</th>
						<th>등록 마감일</th>
						<th></th>
					</tr>
				</thead>
				<tbody>
					<%
						if( total != 0 )
						{
							for( recVO vo : dto.GetRecListArray() )
							{
								%>
									<tr>
										<td>
											<%= vo.getCategoryTag() %><br>
											<a href="javascript:setDIV('.main', './com/view.jsp?cNo=<%= vo.getVoNO() %>');"><%= vo.getVoName() %></a>
										</td>
										<td>
											<div>
												<div><a href="javascript:setDIV('.main', './rec/view.jsp?<%= search.GetViewLink(vo.getrNo()) %>');"><%= vo.getrTitle() %></a></div>
												<p class="mt10" id="jobContLine1"><%= vo.getrWorks() %></p>
												<p><%= vo.getrLicense()!=null?vo.getrLicense():"" %></p>
											</div>
										</td>
										<td>
											<div>
												<p>
												<%= vo.ListValue(vo.getPTypeTag()) %><br>
												<% 
													if(vo.getrPMin()!=0){
														%>
														<%= vo.getrPMin() %> ~ <%= vo.getrPMax() %>
														<%
													}
												%>
												</p>
												<p>
												</p>
											</div>
										</td>
										<td>
											<div><%= vo.getrEDate()!=null?vo.getrEDate():"마감되지 않음" %>
											</div>
										</td>
										<td width="100px" style="text-align: center;">
											<a href="javascript:setDIV('.main', './rec/modify.jsp?rNo=<%= vo.getrNo() %>');"><div class="btn ezen green">수정하기</div></a>
										</td>
									</tr>
								<%
							}
						}
					%>
				</tbody>
			</table>
		</div>
	</div>
</div>
<!-- 페이징 시작 ============================================================ -->
<div class="mBX CM" style="margin-bottom: 1rem;">
	<div class="mBXBX bx wh">
		<%
			//페이징 처리 계산
			pager.setTotal(total, search.getCurPage());
			/* String link; */
			String link = pager.getPrevBlock();
			if( link != null )
			{
				%><a class="paging" href="javascript:setDIV('.main', './rec/list.jsp?<%= link %>');">이전 페이지</a> &nbsp; | &nbsp; <%
			}	
			for(int x = pager.getStartBlock(); x <= pager.getEndBlock(); x++)
			{
				link = search.GetPageLink(x);
				if(search.getCurPage() == x)
				{
					//현재 페이지 번호
					%> <a class="paging" href="javascript:setDIV('.main', './rec/list.jsp?<%= link %>');"><span class="ML1" style="color:red; font-weight : bolder;"><%= x %></span></a> <%
				}else
				{
					%> <a class="paging" href="javascript:setDIV('.main', './rec/list.jsp?<%= link %>');"><span class="ML1"><%= x %></span></a> <%
				}
			}
			link = pager.getNextBlock();
			if( link != null)
			{
				%> &nbsp; | &nbsp; <a class="paging" href="javascript:setDIV('.main', './rec/list.jsp?<%= link %>');">다음 페이지</a> <%
			}
		%>
	</div>
</div>
<!-- 페이징 끝 ============================================================== -->