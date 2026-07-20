/*--------------------------------
 * Name     : listDTO
 * Author   : 김정연
 * Revision : 1.0 2022.10.05 New
 * Modified : 함경환 2022.10.05
 * -------------------------------*/
package ezen.dto;

import java.util.ArrayList;
import ezen.dbms.*;
import ezen.vo.*;

//구인 정보 목록 가져오기 클래스
public class listDTO extends DBManager
{
	// 필드 멤버
	private searchVO         search    = null;
	private String           whereSQL  = "";
	private String           type      = "";
	private ArrayList<recVO> recList;
	private ArrayList<comVO> comList;

	// 생성자 기본
	public listDTO() {}

	// search를 받는 생성자
	public listDTO(searchVO search)
	{
		this.search = search;
		this.search.printInfo();
	}

	public void setWhereSQL(String whereSQL ) { this.whereSQL    = whereSQL; }
	public void setType(    String type     ) { this.type        = type;     }

	public String getWhereSQL()  { return whereSQL;  }
	public String getType()      { return type;      }

	public void setWhere()
	{
		this.setType(this.search.getType());
		if( this.type.equals("C") ) { this.whereSQL += this.search.getWhereSQL("C"); }
		if( this.type.equals("R") ) { this.whereSQL += this.search.getWhereSQL("R"); }
	}

	// type : C 업체 / R 알선
	public int GetTotal(String type)
	{
		if( type.equals("C") ) { return this.GetComTotal(); };
		if( type.equals("R") ) { return this.GetRecTotal(); };
		return 0;
	}
	public int GetComTotal() { return new comDTO().GetTotal(this.whereSQL); }
	public int GetRecTotal() { return new recDTO().GetTotal(this.whereSQL); }

	// type : C 업체 / R 알선 페이지 지정 없으면 초기
	public boolean GetList( String type ) { return this.GetList(type, 1); }
	public boolean GetList( String type, int curpage )
	{
		if( type.equals("C") ) { return this.GetComList(curpage); }
		if( type.equals("R") ) { return this.GetRecList(curpage); }
		return false;
	}

	public boolean GetComList() { return this.GetComList(1); }
	public boolean GetComList(int curpage)
	{
		String sql = "";
		this.comList = null;
		//데이터베이스에 연결한다.
		if(this.DBOpen() == false) return false;
		//SQL의  limit 시작 번호를 계산한다.
		int startno = (curpage - 1) * this.search.getListCount();
		//게시물 목록을 조회한다.
		sql  = "select * ";
		sql += "from company ";
		// 검색 조건
		if(this.whereSQL.equals("") != true) { sql += "where " + this.whereSQL + " \n"; }
		// 정렬 조건
		if(this.search != null) { sql += "order by " + this.search.getSortCol() + " " + this.search.getSortOrder() + " \n"; }
		// 화면에 표시할 갯수
		sql += "limit " + startno + "," + this.search.getListCount() + "\n";

		this.OpenQuery(sql);
		while(this.GetNext() == true)
		{
			if( this.comList == null ) { this.comList = new ArrayList<comVO>(); }
			comVO vo = new comVO();
			vo = new comVO(
				this.GetInt("comNo"),				//구인 업체 등록 일련번호	company number
				this.GetValue("comName"),			//구인 업체 명칭			company Name
				this.GetValue("comID"),				//업체 사업자번호			company ID number
				this.GetValue("comAddr"),			//업체 주소					company address
				this.GetValue("comWeb"),			//업체 사이트				company web site URL
				this.GetDate("comWDate"),			//업체 정보 등록 일자		company write date
				this.GetDate("comLDate")			//업체 정보 수정 일자		company last update date
			);
			comList.add(vo);
		}
		this.Close();
		return true;
	}


	public boolean GetRecList()
	{
		return this.GetRecList(1);
	}

	public boolean GetRecList(int curpage)
	{
		String sql = "";

		this.recList = null;

		//데이터베이스에 연결한다.
		if(this.DBOpen() == false) return false;

		//SQL의  limit 시작 번호를 계산한다.
		int startno = (curpage - 1) * this.search.getListCount();

        //recNo,comNo,recCategory,recMngName,recMngTel,recMngEmail,recTitle,
        //recWorks,recStartDate,recEndDate,recRegular,recCloseFlag,
        //recCloseDate,recCareer,recCareerMin,recCareerMax,recEdu,
        //recEmployType,recPayType,recPayMin,recPayMax,recPayBonus,
        //recDayType,recMeal,recMil,recLicense,recMajor,recETC,
        //recTeam,recTeacher,recWorkStartTime,recWorkEndTime

		//게시물 목록을 조회한다.
		sql  = "select \n";
		sql += "recCategory, \n";
		sql += "recTitle, \n";
		sql += "recWorks, \n";
//		sql += "(select comAddr from company where comNo = recruit.comNo) as comAddr, \n";
		sql += "comAddr, \n";
		sql += "recPayType, recPayMin, recPayMax, \n";
//		sql += "(select comName from company where comNo = recruit.comNo) as comName, \n";
		sql += "comName, \n";
		sql += "recLicense, \n";
		sql += "recMajor, \n";
		sql += "recEdu, \n";
		sql += "recWorkStartTime, recWorkEndTime, \n";
		sql += "recTeam, recTeacher, \n";
		sql += "recEndDate, \n";
		sql += "recNo, comNo \n";
//		sql += "from recruit \n";
		sql += "from search \n";
		// 검색 조건
		if(this.whereSQL.equals("") != true) { sql += "where " + this.whereSQL + " \n"; }
		// 정렬 조건
		if(this.search != null) { sql += "order by " + this.search.getSortCol() + " " + this.search.getSortOrder() + " \n"; }
		// 화면에 표시할 갯수
		sql += "limit " + startno + "," + this.search.getListCount() + "\n";

		this.OpenQuery(sql);
		while(this.GetNext() == true)
		{
			if( this.recList == null ) { this.recList = new ArrayList<recVO>(); }
			recVO vo = new recVO();
			comVO cVO = new comVO();

			cVO.setcNo(		this.GetInt(	"comNo"				));
			cVO.setcName(	this.GetValue(	"comName"			));
			cVO.setcAddr(	this.GetValue(	"comAddr"			));
			vo.setVo(cVO);

			vo.setrCate(	this.GetChar(	"recCategory"		));
			vo.setrTitle(	this.GetValue(	"recTitle"			));
			vo.setrWorks(	this.GetValue(	"recWorks"			));
			vo.setrPType(	this.GetValue(	"recPayType"		));
			vo.setrPMin(	this.GetInt(	"recPayMin"			));
			vo.setrPMax(	this.GetInt(	"recPayMax"			));
			vo.setrLicense(	this.GetValue(	"recLicense"		));
			vo.setrMajor(	this.GetValue(	"recMajor"			));
			vo.setrEdu(		this.GetValue(	"recEdu"			));
			vo.setrWSTime(	this.GetTime(	"recWorkStartTime"	));
			vo.setrWETime(	this.GetTime(	"recWorkEndTime"	));
			vo.setrTeam(	this.GetBoolean("recTeam"			));
			vo.setrTeacher(	this.GetBoolean("recTeacher"		));
			vo.setrEDate(	this.GetDate(	"recEndDate"		));
			vo.setrNo(		this.GetInt(	"recNo"		));
			recList.add(vo);
		}
		this.Close();
		return true;
	}
	public ArrayList<comVO> GetComListArray() { return this.comList; }
	public ArrayList<recVO> GetRecListArray() { return this.recList; }
}