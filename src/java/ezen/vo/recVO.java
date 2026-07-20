/**
 * @프로젝트명	:	ezenrec
 * @패키지명	:	ezenrec.vo
 * @클래스명	:	recVO.java
 */

package ezen.vo;

import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

/**
 * @작성자		:	함경환
 * @작성일		:	Sep 29, 2022 / 10:15:54 AM
 *
 * @변경자		:   송정현
 * @변경일		:	Oct 04, 2022 / 16:19:00 PM
 *
 * @변경내용 ===================
 *
 * =============================
 */

public class recVO
{
	private int		rNo;													//	recruit Number				알선 정보 등록 일련 번호
	private char	rCate;													//	recruit Category			알선 정보 구분
	private String	rMName;													//	recruit Manager Name		알선 정보 담당자 성명
	private String	rMTel;													//	recruit Manager Telephone	알선 정보 담당자 전화번호
	private String	rMEmail;												//	recruit Manager Email		알선 정보 담당자 이메일
	private String	rTitle;													//	recruit Title				알선 정보 채용 공고명
	private String	rWorks;													//	recruit Works				알선 정보 채용 담당업무
	private Date	rWDate;													//	recruit Write Date			알선 정보 등록 일자
	private Date	rSDate;													//	recruit Start Date			채용 시작 일자
	private Date	rEDate;													//	recruit End Date			채용 마감 일자
	private boolean	rRegular;												//	recruit Regular				상시 채용 여부
	private boolean	rCFlag;													//	recruit Close Flag			알선 정보 마감 여부
	private Date	rCDate;													//	recruit Close Date			알선 정보 마감 처리 일자
	private String	rCrr;													//	recruit Career				지원 자격 경력 조건
	private int		rCrrMin;												//	recruit Career Min			지원 자격의 최소 경력
	private int		rCrrMax;												//	recruit Career Max			지원 자격의 최대 경력
	private String	rEdu;													//	recruit Education			지원 자격의 학력 조건
	private String	rEType;													//	recruit Employ Type			근무 조건의 고용 형태
	private String	rPType;													//	recruit Pay Type			근무 조건의 급여 형태
	private int		rPMin;													//	recruit Pay Min				급여의 최저 금액
	private int		rPMax;													//	recruit Pay Max				급여의 최대 금액
	private int		rPBonus;												//	recruit Pay Bonus			근무 조건의 상여금 금액
	private String	rDType;													//	recruit Day Type			근무 조건의 근무 형태
	private String	rMeal;													//	recruit Meal				근무 조건의 식사(비) 제공
	private boolean	rMil;													//	recruit Military			지원 자격의 병역 형태
	private String	rLicense;												//	recruit License				지원 자격의 요구 자격증
	private String	rMajor;													//	recruit Major				지원 자격의 요구 전공
	private String	rEtc;													//	recruit Etc					지원 자격의 기타 우대 사항
	private boolean	rTeam;													//	recruit Team Recommend		알선 정보의 지원팀 추천 여부
	private boolean	rTeacher;												//	recruit Teacher Recommend	알선 정보의 강사 추천 여부
	private Time	rWSTime;												//	recruit Work Start Time		근무 조건의 근무 시작 시간
	private Time	rWETime;												//	recruit Work End Time		근무 조건의 근무 마감 시간
	private comVO	vo;														//	companyVO					업체 정보 객체

	// 기본 생성자
	public recVO() {}

	//request를 인자로 받는 생성자
	//6일(금요일) 회의 해보기     ERROR 값 cNo - comVO

