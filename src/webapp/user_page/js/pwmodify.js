$(function(){
	$("#user_pw").focus();
});

function DoChPassword(){
	if($("#user_pw").val() == "")
	{
		alert("비밀번호를 입력해주세요");
		$("#user_pw").focus();
		return;	
	}
	if($("#new_pw").val() == "")
	{
		alert("새 비밀번호를 입력해주세요");
		$("#new_pw").focus();
		return;	
	}
	if($("#new_pw_Check").val() == "")
	{
		alert("새 비밀번호 확인란이 비었습니다.");
		$("#new_pw").focus();
		return;	
	}
	if( $("#new_pw").val() != $("#new_pw_Check").val())
	{
		alert("변경할 비밀번호가 확인되지 않았습니다.");
		$("#new_pw_Check").val("");
		$("#new_pw").val("");
		$("#new_pw_Check").focus();
		return;				
	}
	ChPassword();
}
function ChPassword(){
	var datas = $("#changePW").serializeArray();
	$.ajax({
		type : "POST",
		url	 : "./login/modifyok.jsp",
		data : datas,
		dataType: "json",
		success : function(data)
		{
			console.log(data.result);
			if(data.result == "OK")
			{
				alert("비밀번호가 변경되었습니다.");
				document.location = "../index.html";
			}
			if(data.result == "PW_NOT_MATCH")
			{
				alert("비밀번호가 일치하지 않습니다.");
				document.changePW.reset();
			}
			if(data.result == "PW_CHANGE_FAIL")
			{
				alert("비밀번호 변경에 실패하였습니다.");
				document.changePW.reset();
			}
		},
		error : function(data)
		{
			alert("비밀번호 변경 오류");
			document.changePW.reset();
		}
	});
}