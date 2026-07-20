<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ezen.vo.*" %>
<%@ page import="ezen.dto.*" %>
<%@ page import="ezen.util.*" %>
<%@ page import="java.util.*" %>
<%
request.setCharacterEncoding("UTF-8");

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
paging		rPager	= new paging(rSearch);
listDTO		rDTO	= new listDTO(rSearch);
rDTO.setWhere();
rDTO.GetRecList(rSearch.getCurPage());

// 각 목록 별 전체 게시물 수
int rtotal	= rDTO.GetTotal("R");

/* //정렬 상태 표시를 위한 변수
listCount	= rSearch.getListCount();
sortC		= rSearch.getSortCol();
sortO		= rSearch.getSortOrder();
sort		= ""; */
%>
<div class="listR">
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
<%-- 										<td width="100px" style="text-align: center;">
											<a href="javascript:setDIV('.main', './rec/modify.jsp?rNo=<%= vo.getrNo() %>');"><div class="btn ezen green">수정하기</div></a>
										</td> --%>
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
			rPager.setTotal(rtotal, rSearch.getCurPage());
			/* String link; */
			String rlink = rPager.getPrevBlock();
			if( rlink != null )
			{
				%><a class="paging" href="javascript:setDIV('.listR', './rec/listR.jsp?<%= rlink %>');">이전 페이지</a> &nbsp; | &nbsp; <%
			}	
			for(int x = rPager.getStartBlock(); x <= rPager.getEndBlock(); x++)
			{
				rlink = rSearch.GetPageLink(x);
				if(rSearch.getCurPage() == x)
				{
					//현재 페이지 번호
					%> <a class="paging" href="javascript:setDIV('.listR', './rec/listR.jsp?<%= rlink %>');"><span class="ML1" style="color:red; font-weight : bolder;"><%= x %></span></a> <%
				}else
				{
					%> <a class="paging" href="javascript:setDIV('.listR', './rec/listR.jsp?<%= rlink %>');"><span class="ML1"><%= x %></span></a> <%
				}
			}
			rlink = rPager.getNextBlock();
			if( rlink != null)
			{
				%> &nbsp; | &nbsp; <a class="paging" href="javascript:setDIV('.listR', './rec/listR.jsp?<%= rlink %>');">다음 페이지</a> <%
			}
		%>
	</div>
</div>
<!-- 페이징 끝 ============================================================== -->
</div>