	// request에서 파싱하는 생성자
	// 인풋 폼에서 받아오는 문자열로 생성
	public recVO(HttpServletRequest request)
	{
	 // request에서 파싱
		String	recCategory			= request.getParameter("rCate"			);		// recruit Category         	알선 정보 구분
		String	recManagerName		= request.getParameter("rMName"			);		// recruit Manager Name     	알선 정보 담당자 성명
		String	recManagerTelephone	= request.getParameter("rMTel"			);		// recruit Manager Telephone	알선 정보 담당자 전화번호
		String	recManagerEmail		= request.getParameter("rMEmail"		);		// recruit Manager Email    	알선 정보 담당자 이메일
		String	recTitle			= request.getParameter("rTitle"			);		// recruit Title            	알선 정보 채용 공고명
		String	recWorks			= request.getParameter("rWorks"			);		// recruit Works            	알선 정보 채용 담당업무
		String	recStartDate		= request.getParameter("rSDate"			);		// recruit Start Date       	채용 시작 일자
		String	recEndDate			= request.getParameter("rEDate"			);		// recruit End Date         	채용 마감 일자
		String	recRegular			= request.getParameter("rRegular"		);		// recruit Regular          	상시 채용 여부
		String	recCareerMin		= request.getParameter("rCrrMin"		);		// recruit Career Min       	지원 자격의 최소 경력
		String	recCareerMax		= request.getParameter("rCrrMax"		);		// recruit Career Max       	지원 자격의 최대 경력
		String	recPayType			= request.getParameter("rPType"			);		// recruit Pay Type         	근무 조건의 급여 형태
		String	recPayMin			= request.getParameter("rPMin"			);		// recruit Pay Min          	급여의 최저 금액
		String	recPayMax			= request.getParameter("rPMax"			);		// recruit Pay Max          	급여의 최대 금액
		String	recPayBonus			= request.getParameter("rPBonus"		);		// recruit Pay Bonus        	근무 조건의 상여금 금액
		String	recMilitary			= request.getParameter("rMil"			);		// recruit Military         	지원 자격의 병역 형태
		String	recTeamRecommend	= request.getParameter("rTeam"			);		// recruit Team Recommend   	알선 정보의 지원팀 추천 여부
		String	recTeacherRecommend	= request.getParameter("rTeacher"		);		// recruit Teacher Recommend	알선 정보의 강사 추천 여부
		String	recWorkStartTime	= request.getParameter("rWSTime"		);		// recruit Work Start Time  	근무 조건의 근무 시작 시간
		String	recWorkEndTime		= request.getParameter("rWETime"		);		// recruit Work End Time    	근무 조건의 근무 마감 시간
		String	companyNo			= request.getParameter("cNo"			);		// companyVO                	업체 정보 객체
		String[] recCareer			= request.getParameterValues("rCrr"		);		// recruit Career           	지원 자격 경력 조건
		String[] recEducation		= request.getParameterValues("rEdu"		);		// recruit Education        	지원 자격의 학력 조건
		String[] recEmployType		= request.getParameterValues("rEType"	);		// recruit Employ Type      	근무 조건의 고용 형태
		String[] recDayType			= request.getParameterValues("rDType"	);		// recruit Day Type         	근무 조건의 근무 형태
		String[] recMeal			= request.getParameterValues("rMeal"	);		// recruit Meal             	근무 조건의 식사(비) 제공
		String[] recLicense			= request.getParameterValues("rLicense"	);		// recruit License          	지원 자격의 요구 자격증
		String[] recMajor			= request.getParameterValues("rMajor"	);		// recruit Major            	지원 자격의 요구 전공
		String[] recEtc				= request.getParameterValues("rEtc"		);		// recruit Etc              	지원 자격의 기타 우대 사항

		System.out.println("recCategory         : " + recCategory			);
		System.out.println("recManagerName      : " + recManagerName		);
		System.out.println("recManagerTelephone : " + recManagerTelephone	);
		System.out.println("recManagerEmail     : " + recManagerEmail		);
		System.out.println("recTitle            : " + recTitle				);
		System.out.println("recWorks            : " + recWorks				);
		System.out.println("recStartDate        : " + recStartDate			);
		System.out.println("recEndDate          : " + recEndDate			);
		System.out.println("recRegular          : " + recRegular			);
		System.out.println("recCareer           : " + recCareer				);
		System.out.println("recCareerMin        : " + recCareerMin			);
		System.out.println("recCareerMax        : " + recCareerMax			);
		System.out.println("recEducation        : " + recEducation			);
		System.out.println("recEmployType       : " + recEmployType			);
		System.out.println("recPayType          : " + recPayType			);
		System.out.println("recPayMin           : " + recPayMin				);
		System.out.println("recPayMax           : " + recPayMax				);
		System.out.println("recPayBonus         : " + recPayBonus			);
		System.out.println("recDayType          : " + recDayType			);
		System.out.println("recMeal             : " + recMeal				);
		System.out.println("recMilitary         : " + recMilitary			);
		System.out.println("recLicense          : " + recLicense			);
		System.out.println("recMajor            : " + recMajor				);
		System.out.println("recEtc              : " + recEtc				);
		System.out.println("recTeamRecommend    : " + recTeamRecommend		);
		System.out.println("recTeacherRecommend : " + recTeacherRecommend	);
		System.out.println("recWorkStartTime    : " + recWorkStartTime		);
		System.out.println("recWorkEndTime      : " + recWorkEndTime		);
		System.out.println("companyNo           : " + companyNo				);



		//유효값 체크
		if(recCategory			== null || recCategory.equals("")			) {recCategory			= "ERROR";		};				//알선 정보 구분
//		if(recManagerName		== null || recManagerName.equals("")		) {recManagerName		= "";			};				//알선 정보 담당자 성명
//		if(recManagerTelephone	== null || recManagerTelephone.equals("")	) {recManagerTelephone	= "";			};				//알선 정보 담당자 전화번호
//		if(recManagerEmail		== null || recManagerEmail.equals("")		) {recManagerEmail		= "";			};				//알선 정보 담당자 이메일
		if(recTitle				== null || recTitle.equals("")				) {recTitle				= "ERROR";		};				//알선 정보 채용 공고명
		if(recWorks				== null || recWorks.equals("")				) {recWorks				= "ERROR";		};				//알선 정보 채용 담당업무
//		if(recStartDate			== null || recStartDate.equals("")			) {recStartDate			= "";			};				//채용 시작 일자
//		if(recEndDate			== null || recEndDate.equals("")			) {recEndDate			= "";			};				//채용 마감 일자
		if(recRegular			== null || recRegular.equals("")			) {recRegular			= "ERROR";		};				//상시 채용 여부
		if(recCareerMin			== null || recCareerMin.equals("")			) {recCareerMin			= "0";			};				//지원 자격의 최소 경력
		if(recCareerMax			== null || recCareerMax.equals("")			) {recCareerMax			= "0";			};				//지원 자격의 최대 경력
		if(recPayType			== null || recPayType.equals("")			) {recPayType			= "ERROR";		};				//근무 조건의 급여 형태
		if(recPayMin			== null || recPayMin.equals("")				) {recPayMin			= "0";			};				//급여의 최저 금액
		if(recPayMax			== null || recPayMax.equals("")				) {recPayMax			= "0";			};				//급여의 최대 금액
		if(recPayBonus			== null || recPayBonus.equals("")			) {recPayBonus			= "0";			};				//근무 조건의 상여금 금액
//		if(recMilitary			== null || recMilitary.equals("")			) {recMilitary			= "";			};				//지원 자격의 병역 형태
		if(recTeamRecommend		== null || recTeamRecommend.equals("")		) {recTeamRecommend		= "0";		};				//알선 정보의 지원팀 추천 여부
		if(recTeacherRecommend	== null || recTeacherRecommend.equals("")	) {recTeacherRecommend	= "0";		};				//알선 정보의 강사 추천 여부
		if(recWorkStartTime		== null || recWorkStartTime.equals("")		) {recWorkStartTime		= "00:00:00";	};				//근무 조건의 근무 시작 시간
		if(recWorkEndTime		== null || recWorkEndTime.equals("")		) {recWorkEndTime		= "00:00:00";	};				//근무 조건의 근무 마감 시간
		if(companyNo			== null || companyNo.equals("")		        ) {companyNo      		= "ERROR";		};				//근무 조건의 근무 마감 시간

		//앞뒤 빈칸제거
		recCategory			= recCategory.trim();
		recManagerName		= recManagerName.trim();
		recManagerTelephone	= recManagerTelephone.trim();
		recManagerEmail		= recManagerEmail.trim();
		recTitle			= recTitle.trim();
		recWorks			= recWorks.trim();
		recStartDate		= recStartDate.trim();
		recEndDate			= recEndDate.trim();
		recRegular			= recRegular.trim();
		recCareerMin		= recCareerMin.trim();
		recCareerMax		= recCareerMax.trim();
		recPayType			= recPayType.trim();
		recPayMin			= recPayMin.trim();
		recPayMax			= recPayMax.trim();
		recPayBonus			= recPayBonus.trim();
		recMilitary			= recMilitary.trim();
		recTeamRecommend	= recTeamRecommend.trim();
		recTeacherRecommend	= recTeacherRecommend.trim();
		recWorkStartTime	= recWorkStartTime.trim();
		recWorkEndTime		= recWorkEndTime.trim();
		companyNo			= companyNo.trim();
		
		if(recWorkStartTime.length()  == 5) { recWorkStartTime += ":00"; }
		if(recWorkEndTime.length()    == 5) { recWorkEndTime   += ":00"; }

		//유효 범위 체크
		String regex = "^[A-D]";
		if( !recCategory.matches(regex) ) { recCategory="ERROR"; } //카테고리

		regex = "^[0-1]";
//		if( !recCloseFlag.matches(regex) ) {recCloseFlag ="ERROR"; } //마감여부

		//n-n 여부 들어갈지말지 내일이야기해봐요.
		regex = "^[0-1]";
		if( !recTeamRecommend.matches(regex) ) {recTeamRecommend ="ERROR"; } //학원추천
		regex = "^[0-1]";
		if( !recTeacherRecommend.matches(regex) ) {recTeacherRecommend ="ERROR"; } //강사추천

		System.out.println("recCategory         : " + recCategory			);
		System.out.println("recManagerName      : " + recManagerName		);
		System.out.println("recManagerTelephone : " + recManagerTelephone	);
		System.out.println("recManagerEmail     : " + recManagerEmail		);
		System.out.println("recTitle            : " + recTitle				);
		System.out.println("recWorks            : " + recWorks				);
		System.out.println("recStartDate        : " + recStartDate			);
		System.out.println("recEndDate          : " + recEndDate			);
		System.out.println("recRegular          : " + recRegular			);
		System.out.println("recCareer           : " + recCareer				);
		System.out.println("recCareerMin        : " + recCareerMin			);
		System.out.println("recCareerMax        : " + recCareerMax			);
		System.out.println("recEducation        : " + recEducation			);
		System.out.println("recEmployType       : " + recEmployType			);
		System.out.println("recPayType          : " + recPayType			);
		System.out.println("recPayMin           : " + recPayMin				);
		System.out.println("recPayMax           : " + recPayMax				);
		System.out.println("recPayBonus         : " + recPayBonus			);
		System.out.println("recDayType          : " + recDayType			);
		System.out.println("recMeal             : " + recMeal				);
		System.out.println("recMilitary         : " + recMilitary			);
		System.out.println("recLicense          : " + recLicense			);
		System.out.println("recMajor            : " + recMajor				);
		System.out.println("recEtc              : " + recEtc				);
		System.out.println("recTeamRecommend    : " + recTeamRecommend		);
		System.out.println("recTeacherRecommend : " + recTeacherRecommend	);
		System.out.println("recWorkStartTime    : " + recWorkStartTime		);
		System.out.println("recWorkEndTime      : " + recWorkEndTime		);
		System.out.println("companyNo           : " + companyNo				);

		// 셋터를 이용해 VO에 값을 넣는다
		if(recCategory			!= null && !recCategory.equals("") )			{ this.setrCate(		recCategory.charAt(0)					); }			// recruit Category				알선 정보 구분
		if(recManagerName		!= null && !recManagerName.equals("") )			{ this.setrMName(		recManagerName							); }			// recruit Manager Name			알선 정보 담당자 성명
		if(recManagerTelephone	!= null && !recManagerTelephone.equals("") )	{ this.setrMTel(		recManagerTelephone						); }			// recruit Manager Telephone	알선 정보 담당자 전화번호
		if(recManagerEmail		!= null && !recManagerEmail.equals("") )		{ this.setrMEmail(		recManagerEmail							); }			// recruit Manager Email		알선 정보 담당자 이메일
		if(recTitle				!= null && !recTitle.equals("") )				{ this.setrTitle(		recTitle								); }			// recruit Title				알선 정보 채용 공고명
		if(recWorks				!= null && !recWorks.equals("") )				{ this.setrWorks(		recWorks								); }			// recruit Works				알선 정보 채용 담당업무
		if(recCareerMin			!= null )										{ this.setrCrrMin(		recCareerMin							); }			// recruit Career Min			지원 자격의 최소 경력
		if(recCareerMax			!= null )										{ this.setrCrrMax(		recCareerMax							); }			// recruit Career Max			지원 자격의 최대 경력
		if(recPayType			!= null && !recPayType.equals("") )				{ this.setrPType(		recPayType								); }			// recruit Pay Type				근무 조건의 급여 형태
		if(recPayMin			!= null )										{ this.setrPMin(		recPayMin								); }			// recruit Pay Min				급여의 최저 금액
		if(recPayMax			!= null )										{ this.setrPMax(		recPayMax								); }			// recruit Pay Max				급여의 최대 금액
		if(recPayBonus			!= null )										{ this.setrPBonus(		recPayBonus								); }			// recruit Pay Bonus			근무 조건의 상여금 금액
		if(recRegular			!= null && !recRegular.equals("") )				{ this.setrRegular(		this.checkBoolean(recRegular)			); }			// recruit Regular				상시 채용 여부
		if(recMilitary			!= null && !recMilitary.equals("") )			{ this.setrMil(			this.checkBoolean(recMilitary)			); }			// recruit Military				지원 자격의 병역 형태
		if(recTeamRecommend		!= null && !recTeamRecommend.equals("") )		{ this.setrTeam(		this.checkBoolean(recTeamRecommend)		); }			// recruit Team Recommend		알선 정보의 지원팀 추천 여부
		if(recTeacherRecommend	!= null && !recTeacherRecommend.equals("") )	{ this.setrTeacher(		this.checkBoolean(recTeacherRecommend)	); }			// recruit Teacher Recommend	알선 정보의 강사 추천 여부
		if(recStartDate			!= null && !recStartDate.equals("") )			{ this.setrSDate(		java.sql.Date.valueOf(recStartDate)		); }			// recruit Start Date			채용 시작 일자
		if(recEndDate			!= null && !recEndDate.equals("") )				{ this.setrEDate(		java.sql.Date.valueOf(recEndDate)		); }			// recruit End Date				채용 마감 일자
		if(recWorkStartTime		!= null && recWorkStartTime.length() == 8 )		{ this.setrWSTime(		java.sql.Time.valueOf(recWorkStartTime)	); }			// recruit Work Start Time		근무 조건의 근무 시작 시간
		if(recWorkEndTime		!= null && recWorkEndTime.length() == 8 )		{ this.setrWETime(		java.sql.Time.valueOf(recWorkEndTime)	); }			// recruit Work End Time		근무 조건의 근무 마감 시간
		if(recCareer			!= null )                          				{ this.setrCrr(			this.arryToString(recCareer)			); }			// recruit Career				지원 자격 경력 조건
		if(recEducation			!= null )                           			{ this.setrEdu(			this.arryToString(recEducation)			); }			// recruit Education			지원 자격의 학력 조건
		if(recEmployType		!= null )                           			{ this.setrEType(		this.arryToString(recEmployType)		); }			// recruit Employ Type			근무 조건의 고용 형태
		if(recDayType			!= null )                         				{ this.setrDType(		this.arryToString(recDayType)			); }			// recruit Day Type				근무 조건의 근무 형태
		if(recMeal				!= null )                       				{ this.setrMeal(		this.arryToString(recMeal)				); }			// recruit Meal					근무 조건의 식사(비) 제공
		if(recLicense			!= null )                         				{ this.setrLicense(		this.arryToString(recLicense)			); }			// recruit License				지원 자격의 요구 자격증
		if(recMajor				!= null )                          				{ this.setrMajor(		this.arryToString(recMajor)				); }			// recruit Major				지원 자격의 요구 전공
		if(recEtc				!= null )                        				{ this.setrEtc(			this.arryToString(recEtc)				); }			// recruit Etc					지원 자격의 기타 우대 사항

		this.vo = new comVO();
		this.vo.setcNo(companyNo);
		System.out.print("create Vo");
		this.PrintInfo();
	}

