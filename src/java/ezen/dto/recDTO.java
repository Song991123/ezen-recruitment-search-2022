/*--------------------------------
 * Name     : recDTO
 * Author   : 김현준
 * Revision : 1.0 2022.09.29 New
 * Modified : 2022.09.30 송정현 수정
 * -------------------------------*/
package ezen.dto;

import javax.servlet.http.HttpServletRequest;

import ezen.dbms.*;
import ezen.vo.*;

/**
 * @프로젝트명   	:	recSearch
 * @패키지명		:	ezenrec.dto
 * @클래스명		:	recDTO.java
 */
public class recDTO extends DBManager
{
	private String sql = "";
	/**알선 정보 등록
	 * @param vo 알선 정보 객체*/
	public boolean Insert(recVO vo)
	{
		if(this.DBOpen() == false)
		{
			return false;
		}
		
		sql = "";
		sql += "insert into recruit ";
		sql += "(comNo, recCategory, recMngName, recMngTel, recMngEmail, recTitle, recWorks, ";
		sql += "recStartDate, recEndDate, recRegular, recCareer, recCareerMin, ";
		sql += "recCareerMax, recEdu, recEmployType, recPayType, recPayMin, recPayMax, recPayBonus, recDayType, ";
		sql += "recMeal, recMil, recLicense, recMajor, recETC, recTeam, recTeacher, recWorkStartTime,recWorkEndTime) ";
		sql += "values (";
		sql += vo.getVoNO()							+ "," + " " ;			//업체 등록 일련번호
		sql += CheckNULL(vo.getrCate())				+ "," + " " ;			//알선 정보 구분
		sql += CheckNULL(vo.getrMName())			+ "," + " " ;			//알선 정보 담당자 성명
		sql += CheckNULL(vo.getrMTel())				+ "," + " " ;			//알선 정보 담당자 전화번호
		sql += CheckNULL(vo.getrMEmail())			+ "," + " " ;			//알선 정보 담당자 이메일
		sql += CheckNULL(this._R(vo.getrTitle()))	+ "," + " " ;			//알선 정보 채용 공고명
		sql += CheckNULL(this._R(vo.getrWorks()))	+ "," + " " ;			//알선 정보 채용 담당업무
		sql += CheckNULL(vo.getrSDate())			+ "," + " " ;			//채용 시작 일자
		sql += CheckNULL(vo.getrEDate())			+ "," + " " ;			//채용 마감 일자
		sql += CheckNULL(vo.isrRegular())			+ "," + " " ;			//상시 채용 여부
		sql += CheckNULL(vo.getrCrr())				+ "," + " " ;			//지원 자격 경력 조건
		sql += CheckNULL(vo.getrCrrMin())			+ "," + " " ;			//지원 자격의 최소 경력
		sql += CheckNULL(vo.getrCrrMax())			+ "," + " " ;			//지원 자격의 최대 경력
		sql += CheckNULL(vo.getrEdu())				+ "," + " " ;			//지원 자격의 학력 조건
		sql += CheckNULL(vo.getrEType())			+ "," + " " ;			//근무 조건의 고용 형태
		sql += CheckNULL(vo.getrPType())			+ "," + " " ;			//근무 조건의 급여 형태
		sql += CheckNULL(vo.getrPMin())				+ "," + " " ;			//급여의 최저 금액
		sql += CheckNULL(vo.getrPMax())				+ "," + " " ;			//급여의 최대 금액
		sql += CheckNULL(vo.getrPBonus())			+ "," + " " ;			//근무 조건의 상여금 금액
		sql += CheckNULL(vo.getrDType())			+ "," + " " ;			//근무 조건의 근무 형태
		sql += CheckNULL(vo.getrMeal())				+ "," + " " ;			//근무 조건의 식사(비) 제공
		sql += CheckNULL(vo.isrMil())				+ "," + " " ;			//지원 자격의 병역 형태
		sql += CheckNULL(this._R(vo.getrLicense()))	+ "," + " " ;			//지원 자격의 요구 자격증
		sql += CheckNULL(this._R(vo.getrMajor()))	+ "," + " " ;			//지원 자격의 요구 전공
		sql += CheckNULL(vo.getrEtc())				+ "," + " " ;			//지원 자격의 기타 우대 사항
		sql += CheckNULL(vo.isrTeam())				+ "," + " " ;			//알선 정보의 지원팀 추천 여부
		sql += CheckNULL(vo.isrTeacher())			+ "," + " " ;			//알선 정보의 강사 추천 여부
		sql += CheckNULL(vo.getrWSTime())			+ "," + " " ;			//근무 조건의 근무 시작 시간
		sql += CheckNULL(vo.getrWETime())			+ ")";				    //근무 조건의 근무 마감 시간

		this.RunSQL(sql);

		//등록된 게시물의 번호를 얻는다.
		sql = "select last_insert_id() as no ";
		this.OpenQuery(sql);
		this.GetNext();
		vo.setrNo(this.GetInt("no"));

		this.DBClose();
		return true;
	}

