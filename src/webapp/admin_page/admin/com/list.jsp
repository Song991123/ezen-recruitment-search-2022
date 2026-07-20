<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>
<%@ page import="ezen.dto.*" %>
<%@ page import="ezen.util.*" %>
<%@ page import="java.util.*" %>
<%
request.setCharacterEncoding("UTF-8");
searchVO	search	= new searchVO(request);
paging		pager	= new paging(search);
listDTO		dto		= new listDTO(search);
dto.setWhere();

//전체 게시물 조회
int total = dto.GetTotal("C");
//현재 페이지에 대한 게시물 목록 조회
dto.GetComList(search.getCurPage());
// 정렬 상태 표시를 위한 변수
int		listCount	= search.getListCount();
String	sortC		= search.getSortCol();
String	sortO		= search.getSortOrder();
String	sort		= "";

if( sortC.equals("comNo"	) && sortO.equals("desc")	) { sort = "new";		}
if( sortC.equals("comNo"	) && sortO.equals("asc")	) { sort = "old";		}
if( sortC.equals("comName"	) && sortO.equals("desc")	) { sort = "name_desc";	}
if( sortC.equals("comName"	) && sortO.equals("asc")	) { sort = "name";		}
%>
<script src="./js/list.js"></script>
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
		<div id="searchDetail" class="mBXBX bx whbk" style="text-align:left;">
			<!-- 상세 검색 1 ================================================ -->
			<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
				<!-- 업체명 ================================================= -->
				<div class="line">
					<div class="fmKey R06"><b>업체명</b></div>
					<input class="fmValue R15 PL1" id="cName" name="cName" type="text" value="">
				</div>
				<!-- 업체 주소 ============================================== -->
				<div class="line">
					<div class="fmKey R06"><b>업체 주소</b></div>
					<input class="fmValue R20 PL1" id="cAddr" name="cAddr" type="text" value="">
				</div>
				<!-- 검색 버튼 ============================================== -->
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
<!-- 검색 결과 알림 ========================================================= -->
<form name="sort" method="get">
<div class="mBX CM">
	<div class="mBXBX bx whbk" style="text-align:left;">
		<div class="fmKey R0"><b>등록 업체</b></div>
		<div class="fmKey R06"><b><%= total %>건</b></div>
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
<!-- 일반 알선 리스트 ======================================================= -->
<div class="mBX CM">
	<div class="mBXBX bx whbk" style="text-align:left;">
		<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
			<!-- 업체 리스트 ================================================ -->
			<table>
				<thead>
					<tr>
						<th>업체명</th>
						<th>등록 구인</th>
						<th>진행 구인</th>
						<th>임박 구인</th>
						<th>마감 구인</th>
						<th></th>
					</tr>
				</thead>
				<tbody>
					<%
						for( comVO vo : dto.GetComListArray() )
						{
							%>
								<tr>
									<td><a href="javascript:setDIV('.main', './com/view.jsp?cNo=<%= vo.getcNo() %>');"><%= vo.getcName() %></td></a>
									<td><span class="btn bl">10건</span></td>
									<td><span class="btn grn">10건</span></td>
									<td><span class="btn rd">10건</span></td>
									<td><span class="btn yl">10건</span></td>
									<td>
										<a href="javascript:setDIV('.main', './com/view.jsp?cNo=<%= vo.getcNo() %>');"><div class="btn ezen white">조회하기</div></a>
										<a href="javascript:setDIV('.main', './com/modify.jsp?cNo=<%= vo.getcNo() %>');"><div class="btn ezen green">수정하기</div></a>
										<a href="javascript:setDIV('.main', './rec/list.jsp?type=R&cNo=<%= vo.getcNo() %>');"><div class="btn ezen silver">구인목록</div></a>
										<a href="#"><div class="btn ezen black">일괄마감</div></a>
									</td>
								</tr>
							<%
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
			String link;
			link = pager.getPrevBlock();
			if( link != null )
			{
				%><a class="paging" href="javascript:setDIV('.main', './com/list.jsp?<%= link %>');">이전 페이지</a> | <%
			}	
			for(int x = pager.getStartBlock(); x <= pager.getEndBlock(); x++)
			{
				link = search.GetPageLink(x);
				if(search.getCurPage() == x)
				{
					//현재 페이지 번호
					%> <a class="paging" href="javascript:setDIV('.main', './com/list.jsp?<%= link %>');"><span style="color:red"><%= x %></span></a> <%
				}else
				{
					%> <a class="paging" href="javascript:setDIV('.main', './com/list.jsp?<%= link %>');"><%= x %></a> <%
				}
			}
			link = pager.getNextBlock();
			if( link != null)
			{
				%> | <a class="paging" href="javascript:setDIV('.main', './com/list.jsp?<%= link %>');">다음 페이지</a> <%
			}
		%>
	</div>
</div>
<!-- 페이징 끝 ============================================================== -->