	// 모든 인자를 받는 생성자
	// DB에서 읽어와 생성할때 사용
	public recVO(
		int		recNumber,													//	recruit Number				알선 정보 등록 일련 번호
		char	recCategory,												//	recruit Category			알선 정보 구분
		String	recManagerName,												//	recruit Manager Name		알선 정보 담당자 성명
		String	recManagerTelephone,										//	recruit Manager Telephone	알선 정보 담당자 전화번호
		String	recManagerEmail,											//	recruit Manager Email		알선 정보 담당자 이메일
		String	recTitle,													//	recruit Title				알선 정보 채용 공고명
		String	recWorks,													//	recruit Works				알선 정보 채용 담당업무
		Date	recWriteDate,												//	recruit Write Date			알선 정보 등록 일자
		Date	recStartDate,												//	recruit Start Date			채용 시작 일자
		Date	recEndDate,													//	recruit End Date			채용 마감 일자
		boolean	recRegular,													//	recruit Regular				상시 채용 여부
		boolean	recCloseFlag,												//	recruit Close Flag			알선 정보 마감 여부
		Date	recCloseDate,												//	recruit Close Date			알선 정보 마감 처리 일자
		String	recCareer,													//	recruit Career				지원 자격 경력 조건
		int		recCareerMin,												//	recruit Career Min			지원 자격의 최소 경력
		int		recCareerMax,												//	recruit Career Max			지원 자격의 최대 경력
		String	recEducation,												//	recruit Education			지원 자격의 학력 조건
		String	recEmployType,												//	recruit Employ Type			근무 조건의 고용 형태
		String	recPayType,													//	recruit Pay Type			근무 조건의 급여 형태
		int		recPayMin,													//	recruit Pay Min				급여의 최저 금액
		int		recPayMax,													//	recruit Pay Max				급여의 최대 금액
		int		recPayBonus,												//	recruit Pay Bonus			근무 조건의 상여금 금액
		String	recDayType,													//	recruit Day Type			근무 조건의 근무 형태
		String	recMeal,													//	recruit Meal				근무 조건의 식사(비) 제공
		boolean	recMilitary,												//	recruit Military			지원 자격의 병역 형태
		String	recLicense,													//	recruit License				지원 자격의 요구 자격증
		String	recMajor,													//	recruit Major				지원 자격의 요구 전공
		String	recEtc,														//	recruit Etc					지원 자격의 기타 우대 사항
		boolean	recTeamRecommend,											//	recruit Team Recommend		알선 정보의 지원팀 추천 여부
		boolean	recTeacherRecommend,										//	recruit Teacher Recommend	알선 정보의 강사 추천 여부
		Time	recWorkStartTime,											//	recruit Work Start Time		근무 조건의 근무 시작 시간
		Time	recWorkEndTime,												//	recruit Work End Time		근무 조건의 근무 마감 시간
		comVO	companyVO													//	companyVO					업체 정보 객체
		)
	{
		this.setrNo(		recNumber			);							//	recruit Number				알선 정보 등록 일련 번호
		this.setrCate(		recCategory			);							//	recruit Category			알선 정보 구분
		this.setrMName(		recManagerName		);							//	recruit Manager Name		알선 정보 담당자 성명
		this.setrMTel(		recManagerTelephone	);							//	recruit Manager Telephone	알선 정보 담당자 전화번호
		this.setrMEmail(	recManagerEmail		);							//	recruit Manager Email		알선 정보 담당자 이메일
		this.setrTitle(		recTitle			);							//	recruit Title				알선 정보 채용 공고명
		this.setrWorks(		recWorks			);							//	recruit Works				알선 정보 채용 담당업무
		this.setrWDate(		recWriteDate		);							//	recruit Write Date			알선 정보 등록 일자
		this.setrSDate(		recStartDate		);							//	recruit Start Date			채용 시작 일자
		this.setrEDate(		recEndDate			);							//	recruit End Date			채용 마감 일자
		this.setrRegular(	recRegular			);							//	recruit Regular				상시 채용 여부
		this.setrCFlag(		recCloseFlag		);							//	recruit Close Flag			알선 정보 마감 여부
		this.setrCDate(		recCloseDate		);							//	recruit Close Date			알선 정보 마감 처리 일자
		this.setrCrr(		recCareer			);							//	recruit Career				지원 자격 경력 조건
		this.setrCrrMin(	recCareerMin		);							//	recruit Career Min			지원 자격의 최소 경력
		this.setrCrrMax(	recCareerMax		);							//	recruit Career Max			지원 자격의 최대 경력
		this.setrEdu(		recEducation		);							//	recruit Education			지원 자격의 학력 조건
		this.setrEType(		recEmployType		);							//	recruit Employ Type			근무 조건의 고용 형태
		this.setrPType(		recPayType			);							//	recruit Pay Type			근무 조건의 급여 형태
		this.setrPMin(		recPayMin			);							//	recruit Pay Min				급여의 최저 금액
		this.setrPMax(		recPayMax			);							//	recruit Pay Max				급여의 최대 금액
		this.setrPBonus(	recPayBonus			);							//	recruit Pay Bonus			근무 조건의 상여금 금액
		this.setrDType(		recDayType			);							//	recruit Day Type			근무 조건의 근무 형태
		this.setrMeal(		recMeal				);							//	recruit Meal				근무 조건의 식사(비) 제공
		this.setrMil(		recMilitary			);							//	recruit Military			지원 자격의 병역 형태
		this.setrLicense(	recLicense			);							//	recruit License				지원 자격의 요구 자격증
		this.setrMajor(		recMajor			);							//	recruit Major				지원 자격의 요구 전공
		this.setrEtc(		recEtc				);							//	recruit Etc					지원 자격의 기타 우대 사항
		this.setrTeam(		recTeamRecommend	);							//	recruit Team Recommend		알선 정보의 지원팀 추천 여부
		this.setrTeacher(	recTeacherRecommend	);							//	recruit Teacher Recommend	알선 정보의 강사 추천 여부
		this.setrWSTime(	recWorkStartTime	);							//	recruit Work Start Time		근무 조건의 근무 시작 시간
		this.setrWETime(	recWorkEndTime		);							//	recruit Work End Time		근무 조건의 근무 마감 시간
		this.setVo(			companyVO			);							//	companyVO					업체 정보 객체
	}

