<%
/*--------------------------------
 * Name     : slide.jsp
 * Author   : 송정현
 * Revision : 1.0 2022.10.07 New
 * Modified : 
 * -------------------------------*/
%>

<%@ page language="java" contentType="text/html; charset=EUC-KR"
    pageEncoding="EUC-KR"%>
<%@ page import="ezen.vo.*" %>    
<%@ page import="ezen.dto.*" %>
<%@ page import= "java.util.ArrayList"%>
<%@ page import= "java.util.Arrays"%>
<%@ page import= "java.util.List"%>
<%@ page import= "java.util.HashMap" %>
<%@ page import= "java.util.Set" %>

<%
request.setCharacterEncoding("UTF-8");

recDTO dto = new recDTO();
int rNo = 0;
try{
    rNo = Integer.parseInt(request.getParameter("no"));
}catch(Exception e){}
if(rNo == 0){
	rNo = dto.getNextRno(rNo, request);
	if(rNo == 0){
		%>
		<script>
			alert("관련 데이터가 0건입니다.");
			window.history.back();
		</script>
		<%
	}
}

//구인, 업체 정보를 읽어 들인다.
recVO rvo  = dto.Read(rNo);
comVO cvo = rvo.getVo();
if(rvo == null)
{
	response.sendRedirect("../index.jsp");
	return;
}
// int NextRno = dto.getNextRno(rNo);
// int NextRno = dto.getNextRno(rNo, request);
slideVO svo = new slideVO();
String param = svo.getSlideParam(rNo, request);


List<String> list = null;