	/**알선 정보 삭제
	 * @param recNo 알선 정보 게시글 번호*/
	public boolean Delete(String recNo)
	{
		if(this.DBOpen() == false)
		{
			return false;
		}

		sql = "";
		sql = "delete from recruit ";
		sql += "where recNo = " + recNo;

		this.RunSQL(sql);
		this.DBClose();
		return true;
	}

	/**알선 정보 업데이트
	 * @param vo 업데이트용 알선 정보 객체*/
	public boolean Update(recVO vo)
	{
		if(this.DBOpen() == false)
		{
			return false;
		}

		sql = "";
		sql  = "update recruit set ";
		sql += "recCategory =" 	     +    CheckNULL(vo.getrCate())            +","; 	  //알선 정보 구분
		sql += "recMngName="    	 +    CheckNULL(vo.getrMName())           +",";	      //알선 정보 담당자 성명
		sql += "recMngTel =" 		 +    CheckNULL(vo.getrMTel())            +",";		  //알선 정보 담당자 전화번호
		sql += "recMngEmail =" 	     +    CheckNULL(vo.getrMEmail())          +",";		  //알선 정보 담당자 이메일
		sql += "recTitle ="		     +    CheckNULL(this._R(vo.getrTitle()))  +",";		  //알선 정보 채용 공고명
		sql += "recWorks ="		     +    CheckNULL(this._R(vo.getrWorks()))  +",";		  //알선 정보 채용 담당업무
		sql += "recStartDate ="	 	 +    CheckNULL(vo.getrSDate())           +",";		  //채용 시작 일자
		sql += "recEndDate ="		 +    CheckNULL(vo.getrEDate())           +",";		  //채용 마감 일자
		sql += "recRegular ="		 +    CheckNULL(vo.isrRegular())          +",";		  //상시 채용 여부
		sql += "recCloseFlag ="	 	 +    CheckNULL(vo.isrCFlag())            +",";		  //알선 정보 마감 여부
		sql += "recCloseDate ="		 +    CheckNULL(vo.getrCDate())           +",";		  //알선 정보 마감 처리 일자
		sql += "recCareer =" 		 +    CheckNULL(vo.getrCrr())             +",";		  //지원 자격 경력 조건
		sql += "recCareerMin ="	     +    CheckNULL(vo.getrCrrMin())          +",";		  //지원 자격의 최소 경력
		sql += "recCareerMax ="	     +    CheckNULL(vo.getrCrrMax())          +",";		  //지원 자격의 최대 경력
		sql += "recEdu ="			 +    CheckNULL(vo.getrEdu())             +",";		  //지원 자격의 학력 조건
		sql += "recEmployType ="	 +    CheckNULL(vo.getrEType())           +",";		  //근무 조건의 고용 형태
        sql += "recPayType ="        +    CheckNULL(vo.getrPType())           +",";       //근무 조건의 급여 형태
        sql += "recPayMin ="         +    CheckNULL(vo.getrPMin())            +",";       //급여의 최저 금액
        sql += "recPayMax ="         +    CheckNULL(vo.getrPMax())            +",";       //급여의 최대 금액
        sql += "recPayBonus ="       +    CheckNULL(vo.getrPBonus())          +",";       //근무 조건의 상여금 금액
        sql += "recDayType ="        +    CheckNULL(vo.getrDType())           +",";       //근무 조건의 근무 형태
        sql += "recMeal ="           +    CheckNULL(vo.getrMeal())            +",";       //근무 조건의 식사(비) 제공
        sql += "recMil ="            +    CheckNULL(vo.isrMil())              +",";       //지원 자격의 병역 형태
        sql += "recLicense ="        +    CheckNULL(vo.getrLicense())         +",";       //지원 자격의 요구 자격증
        sql += "recMajor ="          +    CheckNULL(vo.getrMajor())           +",";       //지원 자격의 요구 전공
        sql += "recETC ="            +    CheckNULL(vo.getrEtc())             +",";       //지원 자격의 기타 우대 사항
        sql += "recTeam ="           +    CheckNULL(vo.isrTeam())             +",";       //알선 정보의 지원팀 추천 여부
        sql += "recTeacher ="        +    CheckNULL(vo.isrTeacher())          +",";       //알선 정보의 강사 추천 여부
        sql += "recWorkStartTime ="  +    CheckNULL(vo.getrWSTime())          +",";       //근무 조건의 근무 시작 시간
        sql += "recWorkEndTime ="    +    CheckNULL(vo.getrWETime())          +" ";       //근무 조건의 근무 마감 시간
        sql += "where recNo="        +    CheckNULL(vo.getrNo());

		this.RunSQL(sql);
		this.DBClose();
		return true;

	}
	