	//getters
	public int		getrNo()		{ return this.rNo;		}					//	recruit Number				알선 정보 등록 일련 번호
	public char		getrCate()		{ return this.rCate;	}					//	recruit Category			알선 정보 구분
	public String	getrMName()		{ return this.rMName;	}					//	recruit Manager Name		알선 정보 담당자 성명
	public String	getrMTel()		{ return this.rMTel;	}					//	recruit Manager Telephone	알선 정보 담당자 전화번호
	public String	getrMEmail()	{ return this.rMEmail;	}					//	recruit Manager Email		알선 정보 담당자 이메일
	public String	getrTitle()		{ return this.rTitle;	}					//	recruit Title				알선 정보 채용 공고명
	public String	getrWorks()		{ return this.rWorks;	}					//	recruit Works				알선 정보 채용 담당업무
	public Date		getrWDate()		{ return this.rWDate;	}					//	recruit Write Date			알선 정보 등록 일자
	public Date		getrSDate()		{ return this.rSDate;	}					//	recruit Start Date			채용 시작 일자
	public Date		getrEDate()		{ return this.rEDate;	}					//	recruit End Date			채용 마감 일자
	public boolean	isrRegular()	{ return this.rRegular;	}					//	recruit Regular				상시 채용 여부
	public boolean	isrCFlag()		{ return this.rCFlag;	}					//	recruit Close Flag			알선 정보 마감 여부
	public Date		getrCDate()		{ return this.rCDate;	}					//	recruit Close Date			알선 정보 마감 처리 일자
	public String	getrCrr()		{ return this.rCrr;		}					//	recruit Career				지원 자격 경력 조건
	public int		getrCrrMin()	{ return this.rCrrMin;	}					//	recruit Career Min			지원 자격의 최소 경력
	public int		getrCrrMax()	{ return this.rCrrMax;	}					//	recruit Career Max			지원 자격의 최대 경력
	public String	getrEdu()		{ return this.rEdu;		}					//	recruit Education			지원 자격의 학력 조건
	public String	getrEType()		{ return this.rEType;	}					//	recruit Employ Type			근무 조건의 고용 형태
	public String	getrPType()		{ return this.rPType;	}					//	recruit Pay Type			근무 조건의 급여 형태
	public int		getrPMin()		{ return this.rPMin;	}					//	recruit Pay Min				급여의 최저 금액
	public int		getrPMax()		{ return this.rPMax;	}					//	recruit Pay Max				급여의 최대 금액
	public int		getrPBonus()	{ return this.rPBonus;	}					//	recruit Pay Bonus			근무 조건의 상여금 금액
	public String	getrDType()		{ return this.rDType;	}					//	recruit Day Type			근무 조건의 근무 형태
	public String	getrMeal()		{ return this.rMeal;	}					//	recruit Meal				근무 조건의 식사(비) 제공
	public boolean	isrMil()		{ return this.rMil;		}					//	recruit Military			지원 자격의 병역 형태
	public String	getrLicense()	{ return this.rLicense;	}					//	recruit License				지원 자격의 요구 자격증
	public String	getrMajor()		{ return this.rMajor;	}					//	recruit Major				지원 자격의 요구 전공
	public String	getrEtc()		{ return this.rEtc;		}					//	recruit Etc					지원 자격의 기타 우대 사항
	public boolean	isrTeam()		{ return this.rTeam;	}					//	recruit Team Recommend		알선 정보의 지원팀 추천 여부
	public boolean	isrTeacher()	{ return this.rTeacher;	}					//	recruit Teacher Recommend	알선 정보의 강사 추천 여부
	public Time		getrWSTime()	{ return this.rWSTime;	}					//	recruit Work Start Time		근무 조건의 근무 시작 시간
	public Time		getrWETime()	{ return this.rWETime;	}					//	recruit Work End Time		근무 조건의 근무 마감 시간
	public comVO	getVo()			{ return this.vo;		}					//	companyVO					업체 정보 객체
	public int		getVoNO()		{ return vo.getcNo();	}					//	company number				업체 등록 일련번호
	public String	getVoName()		{ return vo.getcName(); }					//	company number				업체 등록 일련번호