%>
<!DOCTYPE html>
<html>
    <head>
		<meta charset="UTF-8">
		<title>EZEN 채용알선 슬라이드</title>
		<link rel="stylesheet" type="text/css" href="./style.css"/>
		<script src="../js/jquery.js"></script>
	    <script>
		    $(function(){

		    	var eday = new Date('<%= rvo.getrEDate() %>');
		    	var today = new Date();
		    	var diffDate = today.getTime() - eday.getTime();
				var dday = Math.abs( diffDate / (1000 * 60 * 60 * 24)); // 밀리세컨 * 초 * 분 * 시 = 일
				
				console.log("end date : " + eday);
				console.log("today date : " + today);
				console.log("D day : " + dday);
				$("#dday").text("D-"+parseInt(dday));
		    });
		    
		    window.onload = function(){
		    	
		    	//$("#slide").fadeIn();
		    	
		    	//1초 간격으로 실행하기
		    	setInterval(function() 
		    	{ 
					$("#slide").animate({
						"left" : "200px",
						"font-size" : "100px"
					}).animate({
						"opacity" : "0"
					}, 1000, function() 
					{
						document.location = "slide.jsp?<%=param%>";
					});		    			    		
		    		
		    	}, 5000);	
		    }
	    </script>
    </head>
    <body>
        <div id="slide" style="opacity:1; width:100%;">
            <div class="title">
                <div>
                    <p style="width: 880px;"><%=rvo.getVoName()%></p>
                </div>
                <div style="float: right; width: 100%; position:absolute; z-index: -1; transform: translate(0%, 10%);right: -350px;">
                    <img style="width:1.45in; height:1.62in;" src="./ri_1.png" />
                </div>
            </div>
            <table>
                <tr>
                    <td>채용공고명</td>
                    <td><%= rvo.getrTitle() %></td>
                </tr>
                <tr>
                    <td>주 소</td>
                    <td><%=cvo.getcAddr()!=null?cvo.getcAddr().replace(":"," "): "" %></td>
                </tr>
                <tr>
                    <td>담당업무</td>
                    <td><%=rvo.getrWorks() %></td>
                </tr>
                <tr>
                    <td>급 여</td>
					<!------------------------- 급여 형태 출력 부분 -------------------------------------------->
                    <td>
                        <span>
                        	<% 
                        	// 등록된 급여 형태를 읽어와 첫 번째 값을 PayType에 저장
                        	// [1] 만약 list의 첫 번째 값이 PayType이 "면접 후 결정"뿐일 경우 대괄호를 감싸주고, 아닐 경우 그대로 출력
                        	// [2] 급여 상한, 하한 값이 들어와있는지 여부를 체크하고 출력해줌
                        	// [3] 급여 형태가 1개가 아닐 경우, "면접 후 결정"이 존재하는 것이므로 대괄호를 둘러주고, 1개일 경우는 출력 값 없음
                        	list = rvo.getPTypeTag();
                        	String PayType = "";
                        	if(list != null){
                       		 	PayType = list.get(0);
                       		 }
                        	%>
                        	<%=PayType.equals("면접 후 결정")? "["+PayType +"]" : PayType%>
                        </span>
                        <span>
                        <% 
                        	if(rvo.getrPMin() != 0)
                        	{
                        		%>
                        		<span>
                        			<%= rvo.getrPMin()%><%=(PayType.equals("시급"))? "원" : "만원" %>
                        		</span>
                        		<%
                        	}
                        %>
                        </span>
                        <% 
                        	if(rvo.getrPMax() != 0)
                        	{
                        		%>
                        		~
                        		<span>
                        			<%= rvo.getrPMax()%><%=(PayType.equals("시급"))? "원" : "만원" %>
                        		</span>
                        		<%
                        	}
                        if(list != null){
	                        %>
	                        <span><%=(list.size()!=1)? "["+list.get(1)+"]" : ""%></span>
	                       <%
                        }
	                    %>
                    </td>
                    <!------------------------- 급여 형태 출력 부분(끝) -------------------------------------------->
                </tr>
                <%if(rvo.getrWSTime()!=null){ %>
                <tr>
                    <td>근무시간</td>
                    <td>
                    	<span><%=rvo.getrWSTime().toString().substring(0,5) %></span>
                    	~
                    	<span><%=rvo.getrWETime().toString().substring(0,5) %></span>
                    </td>
                </tr>
                <%} %>
                <tr>
                	<td>남은날짜</td>
                	<td>
                		<%
                			if(rvo.getRegularTag().equals("상시아님"))
                			{
                				%>
                				<div id="dday"></div>
                				<%
                			}
                			else
                			{
                				%>상시채용<%
                			}
                		%>

                	</td>
                </tr>
                <tr>
                    <td>기타조건</td>
                    <td>
                    <%
                    	// List 값 처리 부분 =============================
                    	HashMap<String, Object> EctType = new HashMap<String, Object>();
                    	Set<String> keys=EctType.keySet();
                    	
                    	// 해시맵 값을 받는 부분---------------------//
                    	// EctType.put(출력항목 이름, 출력할 리스트)  //
                    	EctType.put("자격증",rvo.getLicenseTag());
                    	EctType.put("학력",rvo.getEduTag());
                    	EctType.put("경력",rvo.getCareerTag());
                    	EctType.put("전공",rvo.getMajorTag());
                    	
                    	// 화면에 출력
                    	for(String key : keys){
                    		if(EctType.get(key)!=null)
                    		{
                    			list = (List) EctType.get(key);
                    			out.print(key + " : ");
                    			int listCount = 0;
                    			for(String ListValue : list)
                    			{
                    				if(ListValue.equals("경력"))
                           		 	{
                    					
                    					ListValue = "";
                    					ListValue += rvo.getrCrrMin() + "년";
                    					if(rvo.getrCrrMin()!=rvo.getrCrrMax()){
                    						ListValue += "~" + rvo.getrCrrMax() + "년";
                    					}
                    					
                           		 	}
                    				listCount++;
                    				out.print(ListValue);
                    				if(list.size() != listCount) 
                    		        {
                    		        	out.print(", ");
                    		        }
                    			}
                    			%>
	                    		<br>
	                    		<%
                    		}
                    	}
                    %>
                    <%=(rvo.getrPBonus()!=0)?"상여금 : "+rvo.getrPBonus()+"%<br>" :"" %>
                    	
                    </td>
                </tr>
            </table>
        </div>
 
    </body>
</html>