	/**알선 정보 업데이트
	 * @param vo 업데이트용 알선 정보 객체*/
	public boolean Close(String rNo)
	{
	    if(this.DBOpen() == false) { return false; }
	    
	    sql = "";
	    sql  = "update recruit set ";
	    sql += "recCloseFlag = true, ";		   //알선 정보 마감 여부
	    sql += "recCloseDate = now() ";        //알선 정보 마감 처리 일자
	    sql += "where recNo=" + rNo ;
	    
	    this.RunSQL(sql);
	    this.DBClose();
	    return true;
	}

	 /**slide용 다음 게시물 번호 불러오기
	 * @param rNo 조회할 알선 정보 게시글 번호*/
	public int getNextRno(int rNo) {
		if(this.DBOpen() == false) { return 0; }

		sql =   "";
		sql +=  "select recNo ";
		sql +=  "from recruit ";
		if(rNo != 0) {
			sql +=  "where recNo < " + rNo;
		}
		sql +=  " order by recNo desc ";
		sql +=  "limit 0,1";

		this.OpenQuery(sql);
		if(this.GetNext() == false)
		{
			this.CloseQuery();
			this.DBClose();
			return 0;
		}

		rNo = this.GetInt("recNo");
		System.out.println(rNo);
		this.DBClose();
		return rNo;

	}
	/**slide용 다음 게시물 번호 불러오기
	 * @param rNo 조회할 알선 정보 게시글 번호*/
	public int getNextRno(int rNo, HttpServletRequest request) {
		if(this.DBOpen() == false) { return 0; }

		String cate[]      = request.getParameterValues("cate");
		String recommend[] = request.getParameterValues("recommend");

		final String And   = "and ";
		final String Where = "where ";
		final String Or    = "or ";
		boolean isWhere = true;

		sql =   "";
		sql +=  "select recNo ";
		sql +=  "from recruit ";
		if(rNo != 0) {
			sql +=  Where + "recNo < " + rNo + " ";
			isWhere = false;
		}
		if(cate!=null && !cate[0].equals("")) {
			if(isWhere)
			{
				sql += Where;
				isWhere = false;
			}
			else {
				sql += And;
			}
			sql += "(";
			int cCount = 0;
			for(String fcate : cate)
			{
				cCount++;
				sql += "recCategory='"+fcate+"' ";
				if(cate.length != cCount) {
					sql += Or;
				}
				else {
					sql += ") ";
				}
			}
		}
		if(recommend!=null && !recommend[0].equals("")) {
			if(isWhere)
			{
				sql += Where;
				isWhere = false;
			}
			else {
				sql += And;
			}
			sql += "(";
			int rCount = 0;

			for(String frecommend : recommend)
			{
				rCount++;
				if(frecommend.equals("A"))
				{
					sql += "recTeam=1 ";
				}
				else
				{
					sql += "recTeacher=1 ";
				}

				if(recommend.length != rCount)
				{
					sql += Or;
				}
				else {
					sql += ") ";
				}
			}
		}

		sql +=  " order by recNo desc ";
		sql +=  "limit 0,1";

		this.OpenQuery(sql);
		if(this.GetNext() == false)
		{
			this.CloseQuery();
			this.DBClose();
			return 0;
		}

		rNo = this.GetInt("recNo");
		System.out.println(rNo);
		this.DBClose();
		return rNo;

	}

	/**알선 정보 조회
	 * @param rNo 조회할 알선 정보 게시글 번호*/
	public recVO Read(String rNostr)
	{
		recVO vo = null;
		int rNo;
		try { rNo = Integer.parseInt(rNostr); return this.Read(rNo); }
		catch (NumberFormatException e) { e.printStackTrace(); }

		return vo;
	}