	// 카테고리 변환
	public String	getCategoryTag()
	{
		if(this.getrCate() == 0) return null;
		String	result	= "";
		switch (this.getrCate())
		{
			case 'A': result = "IT / 개발자";	 break;
			case 'B': result = "디자이너";	 break;
			case 'C': result = "건축 / 설계";	 break;
			case 'D': result = "세무 / 회계";	 break;
			default : result = "";			 break;
		}
		return result;
	}
	// 상시채용 여부
	public String	getRegularTag()		{ return (this.isrRegular()) ? "상시채용" : "상시아님" ; }
	// 알선 마감 여부
	public String	getCloseFlagTag()	{ return (this.isrCFlag()) ? "마감" : "채용" ; }
	// 경력 구분
	public List<String>	getCareerTag()
	{
		if(this.getrCrr() == null || this.getrCrr().equals("")) return null;
		List<String> list = null;
		List<String> result = new ArrayList<String>();
		list = Arrays.asList(this.getrCrr().trim().split(":"));
		for( String key : list)
		{
			key = key.trim();
			switch (key)
			{
				case "A" : result.add("전체"); break;
				case "B" : result.add("신입"); break;
				case "C" : result.add("경력"); break;
				case "D" : result.add("무관"); break;
				default	 : break;
			}
		}
		return result;
	}
	// 학력 구분
	public List<String>	getEduTag()
	{
		if(this.getrEdu() == null || this.getrEdu().equals("")) return null;
		List<String> list = null;
		List<String> result = new ArrayList<String>();
		list = Arrays.asList(this.getrEdu().trim().split(":"));
		for( String key : list)
		{
			key = key.trim();
			switch (key)
			{
				case "A" : result.add("고졸"); break;
				case "B" : result.add("초대졸"); break;
				case "C" : result.add("학사"); break;
				case "D" : result.add("석사"); break;
				case "E" : result.add("박사"); break;
				case "F" : result.add("무관"); break;
				default	 : break;
			}
		}

		return result;
	}
	// 고용 형태
	public List<String>	getETypeTag()
	{
		if(this.getrEType() == null || this.getrEType().equals("")) return null;
		List<String> list = null;
		List<String> result = new ArrayList<String>();
		list = Arrays.asList(this.getrEType().trim().split(":"));
		for( String key : list)
		{
			key = key.trim();
			switch (key)
			{
				case "A" : result.add("정규직"); break;
				case "B" : result.add("파견근로"); break;
				default	 : break;
			}
		}
		return result;
	}
	// 급여 형태
	public List<String>	getPTypeTag()
	{
		if(this.getrPType() == null || this.getrPType().equals("")) return null;
		List<String> list = null;
		List<String> result = new ArrayList<String>();
		list = Arrays.asList(this.getrPType().trim().split(":"));
		for( String key : list)
		{
			key = key.trim();
			switch (key)
			{
				case "A" : result.add("연봉"); break;
				case "B" : result.add("월급"); break;
				case "C" : result.add("면접 후 결정"); break;
				default	 : break;
			}
		}
		return result;
	}
	// 근무 형태 (주몇일)
	public String	getDTypeTag()
	{
		if(this.getrDType() == null || this.getrDType().equals("")) return null;
		String	result	= "";
		switch (this.getrDType())
		{
			case "5" : result = "주 5일"; break;
			case "6" : result = "주 6일"; break;
			case "4" : result = "주 4일"; break;
			case "3" : result = "주 3일"; break;
			case "2" : result = "주 2일"; break;
			case "1" : result = "주 1일"; break;
			case "7" : result = "주 7일"; break;
			default	 : break;
		}
		return result;
	}
	// 식비 제공
	public String	getMealTag()
	{
		if(this.getrMeal() == null || this.getrMeal().equals("")) return null;
		String	result	= "";
		switch (this.getrMeal())
		{
			case "0" : result = "미지급"; break;
			case "1" : result = "1식"; break;
			case "2" : result = "2식"; break;
			case "3" : result = "3식"; break;
			case "4" : result = "중식비 지급"; break;
			default	 : break;
		}
		return result;
	}
	// 자격증
	public List<String>	getLicenseTag()
	{
		if(this.getrLicense() == null || this.getrLicense().equals("")) return null;
		List<String> list = null;
		list = Arrays.asList(this.getrLicense().trim().split(":"));
		return list;
	}
	// 전공
	public List<String>	getMajorTag()
	{
		if(this.getrMajor() == null || this.getrMajor().equals("")) return null;
		List<String> list = null;
		list = Arrays.asList(this.getrMajor().trim().split(":"));
		return list;
	}
	// 기타 우대 사항
	public List<String>	getETCTag()
	{
		if(this.getrEtc() == null || this.getrEtc().equals("")) return null;
		List<String> list = null;
		List<String> result = new ArrayList<String>();
		list = Arrays.asList(this.getrEtc().trim().split(":"));
		for( String key : list)
		{
			key = key.trim();
			switch (key)
			{
				case "A" : result.add("문서작성"); break;
				case "B" : result.add("스프레드시트(엑셀)"); break;
				case "C" : result.add("프레젠테이션(파워포인트)"); break;
				case "D" : result.add("운전면허"); break;
				case "E" : result.add("차량소지"); break;
				case "F" : result.add("고용촉진장려금"); break;
				case "G" : result.add("보훈취업지원"); break;
				case "H" : result.add("회계프로그램"); break;
				default	 : break;
			}
		}
		return result;
	}
	//알선팀,강사님 추천여부
	public String	getTeamFlagTag() { return (this.isrTeam()) ? "추천" : "" ; }
	public String	getTeacherFlagTag() { return (this.isrTeacher()) ? "추천" : "" ; }

