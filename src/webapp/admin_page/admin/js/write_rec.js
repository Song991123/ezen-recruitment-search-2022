var IscNameCheck = true;
var IsPay = true;
var IsCrr = false;
var cNameValue = "";

// 페이지가 로드 되었을때 실행할 것들
$(function(){
	console.log('write_rec.js가 로드되었습니다.');
	$("#searchDetail :input:visible:enabled").each(function(){
		console.log("check : searchDetail");
		// input에 값이 없으면 포커스를 주고 반복문을 멈춘다
		var value = $(this).attr('class');
		if(value != null && value.match('basic'))
		{
			if($(this).val() == "") { $(this).focus(); return false; };
		}
	});
	if (document.getElementById('M')) {
		cNameValue = $("#cName").val();
	}
	else{
		IscNameCheck = false;
	}
	
	$("#cName").keyup(function(){
		IscNameCheck = false;
		$("#msg").css("display", "none");
		$("#cNo").val("");
	});
	
	// 업체명 입력에서 엔터키를 눌렀을때 호출되는 함수
	$("#cName").keypress(function(e){
		if (e.keyCode == 13)
		{
			CheckCompany();
		}
	});

	if($("#rCrr_C").is(":checked") == false){
		$("#rCrr_Mn").val("0");
		$("#rCrr_Mn").attr("disabled", true);
		$("#rCrr_Mx").val("0");
		$("#rCrr_Mx").attr("disabled", true);
		IsCrr=false;
	}
	
	if($("#rPType_value_C").is(":selected") ==true)
	{
		$("#rPMin").val("0");
		$("#rPMin").attr("disabled", true);
		$("#rPMax").val("0");
		$("#rPMax").attr("disabled", true);
		$("#rPBonus").val("0");
		$("#rPBonus").attr("disabled", true);
		IsPay = false;
	}
	
	$("#rPType").change(function(){
		if(this.value == "C"){
			$("#rPMin").val("0");
			$("#rPMin").attr("disabled", true);
			$("#rPMax").val("0");
			$("#rPMax").attr("disabled", true);
			$("#rPBonus").val("0");
			$("#rPBonus").attr("disabled", true);
			IsPay = false;
		}
		else{
			$("#rPMin").attr("disabled", false);
			$("#rPMax").attr("disabled", false);
			$("#rPBonus").attr("disabled", false);
			IsPay = true;
		}
	});
	$('#rCrr_C').click(function(){
		if($('#rCrr_C').is(':checked')){
			$("#rCrr_Mn").attr("disabled", false);
			$("#rCrr_Mx").attr("disabled", false);
			IsCrr = true;
		}
		else{
			$("#rCrr_Mn").val("0");
			$("#rCrr_Mn").attr("disabled", true);
			$("#rCrr_Mx").val("0");
			$("#rCrr_Mx").attr("disabled", true);
			IsCrr = false;
		}
	});
	
	// 전화번호 자동 하이픈 넣기
	$("#rMTel").keyup(function(){
		// 자동으로 하이픈 넣기
		$("#rMTel").val(autoHypen($("#rMTel").val()));
	});
});

function DoDelete()
{
	if(confirm("삭제는 되돌릴수 없습니다 \n삭제하시겠습니까?") !=1 )
	{
		return false;
	}
	var datas = $("#recruit_form").serializeArray();
	/*console.log(datas);*/
	$.ajax({
		type : "POST",
		url	 : "./rec/delete.jsp",
		data : datas,
		dataType: "json",
		success : function(data)
		{
			alert("삭제되었습니다");
			console.log(data.result);
			var str = './rec/list.jsp?type=R';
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
			alert("삭제하지 못했습니다.");
		}
	});
}


function autoHypen(str){
	str = str.replace(/[^0-9]/g,'');
	var result ='';
	if( str.length < 4 ){
		return str;
	}else if( str.length < 8 ){
		result += str.substr(0,3);
		result += "-";
		result += str.substr(3);
		return result;
	}else {
		result += str.substr(0,3);
		result += "-";
		result += str.substr(3,4);
		result += "-";
		result += str.substr(7);
		return result;
	}
}

// 업체 정보를 검색한다
// 채용 알선 정보 등록시에, 등록된 업체를 찾아 설정한다
function CheckCompany()
{
	// 업체명 입력값을 json화 한다
	var datas = $("#cName").serialize();
	$("#msg").css("display", "none");
	/*console.log(datas);*/
	$.ajax({
		type : "POST",
		url	 : "./rec/checkCom.jsp",
		data : datas,
		dataType: "json",
		success : function(data)
		{
			console.log(data.result);
			console.log(data.cNo);
			if(data.result == "OK")
			{
				$("#cNo").val(data.cNo);
				$("#msg").html("업체가 확인되었습니다");
				$("#msg").toggle();
				IscNameCheck = true;
			}else
			{
				$("#msg").html("업체가 확인되지 못했습니다");
				$("#msg").toggle();
				$("#cName").val(cNameValue).focus();
			}
		},
		complete : function(data)
		{
			//alert("DONE");
		},
		error : function(data)
		{
			$("#msg").html("업체가 확인되지 못했습니다.");
			$("#cName").val(cNameValue).focus();
			$("#msg").toggle();
		}
	});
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
	$("#rCate").val("A").prop("selected", true);
	$("#rPType").val("B").prop("selected", true);
	$("#rMil_0").prop('checked',true);
}

