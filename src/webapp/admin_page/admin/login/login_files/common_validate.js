/**
 * Common Javascript 1.0
 * require Jquery
 */
/**
 * Minified by jsDelivr using UglifyJS v3.4.4.
 * Original file: /npm/js-cookie@2.2.0/src/js.cookie.js
 * 
 * Do NOT use SRI with dynamically generated files! More information: https://www.jsdelivr.com/using-sri-with-dynamic-files
 */
!function(e){var n=!1;if("function"==typeof define&&define.amd&&(define(e),n=!0),"object"==typeof exports&&(module.exports=e(),n=!0),!n){var o=window.Cookies,t=window.Cookies=e();t.noConflict=function(){return window.Cookies=o,t}}}(function(){function g(){for(var e=0,n={};e<arguments.length;e++){var o=arguments[e];for(var t in o)n[t]=o[t]}return n}return function e(l){function C(e,n,o){var t;if("undefined"!=typeof document){if(1<arguments.length){if("number"==typeof(o=g({path:"/"},C.defaults,o)).expires){var r=new Date;r.setMilliseconds(r.getMilliseconds()+864e5*o.expires),o.expires=r}o.expires=o.expires?o.expires.toUTCString():"";try{t=JSON.stringify(n),/^[\{\[]/.test(t)&&(n=t)}catch(e){}n=l.write?l.write(n,e):encodeURIComponent(String(n)).replace(/%(23|24|26|2B|3A|3C|3E|3D|2F|3F|40|5B|5D|5E|60|7B|7D|7C)/g,decodeURIComponent),e=(e=(e=encodeURIComponent(String(e))).replace(/%(23|24|26|2B|5E|60|7C)/g,decodeURIComponent)).replace(/[\(\)]/g,escape);var i="";for(var c in o)o[c]&&(i+="; "+c,!0!==o[c]&&(i+="="+o[c]));return document.cookie=e+"="+n+i}e||(t={});for(var a=document.cookie?document.cookie.split("; "):[],s=/(%[0-9A-Z]{2})+/g,f=0;f<a.length;f++){var p=a[f].split("="),d=p.slice(1).join("=");this.json||'"'!==d.charAt(0)||(d=d.slice(1,-1));try{var u=p[0].replace(s,decodeURIComponent);if(d=l.read?l.read(d,u):l(d,u)||d.replace(s,decodeURIComponent),this.json)try{d=JSON.parse(d)}catch(e){}if(e===u){t=d;break}e||(t[u]=d)}catch(e){}}return t}}return(C.set=C).get=function(e){return C.call(C,e)},C.getJSON=function(){return C.apply({json:!0},[].slice.call(arguments))},C.defaults={},C.remove=function(e,n){C(e,"",g(n,{expires:-1}))},C.withConverter=e,C}(function(){})});
/*! https://mths.be/utf8js v3.0.0 by @mathias */
;(function(root) {
	var stringFromCharCode = String.fromCharCode;
	// Taken from https://mths.be/punycode
	function ucs2decode(string) {
		var output = [];
		var counter = 0;
		var length = string.length;
		var value;
		var extra;
		while (counter < length) {
			value = string.charCodeAt(counter++);
			if (value >= 0xD800 && value <= 0xDBFF && counter < length) {
				// high surrogate, and there is a next character
				extra = string.charCodeAt(counter++);
				if ((extra & 0xFC00) == 0xDC00) { // low surrogate
					output.push(((value & 0x3FF) << 10) + (extra & 0x3FF) + 0x10000);
				} else {
					// unmatched surrogate; only append this code unit, in case the next
					// code unit is the high surrogate of a surrogate pair
					output.push(value);
					counter--;
				}
			} else {
				output.push(value);
			}
		}
		return output;
	}
	function ucs2encode(array) {
		var length = array.length;
		var index = -1;
		var value;
		var output = '';
		while (++index < length) {
			value = array[index];
			if (value > 0xFFFF) {
				value -= 0x10000;
				output += stringFromCharCode(value >>> 10 & 0x3FF | 0xD800);
				value = 0xDC00 | value & 0x3FF;
			}
			output += stringFromCharCode(value);
		}
		return output;
	}
	function checkScalarValue(codePoint) {
		if (codePoint >= 0xD800 && codePoint <= 0xDFFF) {
			throw Error(
				'Lone surrogate U+' + codePoint.toString(16).toUpperCase() +
				' is not a scalar value'
			);
		}
	}
	function createByte(codePoint, shift) {
		return stringFromCharCode(((codePoint >> shift) & 0x3F) | 0x80);
	}
	function encodeCodePoint(codePoint) {
		if ((codePoint & 0xFFFFFF80) == 0) { // 1-byte sequence
			return stringFromCharCode(codePoint);
		}
		var symbol = '';
		if ((codePoint & 0xFFFFF800) == 0) { // 2-byte sequence
			symbol = stringFromCharCode(((codePoint >> 6) & 0x1F) | 0xC0);
		}
		else if ((codePoint & 0xFFFF0000) == 0) { // 3-byte sequence
			checkScalarValue(codePoint);
			symbol = stringFromCharCode(((codePoint >> 12) & 0x0F) | 0xE0);
			symbol += createByte(codePoint, 6);
		}
		else if ((codePoint & 0xFFE00000) == 0) { // 4-byte sequence
			symbol = stringFromCharCode(((codePoint >> 18) & 0x07) | 0xF0);
			symbol += createByte(codePoint, 12);
			symbol += createByte(codePoint, 6);
		}
		symbol += stringFromCharCode((codePoint & 0x3F) | 0x80);
		return symbol;
	}
	function utf8encode(string) {
		var codePoints = ucs2decode(string);
		var length = codePoints.length;
		var index = -1;
		var codePoint;
		var byteString = '';
		while (++index < length) {
			codePoint = codePoints[index];
			byteString += encodeCodePoint(codePoint);
		}
		return byteString;
	}
	function readContinuationByte() {
		if (byteIndex >= byteCount) {
			throw Error('Invalid byte index');
		}

		var continuationByte = byteArray[byteIndex] & 0xFF;
		byteIndex++;

		if ((continuationByte & 0xC0) == 0x80) {
			return continuationByte & 0x3F;
		}

		// If we end up here, it’s not a continuation byte
		throw Error('Invalid continuation byte');
	}

	function decodeSymbol() {
		var byte1;
		var byte2;
		var byte3;
		var byte4;
		var codePoint;

		if (byteIndex > byteCount) {
			throw Error('Invalid byte index');
		}

		if (byteIndex == byteCount) {
			return false;
		}

		// Read first byte
		byte1 = byteArray[byteIndex] & 0xFF;
		byteIndex++;

		// 1-byte sequence (no continuation bytes)
		if ((byte1 & 0x80) == 0) {
			return byte1;
		}

		// 2-byte sequence
		if ((byte1 & 0xE0) == 0xC0) {
			byte2 = readContinuationByte();
			codePoint = ((byte1 & 0x1F) << 6) | byte2;
			if (codePoint >= 0x80) {
				return codePoint;
			} else {
				throw Error('Invalid continuation byte');
			}
		}

		// 3-byte sequence (may include unpaired surrogates)
		if ((byte1 & 0xF0) == 0xE0) {
			byte2 = readContinuationByte();
			byte3 = readContinuationByte();
			codePoint = ((byte1 & 0x0F) << 12) | (byte2 << 6) | byte3;
			if (codePoint >= 0x0800) {
				checkScalarValue(codePoint);
				return codePoint;
			} else {
				throw Error('Invalid continuation byte');
			}
		}

		// 4-byte sequence
		if ((byte1 & 0xF8) == 0xF0) {
			byte2 = readContinuationByte();
			byte3 = readContinuationByte();
			byte4 = readContinuationByte();
			codePoint = ((byte1 & 0x07) << 0x12) | (byte2 << 0x0C) |
				(byte3 << 0x06) | byte4;
			if (codePoint >= 0x010000 && codePoint <= 0x10FFFF) {
				return codePoint;
			}
		}

		throw Error('Invalid UTF-8 detected');
	}

	var byteArray;
	var byteCount;
	var byteIndex;
	function utf8decode(byteString) {
		byteArray = ucs2decode(byteString);
		byteCount = byteArray.length;
		byteIndex = 0;
		var codePoints = [];
		var tmp;
		while ((tmp = decodeSymbol()) !== false) {
			codePoints.push(tmp);
		}
		return ucs2encode(codePoints);
	}

	/*--------------------------------------------------------------------------*/

	root.version = '3.0.0';
	root.encode = utf8encode;
	root.decode = utf8decode;

}(typeof exports === 'undefined' ? this.utf8 = {} : exports));

if (!String.prototype.startsWith) {
	String.prototype.startsWith = function(search, pos) {
		return this.substr(!pos || pos < 0 ? 0 : +pos, search.length) === search;
	};
}
$(function() {
	init();
});
jQuery.fn.autolink = function () {
	return this.each( function(){
		var re = /((http|https|ftp):\/\/[\w?=&.\/-;#~%-]+(?![\w\s?&.\/;#~%"=-]*>))/g;
		$(this).html( $(this).html().replace(re, '<a href="$1">$1</a> ') );
	});
}
jQuery.fn.center = function () {
	this.css("position","absolute");
	this.css("top", Math.max(0, (($(window).height() - $(this).outerHeight()) / 2) + $(window).scrollTop()) + "px");
	this.css("left", Math.max(0, (($(window).width() - $(this).outerWidth()) / 2) + $(window).scrollLeft()) + "px");
	this.css("display","block");
	return this;
}
jQuery.fn.serializeObject = function() { 
	var obj = null;
	try {
		if(this[0].tagName && this[0].tagName.toUpperCase() == "FORM" ) {
			var arr = this.serializeArray();
			if(arr){ obj = {};
			jQuery.each(arr, function() {
				obj[this.name] = this.value; });
			}
		}
	}catch(e) { 
		alert(e.message);
	}finally {}
	return obj;
}
String.prototype.hasFinalConsonant = function(s) {
	s = this != window ? this : s;
	var sTmp = s.substr(s.length - 1);
	return ((sTmp.charCodeAt(0) - 16) % 28 != 0);
}
String.prototype.bytes = function(s) {
	s = this != window ? this : s;
	if (s == null || s.length == 0) {
		return 0;
	}
	var len = 0;
	for(var j=0; j<s.length; j++) {
		var chr = s.charAt(j);
		len += (chr.charCodeAt() > 128) ? 2 : 1;
	}
	return len;
}
String.prototype.utf8Bytes = function(s) {
	s = this != window ? this : s;
	if (s == null || s.length == 0) {
		return 0;
	}
	var len = 0;
	for(var j=0; j<s.length; j++) {
		var chr = s.charAt(j);
		if (chr == null || chr.length == 0) {
			len += 0;
			continue;
		}
		var charCode = chr.charCodeAt(0);
		if (charCode <= 0x00007F) {
			len += 1;
		} else if (charCode <= 0x0007FF) {
			len += 2;
		} else if (charCode <= 0x00FFFF) {
			len += 3;
		} else {
			len += 4;
		}
	}
	return len;
}
String.prototype.string = function(len){var s = '', i = 0; while (i++ < len) { s += this; } return s;}
String.prototype.zf = function(len){return "0".string(len - this.length) + this;}
Number.prototype.zf = function(len){return this.toString().zf(len);}
Date.prototype.format = function(f) {
	if (!this.valueOf()) return " ";
	var weekName = ["일요일", "월요일", "화요일", "수요일", "목요일", "금요일", "토요일"];
	var d = this;
	return f.replace(/(yyyy|yy|MM|dd|E|hh|mm|ss|a\/p)/gi, function($1) {
		switch ($1) {
			case "yyyy": return d.getFullYear();
			case "yy": return (d.getFullYear() % 1000).zf(2);
			case "MM": return (d.getMonth() + 1).zf(2);
			case "dd": return d.getDate().zf(2);
			case "E": return weekName[d.getDay()];
			case "HH": return d.getHours().zf(2);
			case "hh": return ((h = d.getHours() % 12) ? h : 12).zf(2);
			case "mm": return d.getMinutes().zf(2);
			case "ss": return d.getSeconds().zf(2);
			case "a/p": return d.getHours() < 12 ? "오전" : "오후";
			default: return $1;
		}
	});
}
var StringUtils = {
	containsCharsOnly: function(s,chars) {
		for (var inx = 0; inx < s.length; inx++) {
			if (chars.indexOf(s.charAt(inx)) == -1)
				return false;
		}
		return true;
	},
	isNotEmpty: function(s) {
		var obj = String(s);
		if (obj == null || obj == undefined || obj == 'null' || obj == 'undefined' || obj == '') {
			return false;
		} else {
			return true;
		}
	},
	isEmpty: function(s) {
		return !StringUtils.isNotEmpty(s);
	},
	isValidId: function(s, min, max) {
		if (!min) min = 4;
		if (!max) max = 12;
		var p = new RegExp( '^[a-z]+[a-z0-9]{' + min +',' + max +'}$', 'g' );
		return p.test(s);
	},
	isValidPw: function(s, min, max) {
		if (!min) min = 6;
		if (!max) max = 20;
		var p = /^(?=.*[a-zA-Z])((?=.*\d)|(?=.*\W)).{6,20}$/g;
		return p.test(s);
	},
	isEmail: function(s) {
		var p = /^[0-9a-zA-Z]([-_\.]?[0-9a-zA-Z])*@[0-9a-zA-Z]([-_\.]?[0-9a-zA-Z])*\.[a-zA-Z]{2,4}$/i;
		return p.test(s);
	},
	isPhone: function(s) {
		var p = /(\d{3}).*(\d{3}).*(\d{4})/;
		return p.test(s);
	},
	isTelNumber: function(s) {
		var p = /^\d{2,3}-\d{3,4}-\d{4}$/;
		return p.test(s);
	},
	isOnlyTelNumber: function(s) {
		var p = /^\d{9,11}$/;
		return p.test(s);
	},
	isOnlyCompanyTelNumber: function(s) {
		var p = /^\d{8,11}$/;
		return p.test(s);
	},
	isMobileNumber: function(s) {
		var p = /^01([0|1|6|7|8|9]?)-?([0-9]{3,4})-?([0-9]{4})$/;
		return p.test(s);
	},
	isOnlyMobileNumber: function(s) {
		var p = /^01([0|1|6|7|8|9]?)?([0-9]{3,4})?([0-9]{4})$/;
		return p.test(s);
	},
	isInteger : function(s) {
		var p = /^[0-9]+$/;
		return p.test(s);
	},
	isCommaInteger: function(s) {
		s = s.replace(/,/g,'');
		var p = /^[0-9]+$/;
		return p.test(s);
	},
	isFloatNumber: function(s) {
		var chars = ".0123456789";
		return StringUtils.containsCharsOnly(s,chars);
	},
	isAlpha : function(s) {
		var p = /^[a-zA-Z]+$/;
		return p.test(s);
	},
	isCapitalAlpha : function(s) {
		var p = /^[A-Z]+$/;
		return p.test(s);
	},
	isSmallAlpha : function(s) {
		var p = /^[a-z]+$/;
		return p.test(s);
	},
	isAlphaNumeric : function(s) {
		var p = /^[a-zA-Z0-9]+$/;
		return p.test(s);
	},
	isSmallAlphaNumeric : function(s) {
		var p = /^[a-z0-9]+$/;
		return p.test(s);
	},
	isDomain: function(s) {
		var p = /^((\w|[\-\.])+)\.([A-Za-z가-힣]+)$/;
		return p.test(s);
	},
	isUrl: function(s) {
		var p = /^(https?\:\/\/)?((?:[a-z가-힣\d\-]{1,}\.)+[a-z가-힣]{1,})(:\d{1,5})?(\/[^\?]*)?(\?.+)?$/i;
		return p.test(s);
	},
	isResidentSsn: function(s) {
		s = s.replace(/-/g,'');
		if (s.length != 13) {
			return false;
		}
		var checkSum = 0;
		for(var i=0; i<12; i++) checkSum += ((s.substr(i,1)>>0)*((i%8)+2));
		return (11-(checkSum%11))%10 == s.substr(12,1);
	},
	isForeignerSsn: function(s) {
		s = s.replace(/-/g,'');
		if (s.length != 13) {
			return false;
		}
		var checkSum = 0;
		for(var i=0; i<12; i++) checkSum += ((s.substr(i,1)>>0)*((i%8)+2));
		return (13-(checkSum%11))%10 == rn.substr(12,1);
	},
	isCompanyNumber: function(s) {
		s = s.replace(/-/g,'');
		if (s.length != 10) {
			return false;
		}
		var sumMod = 0;
		sumMod += parseInt(s.substring(0,1));
		sumMod += parseInt(s.substring(1,2)) * 3 % 10;
		sumMod += parseInt(s.substring(2,3)) * 7 % 10;
		sumMod += parseInt(s.substring(3,4)) * 1 % 10;
		sumMod += parseInt(s.substring(4,5)) * 3 % 10;
		sumMod += parseInt(s.substring(5,6)) * 7 % 10;
		sumMod += parseInt(s.substring(6,7)) * 1 % 10;
		sumMod += parseInt(s.substring(7,8)) * 3 % 10;
		sumMod += Math.floor(parseInt(s.substring(8,9)) * 5 / 10);
		sumMod += parseInt(s.substring(8,9)) * 5 % 10;
		sumMod += parseInt(s.substring(9,10));
		if (sumMod % 10 != 0) {
			return false;
		}
		return true;
	},
	isCorpNumber: function(s) {
		s = s.replace(/-/g,"");
		if (s.length != 13) {
			return false;
		}
		var checkNum = new Array("1","2","1","2","1","2","1","2","1","2","1","2");
		var newNum = new Array();
		for(var i = 0; i < s.length -1; i++)
			newNum[i] = s.charAt(i);
		var multiNum = new Array();
		for(var k = 0; k < newNum.length; k++)
			multiNum[k] = checkNum[k] * newNum[k];
		var addNum = 0;
		for(var y = 0; y < multiNum.length; y++)
			addNum = addNum + Number(multiNum[y]);
		var remainder = Number(addNum) % 10;
		var failCheckNum;
		if( (10 - Number(remainder)) == 10 ) {
			failCheckNum = 0;
		} else {
			failCheckNum = 10 - Number(remainder);
		}
		if (failCheckNum != s.charAt(12)) {
			return false;
		}
		return true;
	},
	isDate: function(s) {
		var currVal = s? s.replace(/[^0-9]/g,'') : '';
		if (currVal == '')
			return false;
		var rxDatePattern = /^(\d{4})(\d{1,2})(\d{1,2})$/; //Declare Regex
		var dtArray = currVal.match(rxDatePattern); // is format OK?
		if (dtArray == null)
			return false;
		dtYear = dtArray[1];
		dtMonth = dtArray[2];
		dtDay = dtArray[3];
		if (dtMonth < 1 || dtMonth > 12)
			return false;
		else if (dtDay < 1 || dtDay > 31)
			return false;
		else if ((dtMonth == 4 || dtMonth == 6 || dtMonth == 9 || dtMonth == 11) && dtDay == 31)
			return false;
		else if (dtMonth == 2) {
			var isleap = (dtYear % 4 == 0 && (dtYear % 100 != 0 || dtYear % 400 == 0));
			if (dtDay > 29 || (dtDay == 29 && !isleap))
				return false;
		}
		return true;
	},
	containsSpace: function(s){
		if (s.indexOf(" ")>=0) {
			return true;
		}
		return false;
	},
	containsNumber: function(s){
		var p = /\d{1}/g;
		p = s.match(p);
		if(p != null){
			return true;
		}
		return false;
	},
	containsSpecialChar: function(s){
		var p = /[~!\#$^&*\=+|:;?"<,.>'\/]/;
		return p.test(s);
	},
	checkRepeatCharacter: function(s, num) {
		var cnt = s.length;
		var repeat = "";
		var R=1;
		for (var i=0; i<cnt; i++) {
			tmp = s.substr(i, 1);
			key = tmp;
			if(key == repeat) { R++; }
			else { R=1; repeat = key; }
			if(R >= num) { return true; }
		}
		return false;
	},
	checkSeqCharacter: function(s, num) {
		var cnt = s.length;
		var repeat = 0;
		var R=1;
		for(var i=0; i<cnt; i++) {
			asc = s.charCodeAt(i);
			key = asc;
			if(key == repeat + 1) { R++; repeat = key; }
			else { R=1; repeat = key; }
			if(R >= num) { return true; }
		}
		return false;
	},
	fileExtension: function(s) {
		if (StringUtils.isNotEmpty(s)) {
			return s.substr(s.lastIndexOf(".")+1,s.length).toUpperCase();
		}
		return '';
	},
	escapeHtml: function(s) {
		var escapedHtml = s.replace(/&/g, '&amp;').replace(/>/g, '&gt;').replace(/</g, '&lt;').replace(/"/g, '&quot;').replace(/'/g, '&apos;');
		return escapedHtml;
	},
	replaceCrToBr: function(s) {
		return (s)? s.replace(/(\r\n|\n|\r)/g, '<br />') : '';
	},
	substringUtf8: function(str, lengthInBytes) {
		var resultStr = '';
		var startInChars = 0;
		var startInBytes = 0;
		var ch;
		for (bytePos = 0; bytePos < startInBytes; startInChars++) {
			ch = str.charCodeAt(startInChars);
			if(isNaN(ch)){
				break;
			}
			bytePos += (ch < 128) ? 1 : utf8.encode(str[startInChars]).length;
		}
		end = startInChars + lengthInBytes - 1;
		for (n = startInChars; startInChars < end; n++) {
			ch = str.charCodeAt(n);
			if(str[n]==undefined) {
				break;			  
			}
			end -= (ch < 128) ? 1 : utf8.encode(str[n]).length;
			resultStr += str[n];
		}
		return resultStr;
	}
}
function init() {
	$.ajaxSetup({ cache: false, beforeSend : function(){showProcessImage();}, complete: function(){hideProcessImage();} });
	$('form._autoValidateForm').each(function(index, item) {
		$(item).off().on('submit', function() {
			return validateFormElement($(this)[0]);
		});
	});
	$(document).on('keyup', 'input._disabled, input._readonly', function(e){
		e.preventDefault();
	});
	$(window).on('beforeunload', function(){
		showProcessImage();
	});
	setupInputFunctionalClass();
}
var DateUtils = {
	lastDate: function(y, m) {
		return /8|3|5|10/.test(--m)?30:m==1?(!(y%4)&&y%100)||!(y%400)?29:28:31;
	}
}
function isNumberKey(keyEvent) {
	// 숫자열 0 ~ 9 : 48 ~ 57, 키패드 0 ~ 9 : 96 ~ 105
	var keyCode = keyEvent.keyCode;
	if ((!keyEvent.shiftKey && keyCode >= 48 && keyCode <= 57) || (keyCode >= 96 && keyCode <= 105)) {
		return true;
	}
	return false;
}
function isEditingKeyCode(keyCode) {
	// Backspace, Tab, End, Home, 좌화살표, 우화살표, Delete, 소수점(문자키배열), 소수점(키패드)
	var editingKeyCodes = [8,9,35,36,37,39,46,110,190];
	return $.inArray(keyCode, editingKeyCodes) != -1;
}
function isCopyAndPasteKey(keyEvent) {
	var keyCode = keyEvent.keyCode;
	return keyEvent.ctrlKey && (keyCode == 67 || keyCode == 86);
}
function setupInputFunctionalClass() {
	$('input.__number, input.__integer').each(function(){
		$(this).off();
		$(this).on('keydown',function(e) {
			var evCode = e.keyCode;
			if( isNumberKey(e) || isEditingKeyCode(evCode) || isCopyAndPasteKey(e)
			){} else {
				e.preventDefault();
			}
		});
	});
	$('input.__commaNumber, input.__commaInteger').each(function(){
		$(this).off();
		$(this).on('keydown',function(e) {
			var evCode = e.keyCode;
			if( isNumberKey(e) || isEditingKeyCode(evCode) || isCopyAndPasteKey(e)
			|| evCode == 188	// ,
			){} else {
				e.preventDefault();
			}
		});
	});
	$('input.__numberAndMinus').each(function(){
		$(this).off();
		$(this).on('keydown',function(e) {
			var evCode = e.keyCode;
			if( isNumberKey(e) || isEditingKeyCode(evCode) || isCopyAndPasteKey(e)
			|| evCode == 109	// -
			|| evCode == 189	// -
			){} else {
				e.preventDefault();
			}
		});
	});
	$('input.__floatNumber').each(function(){
		$(this).off();
		$(this).on('keydown',function(e) {
			var evCode = e.keyCode;
			if( isNumberKey(e) || isEditingKeyCode(evCode) || isCopyAndPasteKey(e)
				|| evCode == 110	// 소수점(.) : 문자키배열
				|| evCode == 190	// 소수점(.) : 키패드
			){} else {
				e.preventDefault();
			}
		});
	});
	$('input.__alpha').each(function(){
		var lowerCase = $(this).hasClass('__toLowerCase');
		var upperCase = $(this).hasClass('__toUpperCase');
		console.log('lowerCase:', lowerCase);
		$(this).off();
		$(this).on('keydown',function(e) {
			var evCode = e.keyCode;
			if( ( evCode >= 65 && evCode <= 90 ) || isEditingKeyCode(evCode) || isCopyAndPasteKey(e)
			){} else {
				e.preventDefault();
			}
			if (upperCase) {
				$(this).val($(this).val().toUpperCase());
			} else if (lowerCase) {
				$(this).val($(this).val().toLowerCase());
			}
		});
	});
	$('input.__alphaNum').each(function(){
		var lowerCase = $(this).hasClass('__toLowerCase');
		var upperCase = $(this).hasClass('__toUpperCase');
		$(this).off();
		$(this).on('keydown',function(e) {
			var evCode = e.keyCode;
			if( ( evCode >= 65 && evCode <= 90 ) || isNumberKey(e) || isEditingKeyCode(evCode) || isCopyAndPasteKey(e)
			){} else {
				e.preventDefault();
			}
		});
		$(this).on('keyup',function(e) {
			if (upperCase) {
				$(this).val($(this).val().toUpperCase());
			} else if (lowerCase) {
				$(this).val($(this).val().toLowerCase());
			}
		});
	});
	$('input.__toLowerCase').each(function() {
		if (!$(this).hasClass('__alpha') && !$(this).hasClass('__alphaNum')) {
			$(this).css({
				textTransform : "lowercase",
				imeMode : "disabled"
			});
			$(this).off();
			$(this).on('keydown',function(e) {
				$(this).val($(this).val().toLowerCase());
			});
			$(this).on('keyup',function(e) {
				$(this).val($(this).val().toLowerCase());
			});
		}
	});
	$('input.__toUpperCase').each(function() {
		if (!$(this).hasClass('__alpha') && !$(this).hasClass('__alphaNum')) {
			$(this).css({
				textTransform : "uppercase",
				imeMode : "disabled"
			});
			$(this).off();
			$(this).on('keydown',function(e) {
				$(this).val($(this).val().toUpperCase());
			});
			$(this).on('keyup',function(e) {
				$(this).val($(this).val().toUpperCase());
			});
		}
	});
}
function addCommaNumber(n) {
	var p = /(^[+-]?\d+)(\d{3})/;
	n += "";
	while (p.test(n)) {
		n = n.replace(p, '$1' + ',' + '$2');
	}
	return n;
}
function checkUploadFile(objUploadField, accept, allowFileExt) {
	var limitFileExt = "ASP,ASPX,ASA,COM,EXE,BAT,JS,HTC,PHP,PHP3,PHTML,JSP,HTML,HTM,SH";
	accept = accept.replace('*','');
	allowFileExt = (allowFileExt!=null)? allowFileExt.toUpperCase() : '';
	if ($(objUploadField)) {
		if ($(objUploadField).length) {
			for (var i=0; i<$(objUploadField).length; i++) {
				var fileName = $(objUploadField)[i].value;
				if (StringUtils.isNotEmpty(fileName)) {
					var ext = StringUtils.fileExtension(fileName);
					if (limitFileExt.indexOf(ext)>=0) {
						popupAlertLayer("확장자가 " + ext.toLowerCase() + " 인 파일은 업로드 하실 수 없습니다.");
						return false;
					} else if (StringUtils.isNotEmpty(allowFileExt) && allowFileExt.indexOf(ext)<0) {
						popupAlertLayer("업로드가 허용되지 않는 파일입니다.");
						return false;
					}
				}
			}
		} else {
			var fileName = $(objUploadField).val();
			if (StringUtils.isNotEmpty(fileName)) {
				var ext = StringUtils.fileExtension(fileName);
				if (limitFileExt.indexOf(ext)>=0) {
					popupAlertLayer("확장자가 " + ext.toLowerCase() + " 인 파일은 업로드 하실 수 없습니다.");
					return false;
				} else if (StringUtils.isNotEmpty(allowFileExt) && allowFileExt.indexOf(ext)<0) {
					popupAlertLayer("업로드가 허용되지 않는 파일입니다.");
					return false;
				}
			}
		}
	}
	return true;
}
/**
 * [DATA 속성]
 * not-start-with : 이 값으로 시작을 허용하지 않음
 * force-start-with : 이 값으로 시작해야 함
 * restrict-repeat : 이 값(숫자) 이상 반복문자 허용하지 않음
 * restrict-sequence : 이 값(숫자) 이상 연속문자 허용하지 않음
 * exact-length : 이값의 고정길이
 * min-length : 이값의 최소길이
 * max-length : 이값의 최대길이
 * max-bytes : 이값의 bytes을 넘을수 없음.
 * max-utf8 : 이값은 bytes(UTF-8) 을 넘을수 없음
 * check-function : 이 값이 있으면 입력값을 인수로 체크함수를 호출 (체크함수는 반드시 true|false 를 반환해야 함)
 * equal-to : 이 값이 있으면 이 이름의 값과 일치해야 함
 * not-include-to : 이 값이 있으면 포함 하지 않아야 함.
 * not-equal-to : 이 값이 있으면 이 이름의 값과 일치하지 않아야 함
 * not-equal-to-val : 
 * not-less-than : 
 * not-less-equal-than : 
 * not-greater-than : 
 * not-greater-equal-than : 
 * not-greater-than-el : 
 * allow-ext : input type이 file인 경우 선택할수 있는 파일의 확장자를 제한 (,로 허용할 확장자를 복수로 지정 가능)
 * focus-el-id : 
 * confirm-message : 폼전송 확인 메세지
 * 
 * [엘리먼트 클래스]
 * __required : 필수 입력 확인
 * __requiredIfShow : 
 * __noSpace : 공백을 허용하지 않음
 * __noNumber : 숫자를 허용하지 않음
 * __noComma : 콤마를 허용하지 않음
 * __noStartNumber : 숫자로 시작할 수 없음
 * __alpha : 영문(대소문)자만 허용
 * __capitalAlpha : 영문(대문)자만 허용
 * __smallAlpha : 영문(소문)자만 허용
 * __alphaNumeric : 영문(대소문)자/숫자만 허용
 * __smallAlphaNumeric : 영문(소문)자/숫자만 허용
 * __integer / __long : 숫자(정수)만 입력
 * __commaInteger / __long :숫자(정수)만 입력
 * __double : 숫자(소수점 포함)만 입력
 * __noQuotes : 작은 따옴표(')를 허용하지 않음
 * __noDoubleQuotes : 큰 따옴표(")를 허용하지 않음
 * __noAllQuotes : 작은 따옴표(')와 큰 따옴표(\")를 허용하지 않음
 * __noDot : 마침표(.)를 허용하지 않음
 * __noQuestionMark : 물음표(?)를 허용하지 않음
 * __noAmpersand : 앰퍼샌드(&)를 허용하지 않음
 * __noSpecialChar : 특수문자를 허용하지 않음
 * __noSingleArrow : 부등호(<, >)를 허용하지 않음
 * __toLowerCase : 문자를 모두 소문자로 변환
 * __toUpperCase : 문자를 모두 대문자로 변환
 * __summernote : summernote 사용시 추가
 * ajax-submit : ajax 으로 전송시 사용
 * __in-progress
 * _targetIframe : iframe 으로 폼 전송
 * 
 * beforeCheckFunction : 폼이 위치한 페이지에 이 함수가 있으면 엘리먼트를 체크하기 전 이 함수를 먼저 실행(이 함수는 반드시 true|false 를 반환해야 함)
 * afterCheckFunction : 폼이 위치한 페이지에 이 함수가 있으면 엘리먼트를 체크한 후 이 함수를 실행 (이 함수는 반드시 true|false 를 반환해야 함)
 *
 * @param f 서브밋 할 폼 오브젝트
 * @param elementName 체크할 엘리먼트 명 (이 인수가 지정되면, 이 엘리먼트 하나만 체크하여 결과를 반환함)
 */
function validateFormElement(f, elementName) {
	
	if ($(f).hasClass('__in-progress')) {
		popupAlertLayer("현재 폼이 전송중입니다.<br>처리가 완료될 때까지 잠시만 기다려주세요.");
		return false;
	}
	var objF = $(f);
	var beforeCheckResult = true;
	if (StringUtils.isEmpty(elementName)) {
		try {
			beforeCheckResult = beforeCheckFunction(f);
		} catch(e) {
		}
	}
	if (objF.hasClass('_targetIframe')) {
		if ($('iframe#_iFrmForSubmit').length == 0) {
			$('body').append('<iframe id="_iFrmForSubmit" name="_iFrmForSubmit" width="0" height="0" style="display:none"></iframe>');
		}
		objF.prop('target', '_iFrmForSubmit');
	}
	var currentErrorObj = null;
	if (beforeCheckResult || StringUtils.isNotEmpty(elementName)) {
		var confirmMessage = objF.data('confirm-message');
		var arrElementsObj = objF.map(function(){ return $.makeArray(this.elements); });
		var elementSize = arrElementsObj.length;
		var checkResult = true;
		var errorMessage = "";
		var el = null;
		var elName = "";
		var elValue = "";
		var elFieldName = null;
		var elTagName = "";
		var elType = "";
		var elConfirmMessage = "";
		try {
			for (var i=0; i<elementSize; ++i) {
				currentErrorObj = arrElementsObj[i];
				el = $(arrElementsObj[i]);
				elName = el.prop('name');
				elFieldName = el.data('field-name');
				elFieldName = !elFieldName? '이름없는 항목':elFieldName;
				elTagName = arrElementsObj[i].tagName.toUpperCase();
				elType = (el.prop('type'))? el.prop('type').toUpperCase() : "";
				elConfirmMessage = (el.data('confirm-message'))? el.data('confirm-message') : "";
				elValue = el.val();
				if (StringUtils.isNotEmpty(elementName) && elementName != elName) {
					continue;
				}
				if (el.prop('disabled')) {
					continue;
				}/*
				if (el.hasClass('__required') && el.hasClass('__FckWebEditor')) {
					var objWebEditor = FCKeditorAPI.GetInstance(el.attr('id'));
					if (objWebEditor.GetXHTML( true ) == "") {
						errorMessage = (elFieldName.hasFinalConsonant()? "을" : "를") + ' 입력하세요.';
						checkResult = false;
						objWebEditor.SetHTML("");
						break;
					}
				} else if (el.hasClass('__required') && el.hasClass('__DaumWebEditor') && Editor) {
					var _validator = new Trex.Validator();
					var _content = Editor.getContent();
					if(!_validator.exists(_content)) {
						errorMessage = (elFieldName.hasFinalConsonant()? "을" : "를") + ' 입력하세요.';
						checkResult = false;
						Editor.focus();
						break;
					}
				} else if (el.hasClass('__required') && el.hasClass('__smarteditor2')) {
					var editorId = el.prop("id");
					oEditors.getById[editorId].exec("UPDATE_CONTENTS_FIELD", []);
					elValue = el.val();
					if (elValue == "<p><br></p>" || elValue == "") {
						errorMessage = (elFieldName.hasFinalConsonant()? "을" : "를") + ' 입력하세요.';
						oEditors.getById[editorId].exec("FOCUS");
						checkResult = false;
						break;
					}
				} else */
				if (el.hasClass('__required') && el.hasClass('__summernote')) {
					var editorId = el.prop("id");
					if ($('#' + editorId).summernote('isEmpty')) {
						errorMessage = (elFieldName.hasFinalConsonant()? "을" : "를") + " 입력하세요.";
						checkResult = false;
						break;
					}
					if ($('#' + editorId).summernote('codeview.isActivated')) {
						$('#' + editorId).summernote('codeview.deactivate'); 
					}
				} else if (
					el.hasClass('__required') && StringUtils.isEmpty(elValue) && (elTagName == "SELECT")
					||
					el.hasClass("__requiredIfShow") && el.is(":visible") && StringUtils.isEmpty(elValue) && (elTagName == "SELECT")
				) {
					errorMessage = (elFieldName.hasFinalConsonant()? "을" : "를") + ' 선택하세요.';
					checkResult = false;
					break;
				} else if (
					el.hasClass('__required') && elType == "RADIO" && objF.find('input[name="' + elName + '"]:checked').length == 0
					||
					el.hasClass("__requiredIfShow") && el.is(":visible") && elType == "RADIO" && objF.find('input[name="' + elName + '"]:checked').length == 0
				) {
					errorMessage = (elFieldName.hasFinalConsonant()? "을" : "를") + ' 선택하세요.';
					checkResult = false;
					break;
				} else if (
					el.hasClass('__required') && elType == "CHECKBOX" && objF.find('input[name="' + elName + '"]:checked').length == 0
					||
					el.hasClass("__requiredIfShow") && el.is(":visible") && elType == "CHECKBOX" && objF.find('input[name="' + elName + '"]:checked').length == 0
				) {
					errorMessage = (elFieldName.hasFinalConsonant()? "을" : "를") + ' 체크하세요.';
					checkResult = false;
					break;
				} else if (
					el.hasClass('__required') && StringUtils.isEmpty(elValue) && (elTagName == "INPUT" || elTagName == "TEXTAREA")
					||
					el.hasClass("__requiredIfShow") && el.is(":visible") && StringUtils.isEmpty(elValue) && (elTagName == "INPUT" || elTagName == "TEXTAREA")
				) {
					errorMessage = (elFieldName.hasFinalConsonant()? "을" : "를") + ' 입력하세요.';
					checkResult = false;
					break;
				}
				if (StringUtils.isNotEmpty(elValue)) {
					if (el.hasClass('__noSpace') && elValue.indexOf(' ')>=0) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 공백을 포함할 수 없습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__noNumber') && StringUtils.containsNumber(elValue)) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 숫자를 포함할 수 없습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__noStartNumber') && parseInt(elValue.substring(0,1))) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 숫자로 시작할 수 없습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__alpha') && !StringUtils.isAlpha(elValue)) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 영문자만 입력할 수 있습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__capitalAlpha') && !StringUtils.isCapitalAlpha(elValue)) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 영문 대문자만 입력할 수 있습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__smallAlpha') && !StringUtils.isSmallAlpha(elValue)) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 영문 소문자만 입력할 수 있습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__alphaNumeric') && !StringUtils.isAlphaNumeric(elValue)) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 영문자 및 숫자만 입력할 수 있습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__smallAlphaNumeric') && !StringUtils.isSmallAlphaNumeric(elValue)) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 영문 소문자 및 숫자만 입력할 수 있습니다.';
						checkResult = false;
						break;
					} else if ((el.hasClass('__integer') || el.hasClass('__long')) && !StringUtils.isInteger(elValue)) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 숫자(정수)만 입력할 수 있습니다.';
						checkResult = false;
						break;
					} else if ((el.hasClass('__commaInteger') || el.hasClass('__long')) && !StringUtils.isCommaInteger(elValue)) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 숫자(정수)만 입력할 수 있습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__double') && !StringUtils.isFloatNumber(elValue)) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 숫자(소수점 포함)만 입력할 수 있습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__noQuotes') && elValue.indexOf("'")>=0) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 작은 따옴표(\')를 포함할 수 없습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__noDoubleQuotes') && elValue.indexOf('"')>=0) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 큰 따옴표(")를 포함할 수 없습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__noAllQuotes') && (elValue.indexOf("'")>=0 || elValue.indexOf('"')>=0)) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + " 작은 따옴표(')와 큰 따옴표(\")를 포함할 수 없습니다.";
						checkResult = false;
						break;
					} else if (el.hasClass('__noComma') && elValue.indexOf(",")>=0) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 쉼표(,)를 포함할 수 없습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__noDot') && elValue.indexOf(".")>=0) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 마침표(.)를 포함할 수 없습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__noQuestionMark') && elValue.indexOf("?")>=0) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 물음표(?)를 포함할 수 없습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__noAmpersand') && elValue.indexOf("&")>=0) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 앰퍼샌드(&)를 포함할 수 없습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__noSpecialChar') && StringUtils.containsSpecialChar(elValue)) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 특수 문자를 포함할 수 없습니다.';
						checkResult = false;
						break;
					} else if (el.hasClass('__noSingleArrow') && (elValue.indexOf(">")>=0 || elValue.indexOf("<")>=0)) {
						checkResult = false;
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 부등호(<, >)를 포함할 수 없습니다.';
						break;
					} else if (elValue.indexOf(" ")==0 && elTagName != "TEXTAREA") {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 공백으로 시작할 수 없습니다.';
						checkResult = false;
						break;
					} else if (el.data('not-start-with') && (elValue.toUpperCase()).indexOf(el.data('not-start-with').toUpperCase())==0) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' "' + el.data('not-start-with') + '" 로 시작할 수 없습니다.';
						checkResult = false;
						break;
					} else if (el.data('force-start-with') && (elValue.toUpperCase()).indexOf(el.data('force-start-with').toUpperCase())!=0) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' "' + el.data('force-start-with') + '" 로 시작해야 합니다.';
						checkResult = false;
						break;
					} else if (el.data('restrict-repeat') && StringUtils.checkRepeatCharacter(elValue, parseInt(el.data('restrict-repeat')))) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + el.data('restrict-repeat') + '자 이상 반복되는 문자는 허용하지 않습니다.';
						checkResult = false;
						break;
					} else if (el.data('restrict-sequence') && StringUtils.checkSeqCharacter(elValue, parseInt(el.data('restrict-sequence')))) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + el.data('restrict-sequence') + '자 이상 연속되는 문자는 허용하지 않습니다.';
						checkResult = false;
						break;
					} else if (el.data('exact-length') && elValue.length != parseInt(el.data('exact-length'))) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + " " + el.data('exact-length') + ' 자 입니다.';
						checkResult = false;
						break;
					} else if (el.data('min-length') && elValue.length < parseInt(el.data('min-length'))) {
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' 최소 ' + el.data('min-length') + ' 자 이상이어야 합니다.';
						checkResult = false;
						break;
					} else if (el.data('max-length') && (elValue.length > parseInt(el.data('max-length')))) {
						checkResult = false;
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' ' + el.data('max-length') + ' 자를 넘을 수 없습니다.';
						break;
					} else if (el.data('max-bytes') && (elValue.bytes() > parseInt(el.data('max-bytes')))) {
						checkResult = false;
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' ' + addCommaNumber(el.data('max-bytes')) + ' bytes 를 넘을 수 없습니다.';
						break;
					} else if (el.data('max-utf8') && (elValue.utf8Bytes() > parseInt(el.data('max-utf8')))) {
						checkResult = false;
						errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + " " + addCommaNumber(el.data('max-utf8')) + ' bytes(UTF-8) 를 넘을 수 없습니다.';
						break;
					} else if (el.data('check-function')) {
						var checkFunctionName = el.data('check-function');
						var checkFunctionNames = checkFunctionName.split('\|');
						var functionNameCheckResult = true;
						if (checkFunctionNames.length == 1) {
							eval("var checkFunctionResult = StringUtils." + checkFunctionName + "('" + elValue + "')");
							functionNameCheckResult = checkFunctionResult;
						} else {
							for (var j=0; j<checkFunctionNames.length; ++j) {
								var functionName = checkFunctionNames[j];
								eval("var checkFunctionResult = StringUtils." + functionName + "('" + elValue + "')");
								if (!checkFunctionResult) {
								} else {
									functionNameCheckResult = true;
								}
							}
						}
						if (!functionNameCheckResult) {
							checkResult = false;
							errorMessage = '올바르지 않은 ' + elFieldName + ' 입니다.';
							elFieldName = '';
							break;
						}
					} else if (el.data('equal-to')) {
						var compVal = $(f[el.data("equal-to")]).val();
						if (elValue != compVal) {
							checkResult = false;
							var otherFieldName = $(f[el.data('equal-to')]).data('field-name');
							errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' ' + otherFieldName + (otherFieldName.hasFinalConsonant()? '과' : '와') + ' 일치해야 합니다.';
							break;
						}
					} else if (el.data('not-include-to')) {
						var compVal = $(f[el.data("not-include-to")]).val();
						if (elValue.indexOf(compVal)>=0) {
							checkResult = false;
							var otherFieldName = $(f[el.data('equal-to')]).data('field-name');
							errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' ' + otherFieldName + (otherFieldName.hasFinalConsonant()? '을' : '를') + ' 포함할수 없습니다.';
							break;
						}
					} else if (el.data('not-equal-to')) {
						var compVal = $(f[el.data('not-equal-to')]).val();
						if (elValue == compVal) {
							checkResult = false;
							var otherFieldName = $(f[el.data('not-equal-to')]).data('field-name');
							errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' ' + otherFieldName + (otherFieldName.hasFinalConsonant()? '과' : '와') + ' 일치할 수 없습니다.';
							break;
						}
					} else if (el.data('not-equal-to-val')) {
						var compVal = el.data("not-equal-to-val");
						if (elValue == compVal) {
							checkResult = false;
							errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' "' + compVal + '" 과 일치할 수 없습니다.';
							break;
						}
					} else if (el.data('not-less-than')) {
						var compVal = el.data('not-less-than');
						if (parseFloat(elValue, 10) < parseFloat(compVal, 10)) {
							checkResult = false;
							errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' "' + compVal + '" 보다 작을 수 없습니다.';
							break;
						}
					} else if (el.data('not-less-equal-than')) {
						var compVal = el.data("not-less-equal-than");
						if (parseFloat(elValue, 10) <= parseFloat(compVal, 10)) {
							checkResult = false;
							errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' "' + compVal + '" 보다 커야합니다.';
							break;
						}
					} else if (el.data('not-greater-than')) {
						var compVal = el.data('not-greater-than');
						if (parseFloat(elValue, 10) > parseFloat(compVal, 10)) {
							checkResult = false;
							errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' "' + compVal + '" 보다 클 수 없습니다.';
							break;
						}
					} else if (el.data('not-greater-equal-than')) {
						var compVal = el.data('not-greater-equal-than');
						if (parseFloat(elValue, 10) >= parseFloat(compVal, 10)) {
							checkResult = false;
							errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' "' + compVal + '" 보다 작아야합니다.';
							break;
						}
					} else if (el.data('not-greater-than-el')) {
						var checkVal = $(f[el.data('not-greater-than-el')]).val();
						if (parseFloat(elValue, 10) > parseFloat(checkVal, 10)) {
							checkResult = false;
							errorMessage = (elFieldName.hasFinalConsonant()? '은':'는') + ' ' + $(f[el.data('not-greater-than-el')]).data('field-name') + ' 보다 클 수 없습니다.';
							break;
						}
					}
				}
				if (elType && elType != 'FILE') {
					el.val($.trim(el.val()));
				} else if (elType && (elType == 'FILE') && !el.prop('multiple') && (el.prop('accept')) && !checkUploadFile(el, el.prop('accept'), el.data('allow-ext'))) {
					el.focus();
					return false;
				}
				if (el.hasClass('__toUpperCase')) {
					el.val(elValue.toUpperCase());
				} else if (el.hasClass('__toLowerCase')) {
					el.val(elValue.toLowerCase());
				}
				if (StringUtils.isNotEmpty(elementName) && elementName == elName) {
					break;
				}
			}
		} catch(e) {
			popupAlertLayer('폼 체크 중 오류가 발생하였습니다.<br><br>' + e);
			return false;
		}
		if (!checkResult) {
			var funcFocus = function() {
				if (el.hasClass('__summernote')) {
					var editorId = el.prop('id');
					$('#' + editorId).summernote('focus');
				} else if (StringUtils.isNotEmpty(el.data('focus-el-id'))) {
					var offset = $('#' + el.data('focus-el-id')).offset();
					$('html, body').animate({scrollTop : offset.top}, 100);
				} else if (el && !el.prop('disabled') && !el.prop('readonly') && elType != 'HIDDEN') {
					el.focus();
				}
			}
			if (elConfirmMessage != "") {
				popupAlertLayer(elConfirmMessage, funcFocus, 3000);
			} else if (errorMessage != "") {
				popupAlertLayer(elFieldName + errorMessage, funcFocus, 3000);
			}
			return false;
		}
		if (StringUtils.isNotEmpty(elementName)) {
			return true;
		}
		var afterCheckResult = true;
		try {
			afterCheckResult = afterCheckFunction(f);
		} catch(e) {
		}
		if (afterCheckResult) {
			if ($(f).hasClass('ajax-submit')) {
				return true;
			} else if (StringUtils.isEmpty(confirmMessage)) {
				$(f).addClass('__in-progress');
				try {showProcessImage();}catch(e){}
				$(f).find('div.bind-error').remove();
				return true;
			} else {
				popupConfirmLayer(confirmMessage, function(){
					$(f).addClass('__in-progress');
					$(f).find('div.bind-error').remove();
					try {showProcessImage();}catch(e){}
					f.submit();
				}, null, '예', '아니오');
			}
		}
	}
	return false;
}
function showProcessImage() {
	$('#ajaxLoading').addClass('on');
}
function hideProcessImage() {
	$('#ajaxLoading').removeClass('on');
}
function initProgressForm() {
	$('form').removeClass('__in-progress');
}
var _alertPopupCloseTimer = null;
function popupAlertLayer(message, closeCallback, autoCloseDelay) {
	$('#floatingAlertLayer .message').html(message);
	$('#floatingAlertLayer').removeClass('hide');
	setTimeout(function(){$('#floatingAlertLayer').addClass('on');}, 10);
	$('#floatingAlertLayer .btn-area .btn-close').off();
	$('#floatingAlertLayer .inner-overlay').off();
	$('#floatingAlertLayer .btn-area .btn-close, #floatingAlertLayer .inner-overlay').on('click', function(e) {
		if (_alertPopupCloseTimer != null) clearTimeout(_alertPopupCloseTimer);
		$('#floatingAlertLayer').removeClass('on');
		setTimeout(function(){$('#floatingAlertLayer').addClass('hide');}, 300);
		if (typeof closeCallback === 'function') {
			closeCallback();
		}
	});
	if (!autoCloseDelay) {
		setTimeout(function(){$('#floatingAlertLayer .btn-area .btn-close').trigger('click');}, 5000);
	} else  if (autoCloseDelay && autoCloseDelay > 0) {
		_alertPopupCloseTimer = setTimeout(function(){$('#floatingAlertLayer .btn-area .btn-close').trigger('click');}, autoCloseDelay); 
	}
}
function popupConfirmLayer(message, yesCallback, noCallback, yesText, noText) {
	$('#floatingConfirmLayer .message').html(message);
	$('#floatingConfirmLayer').removeClass('hide');
	setTimeout(function(){$('#floatingConfirmLayer').addClass('on');}, 10);
	$('#floatingConfirmLayer .btn-area .btn-cancel, #floatingConfirmLayer .btn-area .btn-confirm').off();
	$('#floatingConfirmLayer .btn-area .btn-confirm').html(yesText? yesText : '예');
	$('#floatingConfirmLayer .btn-area .btn-cancel').html(noText? noText : '아니오');
	$('#floatingConfirmLayer .btn-area .btn-cancel').on('click', function(e){
		$('#floatingConfirmLayer').removeClass('on');
		setTimeout(function(){$('#floatingConfirmLayer').addClass('hide');}, 300);
		if (typeof noCallback === 'function') {
			noCallback();
		}
	});
	$('#floatingConfirmLayer .btn-area .btn-confirm').on('click', function(e){
		$('#floatingConfirmLayer').removeClass('on');
		setTimeout(function(){$('#floatingConfirmLayer').addClass('hide');}, 300);
		if (typeof yesCallback === 'function') {
			yesCallback();
		}
	});
}
function printApiErrorInfo(jqXHR,afterFunc) {
	var errorMessage = '서버에서 오류가 발생하였습니다.';
	if (jqXHR.responseJSON && jqXHR.responseJSON.error) {
		errorMessage = jqXHR.responseJSON.error;
	} else if (jqXHR.responseText) {
		var o = JSON.parse(jqXHR.responseText);
		if (o.error) {
			errorMessage = o.error;
		}
	}
	popupAlertLayer(errorMessage,afterFunc);
}