	//setters
	public void		setrNo(		int		recNumber			) { this.rNo		= recNumber;			}		//	recruit Number				알선 정보 등록 일련 번호
	public void		setrCate(	char	recCategory			) { this.rCate		= recCategory;			}		//	recruit Category			알선 정보 구분
	public void		setrMName(	String	recManagerName		) { this.rMName		= recManagerName;		}		//	recruit Manager Name		알선 정보 담당자 성명
	public void		setrMTel(	String	recManagerTelephone	) 
	{ 
	    this.rMTel		= recManagerTelephone;	
	    if(rMTel != null) this.rMTel = this.rMTel.replace("-", "");
	}		                                                                                                    //	recruit Manager Telephone	알선 정보 담당자 전화번호
	public void		setrMEmail(	String	recManagerEmail		) { this.rMEmail    = recManagerEmail;		}		//	recruit Manager Email		알선 정보 담당자 이메일
	public void		setrTitle(	String	recTitle			) { this.rTitle		= recTitle;				}		//	recruit Title				알선 정보 채용 공고명
	public void		setrWorks(	String	recWorks			) { this.rWorks		= recWorks;				}		//	recruit Works				알선 정보 채용 담당업무
	public void		setrWDate(	Date	recWriteDate		) { this.rWDate		= recWriteDate;			}		//	recruit Write Date			알선 정보 등록 일자
	public void		setrSDate(	Date	recStartDate		) { this.rSDate		= recStartDate;			}		//	recruit Start Date			채용 시작 일자
	public void		setrEDate(	Date	recEndDate			) { this.rEDate		= recEndDate;			}		//	recruit End Date			채용 마감 일자
	public void		setrRegular(boolean	recRegular			) { this.rRegular	= recRegular;			}		//	recruit Regular				상시 채용 여부
	public void		setrCFlag(	boolean	recCloseFlag		) { this.rCFlag		= recCloseFlag;			}		//	recruit Close Flag			알선 정보 마감 여부
	public void		setrCDate(	Date	recCloseDate		) { this.rCDate		= recCloseDate;			}		//	recruit Close Date			알선 정보 마감 처리 일자
	public void		setrCrr(	String	recCareer			) { this.rCrr		= recCareer;			}		//	recruit Career				지원 자격 경력 조건
	public void		setrCrrMin(	int		recCareerMin		) { this.rCrrMin	= recCareerMin;			}		//	recruit Career Min			지원 자격의 최소 경력
	public void		setrCrrMax(	int		recCareerMax		) { this.rCrrMax	= recCareerMax;			}		//	recruit Career Max			지원 자격의 최대 경력
	public void		setrEdu(	String	recEducation		) { this.rEdu		= recEducation;			}		//	recruit Education			지원 자격의 학력 조건
	public void		setrEType(	String	recEmployType		) { this.rEType		= recEmployType;		}		//	recruit Employ Type			근무 조건의 고용 형태
	public void		setrPType(	String	recPayType			) { this.rPType		= recPayType;			}		//	recruit Pay Type			근무 조건의 급여 형태
	public void		setrPMin(	int		recPayMin			) { this.rPMin		= recPayMin;			}		//	recruit Pay Min				급여의 최저 금액
	public void		setrPMax(	int		recPayMax			) { this.rPMax		= recPayMax;			}		//	recruit Pay Max				급여의 최대 금액
	public void		setrPBonus(	int		recPayBonus			) { this.rPBonus	= recPayBonus;			}		//	recruit Pay Bonus			근무 조건의 상여금 금액
	public void		setrDType(	String	recDayType			) { this.rDType		= recDayType;			}		//	recruit Day Type			근무 조건의 근무 형태
	public void		setrMeal(	String	recMeal				) { this.rMeal		= recMeal;				}		//	recruit Meal				근무 조건의 식사(비) 제공
	public void		setrMil(	boolean	recMilitary			) { this.rMil		= recMilitary;			}		//	recruit Military			지원 자격의 병역 형태
	public void		setrLicense(String	recLicense			) { this.rLicense	= recLicense;			}		//	recruit License				지원 자격의 요구 자격증
	public void		setrMajor(	String	recMajor			) { this.rMajor		= recMajor;				}		//	recruit Major				지원 자격의 요구 전공
	public void		setrEtc(	String	recEtc				) { this.rEtc		= recEtc;				}		//	recruit Etc					지원 자격의 기타 우대 사항
	public void		setrTeam(	boolean	recTeamRecommend	) { this.rTeam		= recTeamRecommend;		}		//	recruit Team Recommend		알선 정보의 지원팀 추천 여부
	public void		setrTeacher(boolean	recTeacherRecommend	) { this.rTeacher	= recTeacherRecommend;	}		//	recruit Teacher Recommend	알선 정보의 강사 추천 여부
	public void		setrWSTime(	Time	recWorkStartTime	) { this.rWSTime	= recWorkStartTime;		}		//	recruit Work Start Time		근무 조건의 근무 시작 시간
	public void		setrWETime(	Time	recWorkEndTime		) { this.rWETime	= recWorkEndTime;		}		//	recruit Work End Time		근무 조건의 근무 마감 시간

