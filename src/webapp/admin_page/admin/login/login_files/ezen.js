/*
/ 게시판 관련 스크립트
*/
function goBoardPage(page) {
	$("#fmPaging input[name=pg]").val(page);
	$("#fmPaging").submit();
}
function goBoardSearch() {
	var sw = $("#fmPaging input[name=sw]").val();
	if (checkSearchWord(sw)) {
		$("#fmPaging input[name=pg]").val(1);
		$("#fmPaging").submit();
	} else {
		$("#fmPaging input[name=sw]").focus();
	}
}
function goBoardList() {
	$("#fmPaging input[name=sf]").val("");
	$("#fmPaging input[name=sw]").val("");
	$("#fmPaging input[name=pg]").val("1");
	$("#fmPaging").submit();
}
function goBackList(listPageUrl) {
	$("#fmPaging").attr("target", "_self");
	$("#fmPaging").attr("method", "get");
	if (listPageUrl) {
		$("#fmPaging").attr("action", listPageUrl);
	} else {
		$("#fmPaging").attr("action", location.pathname.replace(/view.asp/gim, "list.asp"));
	}
	$("#fmPaging").submit();
}
function changeBoardSearchCategory(objSelect) {
	$("#fmPaging input[name=sc]").val(objSelect.value);
	$("#fmPaging input[name=sf]").val("");
	$("#fmPaging input[name=sw]").val("");
	$("#fmPaging input[name=pg]").val("1");
	$("#fmPaging").submit();
}
function readContent(idx, readPageUrl) {
	$("#fmRead input[name=idx]").val(idx);
	$("#fmRead").attr("target", "_self");
	$("#fmRead").attr("method", "get");
	if (readPageUrl) {
		$("#fmRead").attr("action", readPageUrl);
	} else {
		$("#fmRead").attr("action", location.pathname.replace(/list.asp/gim, "view.asp"));
	}
	$("#fmRead").submit();
}
function updateContent(idx, updatePageUrl) {
	$("#fmRead input[name=idx]").val(idx);
	$("#fmRead").attr("target", "_self");
	$("#fmRead").attr("method", "get");
	$("#fmRead").attr("action", updatePageUrl);
	$("#fmRead").submit();
}
function writeContent(writePageUrl) {
	$("#fmPaging").attr("target", "_self");
	$("#fmPaging").attr("method", "get");
	if (writePageUrl) {
		$("#fmPaging").attr("action", writePageUrl);
	} else {
		$("#fmPaging").attr("action", location.pathname.replace(/view.asp/gim, "write.asp"));
	}
	$("#fmPaging").submit();
}
function deleteContent(idx, deleteActionUrl) {
	if (confirm("정말 삭제하시겠습니까?")) {
		$("#fmDelete input[name=idx]").val(idx);
		$("#fmDelete").attr("target", "_targetIframe");
		$("#fmDelete").attr("method", "post");
		$("#fmDelete").attr("action", deleteActionUrl);
		$("#fmDelete").submit();
	}
}
function completeAction(elName, work, errorNumber, errorDescription, pageUrl, functionName) {
	if (errorNumber != "0") {
		failAction(elName, work, errorNumber, errorDescription)
	} else {
		successAction(elName, work, pageUrl, functionName);
	}
}
function successAction(elName, work, pageUrl, functionName) {
	if (elName && work) {
		try {
			if (parent) {
				parent.hideProcessImage();
				parent.popupAlertLayer(elName + (elName.hasFinalConsonant()? "이" : "가") + " " + work + "되었습니다.", function(){
					successLocation(work,functionName);
				}, 5000);
			} else {
				hideProcessImage();
				popupAlertLayer(elName + (elName.hasFinalConsonant()? "이" : "가") + " " + work + "되었습니다.", function(){
					successLocation(work,functionName);
				}, 5000);
			}
		} catch(e) {console.log('e: ', e);}
	}
}
function successLocation(work,functionName){
	if (parent) {
		if (functionName) {
			eval("parent." + functionName + "();");
		} else if (work == "등록") {
			parent.goBackList(pageUrl);
		} else if (work == "삭제") {
			parent.goBackList(pageUrl);
		} else if (pageUrl != "") {
			parent.location.href = pageUrl;
		}
	} else {
		if (functionName) {
			eval(functionName + "();");
		} else if (work == "등록") {
			goBackList(pageUrl);
		} else if (work == "삭제") {
			goBackList(pageUrl);
		} else if (pageUrl != "") {
			location.href = pageUrl;
		}
	}
}
function failAction(elName, work, errorNumber, errorDescription) {
	if (elName && work) {
		try {
			if (parent) {
				parent.popupAlertLayer(elName + " " + work + " 중 오류가 발생하였습니다. 오류번호 : " + errorNumber + " 오류내용 : " + errorDescription, function(){
					parent.hideProcessImage();
				}, 5000);
			} else {
				popupAlertLayer(elName + " " + work + " 중 오류가 발생하였습니다. 오류번호 : " + errorNumber + " 오류내용 : " + errorDescription, function(){
					hideProcessImage();
				}, 5000);
			}
		} catch(e) {console.log('e: ', e);}
	}
}