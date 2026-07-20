var basedDomainUrl = 'eduncs.co.kr';
var regexs = {
	init: function() {
		this.initName();
		this.initPhoneNumber();
		this.initBirthFormat();
		this.initNumberOnly();
		this.initTelNumber();
		this.initEngOnly();
		this.initEmailAddress();
		this.NoSpaceBlank();
	},
	initName : function(){
		$('[data-regex="name-check"]').on('blur',function(){
			var $this = $(this);
			for (var i=0; i< $this.val().length; i++)  {
				var chk = $this.val().substring(i,i+1);
				if(chk.match(/[0-9]|[a-z]|[A-Z]/)) {
					alert('이름을 정확히 입력해주세요.');
					$(this).val("");
					$(this).focus();
					return false;
				}
				if(chk.match(/([^가-힣\x20])/i)){
					alert('이름을 정확히 입력해주세요.');
					$(this).val("");
					$(this).focus();
					return false;
				}
			}
			return true;
		});
	},

	initPhoneNumber : function(){
		$('[data-regex="phone-number"]').on('keypress', function(e){
			if (e.which != 8 && e.which != 0 &&  e.which != 45 && (e.which < 48 || e.which > 57)) {
				alert('숫자만 입력해주세요.');
				e.preventDefault();
			}
		}).on('blur', function(e){
			if($(this).val() == '') return;
			var trans_num = $(this).val().replace(/\s/gi, "").replace(/-/gi,'');
			if(trans_num != null && trans_num != '') {
				if(trans_num.length==11 || trans_num.length==10) {
					var regExp_ctn = /^(01[0]{1}|02|0[3-9]{1}[0-9]{1})([0-9]{3,4})([0-9]{4})$/;
					if(regExp_ctn.test(trans_num)) {
						trans_num = trans_num.replace(/^(01[016789]{1}|02|0[3-9]{1}[0-9]{1})-?([0-9]{3,4})-?([0-9]{4})$/, "$1-$2-$3");
						$(this).val(trans_num);
						return true;
					}
				}
				alert("유효하지 않은 전화번호 입니다.");
				$(this).val("");
				$(this).focus();
			}
		});
	},

	initTelNumber : function(){

		$('[data-regex="tel-number"]').on('keypress', function(e){
			if (e.which != 8 && e.which != 0 &&  e.which != 45 && (e.which < 48 || e.which > 57)) {
				alert('숫자만 입력해주세요.');
				e.preventDefault();
			}
		}).on('blur', function(e){
			if($(this).val() == '') return;
			var regTel = /^(01[016789]{1}|02|070|0505|0[3-9]{1}[0-9]{1})-?[0-9]{3,4}-?[0-9]{4}$/;

			if(! regTel.test( $(this).val() )) {
				alert("유효하지 않은 전화번호 입니다.");
				$(this).val("");
				$(this).focus();
				return false;
			} else {
				var trans_num = $(this).val().replace(/\s/gi, "").replace(/-/gi,'');

				if(trans_num != null && trans_num != '') {
					trans_num = trans_num.replace(/(^02|^070|^0505|^1[0-9]{2,4}|^0[0-9]{2})([1-9]{3,4})?([1-9]{4})/,"$1-$2-$3");
					$(this).val(trans_num);
				}
			}
		});
	},

	initBirthFormat : function(){

		$('[data-regex="date-birth-format"]').on('keypress', function(e){
			if (e.which != 8 && e.which != 0 &&  e.which != 45 && (e.which < 48 || e.which > 57)) {
				alert('숫자만 입력해주세요.');
				e.preventDefault();
			}
		}).on('blur', function(e){
			if($(this).val() == '') return false;
			var trans_num = $(this).val().replace(/\s/gi, "").replace(/-/gi,'');
			if(trans_num != null && trans_num != '') {
				if(trans_num.length==8) {
					var regExp_ctn = /^(19|20)[0-9]{2}(0[1-9]|1[1-2])(0[1-9]|[1-2][0-9]|3[0-1])$/;
					if(regExp_ctn.test(trans_num)) {
					   trans_num = trans_num.replace(/^(19[0-9]{2}|20[0-9]{2})-?(0[1-9]|1[1-2])-?(0[1-9]|[1-2][0-9]|3[0-1])$/, "$1-$2-$3");
						$(this).val(trans_num);
						return true;
					}
				}
				alert("유효하지 않은 날짜 형식 입니다.");
				$(this).val("");
				$(this).focus();
			}
		});

	},

	initNumberOnly : function(){
		$('[data-regex="number-only"]').on('keypress', function(e){
			var keyCode = e.keyCode;
			if (keyCode < 48 || keyCode > 57){
				alert("숫자만 입력해주세요.");
				e.preventDefault();
				e.returnValue=false;
			}
		});
	},

	initEngOnly : function(){
		$('[data-regex="eng-only"]').on('keypress', function(e){
			if($(this).val() == '') return;
			var trans_num = $(this).val();
			if(trans_num != null && trans_num != '') {
				trans_num = trans_num.replace(/[^a-z0-9]/gi,'');
				$(this).val(trans_num);
			}
		});
	},

	initEmailAddress : function () {
		$('[data-regex="email-address"]').on('blur', function(e){
			if($(this).val() == '') return;
			var trans_num = $(this).val();
			if( typeof trans_num != 'undefined' && trans_num != null && trans_num != '') {
				var email_regex = /^(([^<>()\[\]\\.,;:\s@"]+(\.[^<>()\[\]\\.,;:\s@"]+)*)|(".+"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
				if(! email_regex.test(trans_num)) {
					alert("유효하지 않은 이메일주소 입니다.");
					$(this).val("");
					$(this).focus();
				}
			}
		});
	},

	pubByteCheckTextarea : function () {
		var checkTextarea = $('textarea[data-check-text="byteText"]');
		var checkTextareaByte = $(checkTextarea).data('max-bytes');
		var checkByteTarget = $(checkTextarea).data('check-target');

		$(checkTextarea).on("keyup",function(){
			var byteTxt = "";
			var byte = function(str){
				var byteNum=0;
				for(i=0;i<str.length;i++){
					byteNum+=(str.charCodeAt(i)>127)?2:1;
					if(byteNum<2000){
						byteTxt+=str.charAt(i);
					};
				};
				return Math.round( byteNum/2 );
			};
			if(byte($(this).val())> checkTextareaByte ){
				popupAlertLayer("입력글자수를 초과하였습니다.");
				$(this).val("");
				$(this).val(byteTxt);
			}else{
				$(checkByteTarget).html( byte($(this).val()) )
			}


			var textEle = $('textarea');
			textEle[0].style.height = 'auto';
			var textEleHeight = textEle.prop('scrollHeight');
			textEle.css('height', textEleHeight);
		});
	},

	NoSpaceBlank : function () {
		$('.form-control[type="text"], .form-control.textarea').on("keyup",function(){
			if( $(this).val() == " ") // 공백 체크
			{
				alert("첫글자에는 공백이 올수 없습니다.");
				$(this).focus();
				$(this).val("");
				return false;
			}
		});
	},
};
var validation = {
	init: function() {
		this.initSubmit();
	},
	initSubmit : function (){

		$('[data-form="validation"]').on("submit", function(e) {
			var $form = $(this);
			var returnState = true;

			return validateForm(f);
		});
	},

	initClearForm : function(target) {
		$(target).each(function (i) {
			var type = this.type,
				tag = this.tagName.toLowerCase();
			if (tag === 'form') {
				return validation.initClearForm($(':input', this));
			}
			/* type === 'hidden' || */
			if ( type === 'text' || type === 'password' || tag === 'textarea') {
				this.value = '';
			} else if (type === 'checkbox' || type === 'radio') {
				this.checked = false;
			} else if (tag === 'select') {
				this.selectedIndex = 0;
			}
		});
	}
};

function validateForm(f) {
	var returnState = true;
	$(f).find(".select.form-control.required").each(function(){
		var selectBox = $(this);
		if(selectBox.val() == "") {
			returnState = false;
			alert(selectBox.attr("data-caption") + " 항목을 선택해주세요.");
			selectBox.focus();
			//e.preventDefault();
			return false;
		}
	});

	if(! returnState)  {
		//e.preventDefault();
		return false;
	}

	$(f).find(".form-control.required").each(function(){
		var inputItem = $(this);

		if(inputItem.val().trim().length == 0) {
			returnState = false;
			alert(inputItem.attr("data-caption") + " 항목을 입력해주세요.");
			inputItem.focus();
			///e.preventDefault();
			return false;
		}
	});

	if(! returnState)  {
		//e.preventDefault();
		return false;
	}

	$(f).find(".form-check-radio.required").each(function(){
		var checked = $(this).prop('checked');

		if(!checked){
			console.log(1);
			returnState = false;
			alert($(this).attr("data-caption") + "항목에 체크해주세요.");
			$(this).focus();
			//e.preventDefault();
			return false;
		}
	});

	if(!  returnState)  {
		//e.preventDefault();
		return false;
	}

	$(f).find('input[name="lecture_name"]').each(function(){
		var checked = $(this).prop('checked');

		if(($('input[name="lecture_name"]:checked').length) < 1){
			returnState = false;
			alert("교육과정을 선택해주세요.");
		   // e.preventDefault();
			return false;
		}
	});

	if(!returnState)  {
		//e.preventDefault();
		return false;
	}
	/* 21.01.14 NYH 추가 */
	var afterCheckResult = true;
	try {
		afterCheckResult = afterCheckFunction();
	} catch(e) {
	}

	if (afterCheckResult){
		var confirmMessage = $form.attr("data-confirm-message");
		if(StringUtils.isNotEmpty(confirmMessage)){
			if(confirm(confirmMessage)){
				return true;
			}
		}

	}
	return true;
}

var Application = {
	userAgent: null,
	realScroll:null,
	slideInstances: {
		mainSlide: null,
		noticeSlide: null
	},
	lectureCount :0,
	init: function() {
		//this.allScroll();
		this.initUserAgent();
		this.removeHrefNull();
		this.initLeftMenu();
		this.initScrollEvent();
		this.initClassMenu();
		this.initSlideMouseEvent();
		this.initSelectLinkMove();
		this.initVideoPopup();
		this.initCommonPopup();
		this.initAjaxPopup();
		this.initTab();
		this.initCountdown();
		this.initCheckboxAll();
		this.scrollAnimateMove();
		this.selectBoxCheckbox();
		this.commonCounseling();
		this.comCounselCampusSelect();
		this.comCounselLectureSelect();
	},

	/**
	 * scroll 부드럽게
	 */
	allScroll: function() {
		$("html").easeScroll({
			frameRate: 30,
			animationTime: 500,
			stepSize: 100,
			pulseAlgorithm: !0,
			pulseScale: 8,
			pulseNormalize: 1,
			accelerationDelta: 20,
			accelerationMax: 1,
			keyboardSupport: !0,
			arrowScroll: 50
		});
	},

	/**
	 * IE 감지후 Body에 IE 클래스 추가
	 */
	initUserAgent: function() {
		this.userAgent = window.navigator.userAgent;
		if(this.userAgent.indexOf('MSIE ') > 0 || this.userAgent.indexOf('Trident/') > 0){ //윈도우 10까지는 MSIE 윈도우 11부터는 Trident/를 사용한다.
			$('body').addClass('ie');
		}
	},

	removeHrefNull : function() {
		$('a[href="#"]').on('click', function(e){
			e.preventDefault();
		});
	},

	/**
	 * 왼쪽 메뉴
	 */
	initLeftMenu : function(){

		$(document).on('click','[data-toggle="side-menu-btn"]',function(){
			if( $('[data-toggle="side-menu"]').hasClass("open")){
				$('[data-toggle="side-menu"]').removeClass("open");
				$("[data-toggle='side-menu'] .inner").removeClass("open");
				$("[data-toggle='side-menu'] .parent").removeClass("active");
			} else {
				$('[data-toggle="side-menu"]').addClass("open");
			}
		});

		$('[data-toggle="side-menu"] .level-1 .parent:not(".other")').mouseenter(function(){
			$("[data-toggle='side-menu'] .inner").addClass("open");
			$(this).addClass("active").siblings().removeClass("active");
		});

		$('[data-toggle="side-menu"] .level-1 .parent.other').mouseenter(function(){
			$("[data-toggle='side-menu'] .inner").removeClass("open");
			$('[data-toggle="side-menu"] .level-1 .parent').removeClass("active");
		});

	},

	/**
	 * 상단 메뉴 고정 및 스크롤시 이벤트 처리
	 */
	initScrollEvent: function(){
		var nav = $('#nav');
		Application.realScroll = false;

		$(window).scroll(function(){
			realScroll = true;

			if(realScroll == true) {
				//console.log("스크롤중");

				$('.header-dropdown.dropdown').each(function(){
					if($(this).hasClass('open')) {
						$(this).find('[data-toggle="dropdown"]').trigger('click.bs.dropdown');
					}
				});

				$('#header [data-toggle="assets-menu-list"] .submenu').removeClass("open");


			} else {
				//console.log("스크롤 멈춤");

			}

			if ($(this).scrollTop() > 115) {
				nav.addClass("fixed");
				$("body").addClass("menu-fixed");
			} else {
				nav.removeClass("fixed");
				$("body").removeClass("menu-fixed");
			}

		});
	},

	/**
	 * 상단 헤더 과목 메뉴
	 */
	initClassMenu: function() {
		$('#header [data-toggle="common-menu-list"] .submenu').hover(
			function() {
				if($("#nav .header-dropdown.dropdown").hasClass("open")){
					$('.btn-all-menu[data-toggle="dropdown"]').trigger('click.bs.dropdown');
				}
				$(this).addClass("open");
			}, function() {
				$('#header [data-toggle="common-menu-list"] .submenu').removeClass("open");
			}
		);
	},

	/**
	 * 마우스 온/오버시 Swiper 이벤트처리
	 */
	initSlideMouseEvent: function() {
		$(document).on('mouseenter', '[data-role="swiper-slider"]', function(e){
			var swiperName = $(this).attr('data-swiper-name');
			swiperAutoplayStop(eval(swiperName));
		}).on('mouseleave', '[data-role="swiper-slider"]', function(e){
			var swiperName = $(this).attr('data-swiper-name');
			swiperAutoplayStart(eval(swiperName));
		});
	},

	/**
	 * 셀렉트 변경시 링크이동
	 */
	initSelectLinkMove: function() {
		$('[data-select="select-link-move"]').change( function() {
			window.open($(this).val(),'_blank');
		});

		$('[data-select="select-link-move-self"]').change( function() {
			window.open($(this).val(),'_self');
		});
	},

	/**
	 * 마우스 클릭시 비디오 팝업
	 */
	initVideoPopup: function() {
		$('[data-button="play-video"]').magnificPopup({
			type : 'iframe',
			iframe: {
				markup: '<div class="mfp-iframe-scaler">'+
					'<div class="mfp-close"></div>'+
					'<iframe class="mfp-iframe" frameborder="0" allowfullscreen></iframe>'+
					'</div>',
				patterns: {
					youtube: {
						index: 'youtu.be/',
						id:'youtu.be/',
						src: '//www.youtube.com/embed/%id%?autoplay=1' // URL that will be set as a source for iframe.
					}
				}
			}
		});
	},

	/**
	 * 공용 팝업
	 */
	initCommonPopup: function() {
		$('[data-button="common-layer-pop"]').magnificPopup({
			type:'inline',
			midClick: true,
			closeOnBgClick: false
		});
	},
	/**
	 * 공용 AJAX 팝업
	 */
	initAjaxPopup: function() {
		$('[data-button="ajax-layer-pop"]').magnificPopup({
			type:'ajax',
			closeOnBgClick: false
		});
	},

	/**
	 * 공용 탭 init
	 */
	initTab: function() {
		$('[data-toggle="tab"]').each(function(){
			var $el = $(this);
			var $elList = $('[data-toggle="tab-list"]', $el);
			var $elContainer = $('[data-toggle="tab-content-wrap"]', $el);

			$elList.children().eq(0).addClass('active');
			$('[data-toggle="tab-content"]', $elContainer).eq(0).addClass('active');

			$('li a', $elList).click(function(e){
				e.preventDefault();

				$(this).parent('li').addClass('active').siblings().removeClass('active');
				var selected = $(this).attr('href');

				$('[data-toggle="tab-content"]', $elContainer).removeClass('active');
				$(selected).addClass('active');
			});
		});
	},

	/**
	 * 숫자앞에 자리수만큼 0을붙임
	 * @param n
	 * @param digits
	 * @returns {string}
	 */

	leadingZeros: function(n, digits) {
		var zero = '';
		n = n.toString();

		if (n.length < digits) {
			for (var i = 0; i < digits - n.length; i++)
				zero += '0';
		}
		return zero + n;
	},

	/**
	 * 카운트다운 함수
	 * @param $el
	 * @param endDate
	 */
	countDown: function($el, endDate) {
		var now = new Date();
		endDate = endDate.replace(/-/g, '/');
		var goalDate = new Date( endDate );
		var gap = (goalDate.getTime() - now.getTime()) / 1000;
		if( gap <0) gap =0;

		var el_day = Application.leadingZeros(Math.floor(gap / 86400), 2);
		var el_hour = Application.leadingZeros(Math.floor( (gap - el_day * 86400) / 3600 % 3600 ), 2);
		var el_min = Application.leadingZeros(Math.floor((gap - el_hour * 3600 ) / 60 % 60), 2);
		var el_sec = Application.leadingZeros(Math.floor((gap - el_min * 60) % 60), 2);

		var dd_1 = el_day.substring(0,1);
		var dd_2 = el_day.substring(1,2);
		var hh_1 = el_hour.substring(0,1);
		var hh_2 = el_hour.substring(1,2);
		var mm_1 = el_min.substring(0,1);
		var mm_2 = el_min.substring(1,2);
		var ss_1 = el_sec.substring(0,1);
		var ss_2 = el_sec.substring(1,2);

		$el.find('[data-container="day1"]').text(dd_1);
		$el.find('[data-container="day2"]').text(dd_2);
		$el.find('[data-container="hour1"]').text(hh_1);
		$el.find('[data-container="hour2"]').text(hh_2);
		$el.find('[data-container="min1"]').text(mm_1);
		$el.find('[data-container="min2"]').text(mm_2);
		$el.find('[data-container="sec1"]').text(ss_1);
		$el.find('[data-container="sec2"]').text(ss_2);
	},

	/**
	 * 카운트다운
	 */
	initCountdown : function(){
		$('[data-toggle="countdown"]').each(function(){
			var $this = $(this);
			var endDate = $this.data('end');
			if( typeof endDate =='undefined' || ! endDate) return;

			Application.countDown($this, endDate);

			setInterval(function(){
				Application.countDown($this, endDate);
			}, 1000);
		});
	},

	/**
	 * 체크박스 전체 체크
	 */
	initCheckboxAll : function(){
		$('[data-checkbox]').click(function(){
			var $check = $(this);
			var is_all = ($check.data('checkbox-all') && $check.data('checkbox-all').toString() == 'true');
			var name = $check.data('checkbox');
			var checked = $check.prop('checked');
			var $allCheck = is_all ? $check : $('[data-checkbox="'+name+'"][data-checkbox-all="true"]');

			if( is_all ) {
				$('[data-checkbox="'+name+'"]').prop('checked', checked );
			}
			else {
				$allCheck.prop('checked', $('[data-checkbox="'+name+'"]').not('[data-checkbox-all="true"]').length ==  $('[data-checkbox="'+name+'"]:checked').not('[data-checkbox-all="true"]').length);
			}
		});
	},

	initWbInput : function(){
		$('.wb-input').each(function(){
			var $el = $(this);
			$('.form-control', $el).on('focus', function(){
				$el.addClass('focus hover');
				var placeholder = $(this).attr('data-placeholder');
				$(this).attr('placeholder', placeholder);
			}).on('focusout', function(){
				if( $(this).val().trim().length <= 0 ) $el.removeClass('focus');
				$el.removeClass('hover');
				$(this).removeAttr('placeholder');
			});
		});
	},

	/**
	 * 버튼 클릭시 target 위치로 이동
	 */
	scrollAnimateMove : function(){
		$('[data-button="btn-animate-move"]').on('click', function(e){
			e.preventDefault();
			var target =  $(this).attr("data-target");
			var position = $(target).offset();
			var targetOffset = $(this).attr("data-offset");

			console.log(position);
			console.log(targetOffset);

			if( targetOffset == null ){
				//console.log(null);

				$('html,body').animate({ scrollTop : position.top }, 500);

			} else {

				if($("#nav").hasClass("fixed")){
					$('html,body').animate({ scrollTop : position.top - targetOffset + 46  }, 500);
				}else{
					$('html,body').animate({ scrollTop : position.top - targetOffset  }, 500);
				}

			}
		});

		return false;
	},

	/**
	 * 셀렉트 박스 모양의 checkbox list
	 */
	selectBoxCheckbox : function(){
		$('[data-toggle="select-checkbox"]').click(function(e) {
			e.preventDefault();
			e.stopPropagation();
			$(this).toggleClass('expanded');
		});
		$('[data-toggle="select-checkbox"] label').click(function(e) {
			e.preventDefault();
			e.stopPropagation();
			$('#'+$(e.target).attr('for')).prop('checked',true);

			var radioVal  = $("input[name='campusList']:checked").val( );
			console.log(radioVal);

			//var link = '.ezenac.co.kr/';
			window.location.href = 'https://'+radioVal + '.'+basedDomainUrl+'/';

		});
		$(document).click(function() {
			$('[data-toggle="select-checkbox"]').removeClass('expanded');
		});
	},

	/**
	/**
	 *  공통 상담 신청 폼 탭
	 */
	commonCounseling : function(){

		$(".lecture-list .item .link").click(function(e){
			e.preventDefault();

			var target = $(this).attr("href");
			var element = this;
			if($(this).hasClass("active")){
				$(this).removeClass("active");
				$(this).next(".lecture-list-detail").removeClass("active");
			} else {
				var campus_idx = $("#fmCounsel select[name=campus_idx]").val();
				var part_idx = $(this).attr("data-value");
				$.ajax({
					type: "POST",
					async:false,
					dataType : "html",
					data: {"ci" : campus_idx, "pi" : part_idx},
					url : "/ezen/counsel/_counsel_course_ajax.asp",
					success: function(result) {
						$(element).next(".lecture-list-detail").html(result);
					},
					error:function(xhr, status, error) {
						alert("정보를 읽어오는데 실패했습니다.\n\n" + xhr + "\n" + error + "\n" + status);
					}
				});
				$(".tab-content .lecture-list-detail, .lecture-list .item .link").removeClass("active");
				$(target).toggleClass("active");
				$(this).toggleClass("active");

				var selectedVals = [];
				$(".select-lecture-list > li").each(function(){
					selectedVals.push($(this).attr('data-value')); 
				});
				if(selectedVals.length < 1) return;
				$("ul.detail-list > li input[name='lecture_name']").each(function(){
					if($.inArray($(this).val(),selectedVals) >= 0 ) {
						$(this).prop("checked", true);
					}
				});
			}
			scrollStyle("#common-consulting-box .lecture-list");
		});

		$('#common-consulting-box [data-toggle="counseling-type-select"]').on("change",function(){
			var selectOption = $('#common-consulting-box [data-toggle="counseling-type-select"] option:selected').val();

			if(selectOption =="etc"){
				$("#common-consulting-box .counseling-type-wrap").addClass("show");
				$("#direct-input").focus();
			} else {
				$("#common-consulting-box .counseling-type-wrap").removeClass("show");
			}
		});
	},
	comCounselCampusSelect : function(){
		$('#fmCounsel select[name="campus_idx"]').change(function(){
			$(".tab-content .lecture-list-detail, .lecture-list .item .link").removeClass("active");
			$.ajax({
				type: "POST",
				async:false,
				dataType : "html",
				data: jQuery("#fmCounsel").serialize(),
				url : "/ezen/counsel/_counsel_campus_course_ajax.asp",
				success: function(result) {
					$(".select-lecture-list").html(result);
				},
				error:function(xhr, status, error) {
					alert("정보를 읽어오는데 실패했습니다.\n\n" + xhr + "\n" + error + "\n" + status);
				}
			});
		});
	},
	comCounselLectureSelect : function(){
		$('input[name="lecture_name"]').change(function(){
			if(($('input[name="lecture_name"]:checked').length) >= 1 ){ //체크박스 체크 갯수 1이상일때
				$("#lecture-result .select-lecture-list").show(); //선택된 리스트 보여줌
				/*
				if($('#lecture-result').find('.select-lecture-list').length <= 0 ){ //선택된 리스트 안에 ul없을때
					$('#lecture-result').append("<ul class='select-lecture-list'></ul>"); //ul 추가
				}*/
			} else { //체크박스 체크 갯수 1이상 아닐때
				$("#lecture-result .select-lecture-list").empty().hide(); //선택된 리스트 비움
			}

			if($(this).is(":checked")){ // checkbox가 체크인 경우

				var value = $(this).val(); //체크박스 value 가져옴
				var valuebeforeStr = value;
				//var valueafterStr = valuebeforeStr.split('|'); //체크박스 value | 문자열 기준으로 나눔

				var li = $("<li>")  //체크가 된 강좌를 추가 li 태그로 추가
					.addClass('select-item')
					.attr('data-value',value) // data-value에 value 값 동일하게 넣어줌
					.append( $('<input type="hidden" name="course_name" value="'+value+'" />') )  // span에 나눈 문자열 첫번째꺼만 넣어줌
					.append( $('<span>').html(value) )  // span에 나눈 문자열 첫번째꺼만 넣어줌
					.append( $('<a>').attr('href','#').text('닫기').addClass('delete-btn').on('click',function(e){ //삭제버튼 추가
						e.preventDefault();
						Application.comCounselLectureSelectDelete($(this).parent().attr('data-value'));
					})) ;
				$("#lecture-result .select-lecture-list").append(li);

				Application.lectureCount++;

			} else { //checkbox가 체크해제인 경우
				var value = $(this).val(); //체크 해제된 value
				$('#lecture-result > ul').find('li.select-item[data-value="'+value+'"]').remove(); //선택된 리스트 중에 data-value 값이 value인것을 찾아 지워준다
				Application.lectureCount--;
			}
			//console.log(selectedVals);
		});
	},
	comCounselLectureSelectDelete : function(value){
		$('#lecture-result > ul').find('li.select-item[data-value="'+value+'"]').remove();
		$('input[name="lecture_name"][value="'+value+'"]').removeAttr('checked').next('label').removeClass('on');

		Application.lectureCount--;

		// $(".totalP span.total-select").html(lecture_count+"개 과목"); //선택한 과목 텍스트로 보여줌.

		if(Application.lectureCount == 0){ //선택된 강좌가 0일때 선택된 강좌 리스트 지운다
			$('#lecture-result .select-lecture-list').empty().hide();
			$('#lecture-result .select-lecture-list .select-item').remove();
		}
		return false;
	},
	textAreaAutoHeight : function(){
		var textEle = $('textarea');
		textEle[0].style.height = 'auto';
		var textEleHeight = textEle.prop('scrollHeight');
		textEle.css('height', textEleHeight);
	}
};

// swiper slider 랜덤
function returnIndex(slidElement){
	//console.log("random");
	var randomIndex = Math.floor(Math.random()*($(slidElement+' .swiper-slide:not(.swiper-slide-duplicate)').length));
	return parseInt(randomIndex);
}

function swiperAutoplayStop(el){
	el.autoplay.stop();
	//console.log("오토플레이 정지");
}

function swiperAutoplayStart(el) {
	el.autoplay.start();
	//console.log("오토플레이 시작");
}

function closePopup() {
	$.magnificPopup.close();
}

function scrollStyle(target){
	$(target).mCustomScrollbar({
		theme:"minimal-dark",
		scrollbarPosition:"inside",
		scrollButtons:{
			enable:false,
		},
		autoExpandScrollbar:false,
		autoDraggerLength:true,
		autoHideScrollbar:false,
		alwaysShowScrollbar: 0,
		mouseWheel:{
			preventDefault:true,
		},
		advanced:{
			autoExpandHorizontalScroll:false,
			updateOnContentResize: true
		}
	});
}

function getParam(sname) {
	var params = location.search.substr(location.search.indexOf("?") + 1);
	var sval = "";
	params = params.split("&");
	for (var i = 0; i < params.length; i++) {
		temp = params[i].split("=");
		if ([temp[0]] == sname) { sval = temp[1]; }
	}
	return sval;
}

function commonCurrent(currentTop,currentLeft){

	if( currentTop != null ){
		//console.log(currentTop);
		//$('[data-toggle="common-menu-list"] .submenu').eq(currentTop).addClass("active");
		$('[data-toggle="common-menu-list"] .submenu[data-value=process'+currentTop+']').addClass("active");
		
	}

	if( currentLeft != null ){
		//console.log(currentLeft);
		$('[data-toggle="side-menu"] .level-1 .parent').eq(currentLeft).addClass("current");
	}

}
$(function(){
	//regexs.init();
	//validation.init();
	Application.init();
});

// //# sourceMappingURL=common.js.map