	//문자열로 받았을때 처리하기.
	public void		setrWDate(	String	recWriteDate		) { this.rWDate		= java.sql.Date.valueOf(recWriteDate);	}		//	recruit Write Date			알선 정보 등록 일자
	public void		setrSDate(	String	recStartDate		) { this.rSDate		= java.sql.Date.valueOf(recStartDate);	}		//	recruit Start Date			채용 시작 일자
	public void		setrEDate(	String	recEndDate			) { this.rEDate		= java.sql.Date.valueOf(recEndDate);	}		//	recruit End Date			채용 마감 일자
	public void		setrCDate(	String	recCloseDate		) { this.rCDate		= java.sql.Date.valueOf(recCloseDate);	}		//	recruit Close Date			알선 정보 마감 처리 일자
	public void		setrWSTime(	String	recWorkStartTime	) { this.rWSTime	= java.sql.Time.valueOf(recWorkStartTime);	}		//	recruit Work Start Time		근무 조건의 근무 시작 시간
	public void		setrWETime(	String	recWorkEndTime		) { this.rWETime	= java.sql.Time.valueOf(recWorkEndTime);	}		//	recruit Work End Time		근무 조건의 근무 마감 시간
	public void     setrNo(     String  recNumber           ) { try { this.rNo		= Integer.parseInt(recNumber);      }   catch (NumberFormatException e) { e.printStackTrace(); } }
	public void     setrCrrMin( String  recCareerMin        ) { try { this.rCrrMin	= Integer.parseInt(recCareerMin);   }   catch (NumberFormatException e) { e.printStackTrace(); } }
	public void     setrCrrMax( String  recCareerMax        ) { try { this.rCrrMax	= Integer.parseInt(recCareerMax);   }   catch (NumberFormatException e) { e.printStackTrace(); } }
	public void     setrPMin(   String  recPayMin           ) { try { this.rPMin	= Integer.parseInt(recPayMin);      }   catch (NumberFormatException e) { e.printStackTrace(); } }
	public void     setrPMax(   String  recPayMax           ) { try { this.rPMax	= Integer.parseInt(recPayMax);      }   catch (NumberFormatException e) { e.printStackTrace(); } }
	public void     setrPBonus( String  recPayBonus         ) { try { this.rPBonus	= Integer.parseInt(recPayBonus);    }   catch (NumberFormatException e) { e.printStackTrace(); } }
	public void		setrCate(	String	recCategory			) { this.rCate		= recCategory.charAt(0);			}		//	recruit Category			알선 정보 구분
	public void		setrRegular(String	recRegular			) { this.rRegular	= checkBoolean(recRegular);			}		//	recruit Regular				상시 채용 여부
	public void		setrCFlag(	String	recCloseFlag		) { this.rCFlag		= checkBoolean(recCloseFlag);			}		//	recruit Close Flag			알선 정보 마감 여부
	public void		setrMil(	String	recMilitary			) { this.rMil		= checkBoolean(recMilitary);			}		//	recruit Military			지원 자격의 병역 형태
	public void		setrTeam(	String	recTeamRecommend	) { this.rTeam		= checkBoolean(recTeamRecommend);		}		//	recruit Team Recommend		알선 정보의 지원팀 추천 여부
	public void		setrTeacher(String	recTeacherRecommend	) { this.rTeacher	= checkBoolean(recTeacherRecommend);	}		//	recruit Teacher Recommend	알선 정보의 강사 추천 여부

	//boolean값 체크
	public boolean checkBoolean(String str)
	{
		if( str.equals("0") ) return false;
		else if ( str.equals("1") )  return true;
		return false;
	}