	public recVO Read(int rNo)
	{
		recVO vo = null;
		if(this.DBOpen() == false) { return vo; }
		sql = 	"";
		sql +=  "select comNo, recCategory, recMngName, recMngTel, recMngEmail, recTitle, recWorks, \r\n" +
				"recWriteDate, recStartDate, recEndDate, recRegular, recCloseFlag, recCloseDate, recCareer, recCareerMin, \r\n" +
				"recCareerMax, recEdu, recEmployType, recPayType, recPayMin, recPayMax, recPayBonus, recDayType,\r\n" +
				"recMeal, recMil, recLicense, recMajor, recETC, recTeam, recTeacher, recWorkStartTime,\r\n" +
				"recWorkEndTime ";
		sql +=  "from recruit ";
		if(rNo != 0) {
			sql +=  "where recNo=" + rNo;
		}else {
			sql += "order by recNo desc ";
			sql += "limit 0,1";
		}


		this.OpenQuery(sql);
		if(this.GetNext() == false)
		{
			this.CloseQuery();
			this.DBClose();
			return vo;
		}

		vo = new recVO();

		vo.setrNo(rNo);

		int cNo = this.GetInt("comNo");
		vo.setrCate(	this.GetChar(	"recCategory"		));
		vo.setrMName(	this.GetValue(	"recMngName"		));
		vo.setrMTel(	this.GetValue(	"recMngTel"			));
		vo.setrMEmail(	this.GetValue(	"recMngEmail"		));
		vo.setrTitle(	this.GetValue(	"recTitle"			));
		vo.setrWorks(	this.GetValue(	"recWorks"			));
		vo.setrWDate(	this.GetDate(	"recWriteDate"		));
		vo.setrSDate(	this.GetDate(	"recStartDate"		));
		vo.setrEDate(	this.GetDate(	"recEndDate"		));
		vo.setrRegular(	this.GetBoolean("recRegular"		));
		vo.setrCFlag(	this.GetBoolean("recCloseFlag"		));
		vo.setrCDate(	this.GetDate(	"recCloseDate"		));
		vo.setrCrr(		this.GetValue(	"recCareer"			));
		vo.setrCrrMin(	this.GetInt(	"recCareerMin"		));
		vo.setrCrrMax(	this.GetInt(	"recCareerMax"		));
		vo.setrEdu(		this.GetValue(	"recEdu"			));
		vo.setrEType(	this.GetValue(	"recEmployType"		));
		vo.setrPType(	this.GetValue(	"recPayType"		));
		vo.setrPMin(	this.GetInt(	"recPayMin"			));
		vo.setrPMax(	this.GetInt(	"recPayMax"			));
		vo.setrPBonus(	this.GetInt(	"recPayBonus"		));
		vo.setrDType(	this.GetValue(	"recDayType"		));
		vo.setrMeal(	this.GetValue(	"recMeal"			));
		vo.setrMil(		this.GetBoolean("recMil"			));
		vo.setrLicense(	this.GetValue(	"recLicense"		));
		vo.setrMajor(	this.GetValue(	"recMajor"			));
		vo.setrEtc(		this.GetValue(	"recETC"			));
		vo.setrTeam(	this.GetBoolean("recTeam"			));
		vo.setrTeacher(	this.GetBoolean("recTeacher"		));
		vo.setrWSTime(	this.GetTime(	"recWorkStartTime"	));
		vo.setrWETime(	this.GetTime(	"recWorkEndTime"	));

		this.CloseQuery();

		comDTO dto = new comDTO();
		vo.setVo(dto.Read(cNo));

		this.DBClose();
		return vo;
	}

	public int GetTotal()
	{
		return this.GetTotal(null);
	}

	public int GetTotal(String where)
	{
		int total = 0;
		//데이터베이스에 연결한다.
		if(this.DBOpen() == false) return 0;

		//전체 갯수를 얻는다.
		String sql;
		sql  = "select count(*) as count ";
//		sql += "from recruit ";
		sql += "from search ";
		if(where.equals("") != true)
		{
			sql += "where " + where + "\n";
		}
		this.OpenQuery(sql);
		this.GetNext();
		total = this.GetInt("count");
		this.CloseQuery();
		//데이터베이스 연결을 종료한다.
		this.DBClose();

		return total;
	}
}