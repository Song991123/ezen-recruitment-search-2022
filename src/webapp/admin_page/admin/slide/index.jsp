<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!-- 폼 시작 ================================================================ -->
<form name="SearchForm" method="post" action="./slide/slide.jsp">
	<!-- 상세 검색 ========================================================== -->
	<div class="mBX">
		<div id="searchDetail" class="mBXBX bx whbk" style="text-align:left;">
			<!-- 상세 검색 1 ================================================ -->
			<div class="maindiv bx" style="width: calc(var(--mBXBX) - 2rem);">
				<div class="line">
					<div class="fmKey R06"><b>카테고리</b>
					</div>
					<span class="fmKey R10 MD"><input id="cate" name="cate" class="checkbox" type="checkbox" value="A" /><label for="">IT개발자</label></span>
					<span class="fmKey R10 MD"><input id="cate" name="cate" class="checkbox" type="checkbox" value="B" /><label for="">디자이너</label></span>
					<span class="fmKey R10 MD"><input id="cate" name="cate" class="checkbox" type="checkbox" value="C" /><label for="">건축설계</label></span>
					<span class="fmKey R10 MD"><input id="cate" name="cate" class="checkbox" type="checkbox" value="D" /><label for="">회계세무</label></span>
				</div>
				<div class="line">
					<div class="fmKey R06">
						<b>추천</b>
					</div>
					<span class="fmKey R10 MD"><input id="recommend" name="recommend" class="checkbox" type="checkbox" value="A" /><label for="">취업 지원팀 추천</label></span>
					<span class="fmKey R10 MD"><input id="recommend" name="recommend" class="checkbox" type="checkbox" value="B"/><label for="">관련 수업 강사 추천</label></span>
				</div>
				<div class="RT">
					<a href="./index.jsp"><div class="btn ezen silver">메인으로</div></a>
					<a href="javascript:document.SearchForm.reset();"><div class="btn ezen silver">초기화</div></a>
					<a href="javascript:document.SearchForm.submit();"><div class="btn ezen green">시작하기</div></a>
				</div>
			</div>
		</div>
	</div>
</form>
<!-- 폼 끝 ================================================================== -->