	public void		setVo(		comVO	companyVO			) { this.vo			= companyVO;			}		//	companyVO					업체 정보 객체

	public void PrintInfo()
	{
		System.out.println("recruit Number               :" + this.getrNo()		);		         // recruit Number				알선 정보 등록 일련 번호
		System.out.println("recruit Category             :" + this.getrCate()	 );		         // recruit Category			알선 정보 구분
		System.out.println("===> recruit Category tag    :" + this.getCategoryTag()	);
		System.out.println("recruit Manager Name         :" + this.getrMName()	);		         // recruit Manager Name		알선 정보 담당자 성명
		System.out.println("recruit Manager Telephone    :" + this.getrMTel()	);		         // recruit Manager Telephone	알선 정보 담당자 전화번호
		System.out.println("recruit Manager Email        :" + this.getrMEmail()	);		         // recruit Manager Email		알선 정보 담당자 이메일
		System.out.println("recruit Title                :" + this.getrTitle()	);		         // recruit Title				알선 정보 채용 공고명
		System.out.println("recruit Works                :" + this.getrWorks()	);		         // recruit Works				알선 정보 채용 담당업무
		System.out.println("recruit Write Date           :" + this.getrWDate()	);		         // recruit Write Date			알선 정보 등록 일자
		System.out.println("recruit Start Date           :" + this.getrSDate()	);		         // recruit Start Date			채용 시작 일자
		System.out.println("recruit End Date             :" + this.getrEDate()	);		         // recruit End Date			채용 마감 일자
		System.out.println("recruit Regular              :" + this.isrRegular()	);		         // recruit Regular				상시 채용 여부
		System.out.println("===> recruit Regular tag     :" + this.getRegularTag());
		System.out.println("recruit Close Flag           :" + this.isrCFlag()	);		         // recruit Close Flag			알선 정보 마감 여부
		System.out.println("===> recruit Close Flag tag  :" + this.getCloseFlagTag());
		System.out.println("recruit Close Date           :" + this.getrCDate()	);		         // recruit Close Date			알선 정보 마감 처리 일자
		System.out.println("recruit Career               :" + this.getrCrr()		);		     // recruit Career				지원 자격 경력 조건
		System.out.println("===> recruit Career tag      :" + ListValue(this.getCareerTag()));
		System.out.println("recruit Career Min           :" + this.getrCrrMin()	);		         // recruit Career Min			지원 자격의 최소 경력
		System.out.println("recruit Career Max           :" + this.getrCrrMax()	);		         // recruit Career Max			지원 자격의 최대 경력
		System.out.println("recruit Education            :" + this.getrEdu()		);		     // recruit Education			지원 자격의 학력 조건
		System.out.println("===> recruit Education tag   :" + ListValue(this.getEduTag()));
		System.out.println("recruit Employ Type          :" + this.getrEType()	);		         // recruit Employ Type			근무 조건의 고용 형태
		System.out.println("===> recruit Employ Type tag :" + ListValue(this.getETypeTag()));
		System.out.println("recruit Pay Type             :" + this.getrPType()	);		         // recruit Pay Type			근무 조건의 급여 형태
		System.out.println("===> recruit Pay Type tag    :" + ListValue(getPTypeTag()));
		System.out.println("recruit Pay Min              :" + this.getrPMin()	);		         // recruit Pay Min				급여의 최저 금액
		System.out.println("recruit Pay Max              :" + this.getrPMax()	);		         // recruit Pay Max				급여의 최대 금액
		System.out.println("recruit Pay Bonus            :" + this.getrPBonus()	);		         // recruit Pay Bonus			근무 조건의 상여금 금액
		System.out.println("recruit Day Type             :" + this.getrDType()	);		         // recruit Day Type			근무 조건의 근무 형태
		System.out.println("===> recruit Day Type tag    :" + this.getDTypeTag());
		System.out.println("recruit Meal                 :" + this.getrMeal()	);		         // recruit Meal				근무 조건의 식사(비) 제공
		System.out.println("===> recruit Meal tag        :" + this.getMealTag()	);
		System.out.println("recruit Military             :" + this.isrMil()		);		         // recruit Military			지원 자격의 병역 형태
		System.out.println("recruit License              :" + this.getrLicense()	);		     // recruit License				지원 자격의 요구 자격증
		System.out.println("===> recruit License tag     :" + ListValue(this.getLicenseTag()));
		System.out.println("recruit Major                :" + this.getrMajor()	);		         // recruit Major				지원 자격의 요구 전공
		System.out.println("===> recruit Major  tag      :" + ListValue(this.getMajorTag())	);
		System.out.println("recruit Etc                  :" + this.getrEtc()		);		     // recruit Etc					지원 자격의 기타 우대 사항
		System.out.println("===> recruit Etc tag         :" + ListValue(this.getETCTag()));
		System.out.println("recruit Team Recommend       :" + this.isrTeam()		);		     // recruit Team Recommend		알선 정보의 지원팀 추천 여부
		System.out.println("recruit Teacher Recommend    :" + this.isrTeacher()	);		         // recruit Teacher Recommend	알선 정보의 강사 추천 여부
		System.out.println("recruit Work Start Time      :" + this.getrWSTime()	);		         // recruit Work Start Time		근무 조건의 근무 시작 시간
		System.out.println("recruit Work End Time        :" + this.getrWETime()	);		         // recruit Work End Time		근무 조건의 근무 마감 시간
		this.getVo().PrintInfo();														         //	companyVO					업체 정보 객체
	}

	/**파싱된 리스트 값의 value를 한줄로 출력하는 메소드( : 로 구분)
	 * @param list 값을 출력할 파싱된 리스트*/
	public static String ListValue(List<String> list)
	{
		if( list == null ) return "";
		int keyCount = 0;
		String Value = "";
		for( String key : list)
		{
			keyCount++;
			Value += key;
			if(keyCount != list.size()) Value += ":";
		}
		return Value;
	}
	/**파싱된 리스트 값의 value를 println으로 출력하는 메소드
	 * @param list 값을 출력할 파싱된 리스트*/
	public static void printList(List<String> list)
	{
		if( list == null ) return;
		for( String key : list)
		{
			System.out.println(key);
		}
		System.out.println("");
	}

	public String arryToString( String[] list )
	{
		String result ="";
		if( list == null ) { return result;}
		for( String item : list)
		{
			if( result.equals("") ) { result = item; continue; }
			else { result += ":" + item; }
		}
		return result;
	}
}