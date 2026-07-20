var IsDuplicated = false;
var cIDValue = "";
var IscIDflag = true;

// 페이지가 로드 되었을때 실행할 것들
$(function(){
	console.log('write.js가 로드되었습니다.');
	$("#searchDetail :input:visible:enabled").each(function(){
		// input에 값이 없으면 포커스를 주고 반복문을 멈춘다
		if($(this).val() == "") { $(this).focus(); return false; };
	});
	// 사업자번호 유효성 체크
	$("#cID").keyup(function(){
		IscIDflag = false;
		// 메세지 가리기
		$("#msg").css("display", "none");
		// 자동으로 하이픈 넣기
		$("#cID").val(autoHypen($("#cID").val()));
		//유효성 체크
		var str = $("#cID").val();
		if(strCheck(str,'id'))
		{
			// 메세지 표시
			$("#msg").toggle();
			$("#msg").html('유효한 형식입니다.');
		}
		if(cIDValue != "" && cIDValue == $("#cID").val())
		{
			IscIDflag = true;
		}
	});
	if (document.getElementById('M')) {
		cIDValue = $("#cID").val();
	}
	else{
		IscIDflag = false;
	}
});

function autoHypen(str){
	str = str.replace(/[^0-9]/g,'');
	var result ='';
	if( str.length < 4 ){
		return str;
	}else if( str.length < 6 ){
		result += str.substr(0,3);
		result += "-";
		result += str.substr(3);
		return result;
	}else {
		result += str.substr(0,3);
		result += "-";
		result += str.substr(3,2);
		result += "-";
		result += str.substr(5);
		return result;
	}
}

function strCheck(str, type){
	var REGEX = {
		//비밀번호는 영어 숫자, 특문을 포함한 8~16자
		PW_RULE: /^(?=.*[a-zA-Z])((?=.*\d)(?=.*\W)).{8,16}$/,
		//사업자번호는 숫자3자리 하이픈 숫자 2자리 하이픈 숫자 5자리
		ID_RULE: /^\d{3}-\d{2}-\d{5}$/
	};

	if (type === "pw") {
		return REGEX.PW_RULE.test(str);
	} else if (type === "id") {
		return REGEX.ID_RULE.test(str);
	} else {
		return false;
	}
}

function SetClear()
{
	// 입력 값을 모두 초기화
	$("#searchDetail :input:visible:enabled").each(function(){
		if( $(this).attr("type") != "checkbox") { $(this).val(''); }
	});
	// 체크박스 초기화
	$(':checkbox:checked').prop('checked',false);
	$(':radio:checked').prop('checked',false);
}

// 등록하기 버튼을 눌렀을때
function DoSubmit(mode)
{
	var flag = true;
	// 입력 값이 모두 있는지 확인
	$("#searchDetail :input:visible:enabled").each(function(){
		// input에 값이 없으면 포커스를 주고 반복문을 멈춘다
		if($(this).val() == "")
		{
			alert($(this).parent().children(':first').text() + "에 값이 없습니다.");
			$(this).focus();
			flag = false;
			return false;
		};
	});
	if(IscIDflag == false)
	{
		alert("사업자 중복검사를 해주시기 바랍니다.");
		return false;
	}
	if(flag!=false)
	{
		if(mode == "W") DoWrite();			// 작성하기
		if(mode == "M") DoModify();			// 수정하기
	}
}

function DoWrite()
{
	var datas = $("#search").serializeArray();
	$.ajax({
		type : "POST",
		url	 : "./com/writeok.jsp?type=C",
		data : datas,
		dataType: "json",
		success : function(data)
		{
			console.log(data.result);
			console.log(data.lastNo);
			var str = './com/view.jsp?cNo=' + data.lastNo;
			if(data.result == "OK")
			{
				setDIV('.main', str);
			}
		},
		complete : function(data)
		{
			//alert("DONE");
		},
		error : function(data)
		{
			alert("등록하지 못했습니다.");
		}
	});
}
function DoModify()
{
	var datas = $("#search").serializeArray();
	$.ajax({
		type : "POST",
		url	 : "./com/modifyok.jsp?type=C",
		data : datas,
		dataType: "json",
		success : function(data)
		{
			console.log(data.result);
			console.log(data.cNo);
			var str = './com/view.jsp?cNo=' + data.cNo;
			if(data.result == "OK")
			{
				setDIV('.main', str);
			}
		},
		complete : function(data)
		{
			//alert("DONE");
		},
		error : function(data)
		{
			alert("수정하지 못했습니다.");
		}
	});
}

function DoDelete()
{
	if(confirm("삭제는 되돌릴수 없습니다 \n삭제하시겠습니까? \n알선정보가 남아있으면 삭제되지 않습니다") !=1 )
	{
		return false;
	}
	var datas = $("#search").serializeArray();
	/*console.log(datas);*/
	$.ajax({
		type : "POST",
		url	 : "./com/delete.jsp",
		data : datas,
		dataType: "json",
		success : function(data)
		{
			console.log(data.result);
			if(data.result == "OK")
			{
				alert("삭제되었습니다");
				var str = './com/list.jsp?type=C';
				setDIV('.main', str);
			}
			if(data.result == "ERROR")
			{
				alert("삭제하지 못했습니다.");
			}
		},
		complete : function(data)
		{
			//alert("DONE");
		},
		error : function(data)
		{
			alert("삭제하지 못했습니다.");
		}
	});
}

function CheckCID(mode)
{

	if($("#cID").val().length != 12)
	{
		$("#msg").html("잘못된 사업자번호입니다.");
		$("#msg").toggle();
		$("#cID").val(cIDValue).focus();
		if(mode == "M") IscIDflag = true;
		return false;
	}
	if(IscIDflag)
	{
		$("#msg").html("이미 확인된 사업자번호입니다.");
		$("#msg").toggle();
		
		return false;
	}

	// 사업자번호 입력값을 json화 한다
	var datas = $("#cID").serialize();
	$("#msg").css("display", "none");
	
	$.ajax({
		type : "POST",
		url	 : "./com/checkCID.jsp",
		data : datas,
		dataType: "json",
		success : function(data)
		{
			console.log(data.result);
			if(data.result == "OK")
			{
				$("#msg").html("사용 가능한 사업자번호입니다.");
				$("#msg").toggle();
				IscIDflag = true;
			}else if(data.result == "OVERLAP")
			{
				$("#msg").html("중복된 사업자번호입니다.");
				$("#msg").toggle();
				$("#cID").val(cIDValue).focus();
				if(mode == "M") IscIDflag = true;
			}
			else
			{
				$("#msg").html("사업자번호가 확인되지 못했습니다.");
				$("#msg").toggle();
				$("#cID").val(cIDValue).focus();
				if(mode == "M") IscIDflag = true;
			}
		},
		complete : function(data)
		{
			//alert("DONE");
		},
		error : function(data)
		{
			$("#msg").html("사업자번호가 확인되지 못했습니다.");
			$("#msg").toggle();
			$("#cID").val(cIDValue).focus();
			if(mode == "M") IscIDflag = true;
		}
	});
}

/*/ keyName 이라는 이름의 key 에 objectData 이름의 객체 데이터를 세션에 저장
sessionStorage.setItem(keyName, JSON.stringify(objectData));

// keyName 이름의 String 을 가져와 JSON 형태로 다시 Parse 진행
JSON.parse(sessionStorage.getItem(keyName));*/