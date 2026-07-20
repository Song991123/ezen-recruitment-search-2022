var IsDuplicated = false;

// 페이지가 로드 되었을때 실행할 것들
$(function(){
	console.log('list.js가 로드되었습니다.');
	// 사업자번호 유효성 체크
	$("#cID").keyup(function(){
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
	});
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

function Search()
{
	var datas = $("#search_form").serialize();
	console.log(datas);
	var link = './com/list.jsp?type=C&' + datas 
	setDIV('.main', link);
}

function listcount(obj)
{
	var datas = $(obj).serialize();
	console.log(datas);
	var link = './com/list.jsp?type=C&' + datas 
	setDIV('.main', link);
}

function sortOption(key,value)
{
	console.log(key);
	console.log(value);
	var link = './com/list.jsp?type=C&'
	if( value === 'new' )
	{
		link += "sortCol=comNo&sortOrder=desc";
	}
	if( value === 'old')
	{
		link += "sortCol=comNo&sortOrder=asc";
	}
	if( value === 'name')
	{
		link += "sortCol=comName&sortOrder=asc";
	}
	if( value === 'name_desc')
	{
		link += "sortCol=comName&sortOrder=desc";
	}
	setDIV('.main', link);
}