// 등록하기 버튼을 눌렀을때
function DoSubmit(mode)
{
	var flag = true;
	if(IscNameCheck == false)
	{
		alert("확인되지 않은 사업자명입니다.");
		$("#cName").val(cNameValue).focus();
		flag = false;
		return false;
	}
	if($("#rMTel").val()!= "" && $("#rMTel").val().length != 13)
	{
		alert("잘못된 전화번호입니다.");
		$("#rMTel").val("").focus();
		flag = false;
		return false;
	}
	// 입력 값이 모두 있는지 확인
	$("#searchDetail :input:visible:enabled").each(function(){
		console.log("call : DoSubmit()");
		// input에 값이 없으면 포커스를 주고 반복문을 멈춘다
		var value = $(this).attr('class');
		if(value != null && value.match('basic'))
		{
			if($(this).val() == "")
			{
				alert($(this).parent('div').children('div :first').text().trim() + "에 값이 없습니다.");
				$(this).focus();
				flag = false;
				return false;
			}
		}
	});
	if(flag)
	{
		if(IsCrr && ($("#rCrr_Mn").val()=="0"||$("#rCrr_Mn").val()=="")){
			alert("경력에 값이 없습니다.");
			$("#rCrr_Mn").focus();
			flag = false;
			return false;
		}
		else if(IsCrr && ($("#rCrr_Mx").val()=="0"||$("#rCrr_Mx").val()=="")){
			alert("경력에 값이 없습니다.");
			$("#rCrr_Mx").focus();
			flag = false;
			return false;
		}
		else if(IsPay && $("#rPMin").val()=="0"||(IsPay && $("#rPMin").val()=="")){
			alert("급여(*)에 값이 없습니다.");
			$("#rPMin").focus();
			flag = false;
			return false;
		}
		else if((IsPay && $("#rPMax").val()=="0")||(IsPay && $("#rPMin").val()=="")){
			alert("급여(*)에 값이 없습니다.");
			$("#rPMax").focus();
			flag = false;
			return false;
		}
		$("#searchDetail :input:visible:enabled").each(function(){
			console.log("call : DoSubmit()");
			// input에 값이 없으면 포커스를 주고 반복문을 멈춘다
			var value = $(this).attr('class');
			if(value != null && value.match('SBasic'))
			{
				
				if(this.name == "rEDate" && $("#rRegular").is(":checked"))
				{
				}
				else if($(this).val() == "")
				{
					alert($(this).parent('div').children('div :first').text().trim() + "에 값이 없습니다.");
					$(this).focus();
					flag = false;
					return false;
				}
				
			}
		});
	}
	if(flag!=false)
	{
		if(mode == "W") DoWrite();			// 작성하기
		if(mode == "M") DoModify();			// 수정하기
	}
}

function DoWrite()
{
	var datas = $("#recruit_form").serializeArray();
	console.log(datas);
	$.ajax({
		type : "POST",
		url	 : "./rec/writeok.jsp",
		data : datas,
		dataType: "json",
		success : function(data)
		{
			console.log(data.result);
			console.log(data.lastNo);
			var str = './rec/view.jsp?rNo=' + data.lastNo;
			if(data.result == "OK")
			{
				setDIV('.main', str);
			}
		}
	});
}
function DoModify()
{
	var datas = $("#recruit_form").serializeArray();
	$.ajax({
		type : "POST",
		url	 : "./rec/modifyok.jsp",
		data : datas,
		dataType: "json",
		success : function(data)
		{
			console.log(data.result);
			console.log(data.rNo);
			var str = './rec/view.jsp?rNo=' + data.rNo;
			if(data.result == "OK")
			{
				setDIV('.main', str);
			}
		}
	});
}

function SetClose()
{
	var datas = $("#rNo").serializeArray();
	var link  = $("#link").val();
	console.log('datsa : ', datas);
	console.log('link : ', link);	
	$.ajax({
		type : "POST",
		url	 : "./rec/close.jsp",
		data : datas,
		dataType: "json",
		success : function(data)
		{
			console.log(data.result);
			var str = './rec/list.jsp?type=R&' + link;
			if(data.result == "OK")
			{
				setDIV('.main', str);
			}
		}
	});
}

function append(obj)
{
	// + 버튼 왼쪽(앞)의 input을 복사한다
	var object = $(obj).prev().clone();
	// 기존 인풋의 벨류를 리셋한다
	$(obj).prev().val("");
	// 복사된 객체의 id속성을 불러와 name속성을 추가한다
	object.attr("name", object.attr("id"));
	// 정렬을 위한 div를 추가한다
	$(obj).parent().parent().append('<span><div class="fmKey R06"></div>')
	// 복사된 객체와, - 버튼을 추가한다
	$(obj).parent().parent().children().last().append(object).append('<div class="btn ezen silver ML1" onclick="destory($(this))">-</div><br></span>');
}

function destory(obj)
{
	$(obj).parent().remove();
}