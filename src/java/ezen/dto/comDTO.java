/**--------------------------------
* Name     : comDTO
* Author   : 송정현
* Revision : 1.0 2022.09.29 New
* Modified :
* -------------------------------*/
package ezen.dto;
import javax.servlet.http.HttpServletRequest;

import ezen.dbms.*;
import ezen.vo.*;

/**
* @프로젝트명	:	recSearch
* @패키지명		:	ezenrec.dto
* @클래스명		:	comDTO.java
*/
public class comDTO extends DBManager
{
	/** ============================
	* 사업자번호 중복체크
	* [1] OverLap     = 중복
	* [2] NOT_OverLap = 중복안됨
	* ============================ */
	public final static int COMID_ERROR       = 0;
	public final static int COMID_OVERLAP     = 1;
	public final static int COMID_NOT_OVERLAP = 2;


	private String sql = "";
	/**업체 정보 등록
	* @param vo 등록할 게시물*/
	public boolean Insert(comVO vo)
	{
		// DB 연결
		if(this.DBOpen() == false)
		{
		    this.Close();
			return false;
		}

		if(
			vo.getcName().equals("ERROR") ||
			vo.getcID().equals("ERROR") ||
			vo.getcAddr().equals("ERROR") ||
			vo.getcWeb().equals("ERROR"))
		{
		    this.Close();
			return false;
		};

		sql  = "";
		sql += "insert into company ";
		sql += "(comName, comID, comAddr, comWeb) ";
		sql += "values( ";
		sql += this.CheckNULL(this._R(vo.getcName()))  + "," + " ";
		sql += this.CheckNULL(this._R(vo.getcID()))    + "," + " ";
		sql += this.CheckNULL(this._R(vo.getcAddr()))  + "," + " ";
		sql += this.CheckNULL(this._R(vo.getcWeb()))   + ")";


		// sql 구문 실행
		this.RunSQL(sql);

		//등록된 게시물의 번호를 얻는다.
		sql = "select last_insert_id() as no ";
		this.OpenQuery(sql);
		this.GetNext();
		vo.setcNo(this.GetInt("no"));
		
		this.Close();
		return true;
	}

	// 업체 찾기
	public int find(HttpServletRequest request)
	{
	    String cName = request.getParameter("cName");
	    if( cName == null || cName.equals("")) { return 0; }
	    else
	    {
	        if(this.DBOpen() == false) { return 0; }

	        sql  = "select comNo ";
	        sql += "from company ";
	        sql += "where comName = '" + cName + "' "; }
	        this.OpenQuery(sql);
	        if(this.GetNext() == false) { this.Close(); return 0; }

	        int cNo = this.GetInt("comNo");
	        this.Close();
	        return cNo;
	}

	/**업체 정보 불러오기
	 * @param cNo 업체 게시글 번호*/
	public comVO Read(HttpServletRequest request)
	{
		comVO vo = null;
		int cNo;
		String cNostr = request.getParameter("cNo");
		if( cNostr == null || cNostr.equals("")) { return vo; }
		try { cNo = Integer.parseInt(cNostr); return this.Read(cNo); }
		catch (NumberFormatException e) { e.printStackTrace(); }
		return vo;
	}
	public comVO Read(String cNostr)
	{
		comVO vo = null;
		int cNo;
		try { cNo = Integer.parseInt(cNostr); return this.Read(cNo); }
		catch (NumberFormatException e) { e.printStackTrace(); }
		return vo;
	}
	public comVO Read(int cNo)
	{
		return this.Read(cNo, "");
	}
	public comVO Read(int cNo, String where)
	{
		comVO vo = null;
		// DB 연결
		if(this.DBOpen() == false) { return vo; }

		sql  = "";
		sql += "select comName, comID, comAddr, comWeb, comWDate, comLDate ";
		sql += "from company ";
		if(where.equals("") != true) { sql += where; }
		else { sql += "where comNo=" + cNo; }

		// sql 구문 실행
		this.OpenQuery(sql);
		if(this.GetNext() == false)
		{
		    this.Close();
			return vo;
		}

		vo = new comVO( cNo, this.GetValue("comName"), this.GetValue("comID"), this.GetValue("comAddr"), this.GetValue("comWeb"), this.GetDate("comWDate"), this.GetDate("comLDate") );

//		vo.setcNo(cNo);
//		vo.setcName(this.GetValue("comName"));
//		vo.setcID(this.GetValue("comID"));
//		vo.setcAddr(this.GetValue("comAddr"));
//		vo.setcWeb(this.GetValue("comWeb"));
//		vo.setcWDate(this.GetDate("comWDate"));
//		vo.setcLDate(this.GetDate("comLDate"));

		this.Close();
		return vo;
	}

	/**업체 정보 수정하기
	* @param vo 업데이트 할 글*/
	public boolean Update(comVO vo)
	{
		// DB 연결
		if(this.DBOpen() == false)
		{
			return false;
		}

		sql  = "";
		sql += "update company ";
		sql += "set ";
		sql += "comName ="    + this.CheckNULL(this._R(vo.getcName()))	+", ";
		sql += "comID ="      + this.CheckNULL(this._R(vo.getcID()))	+", ";
		sql += "comAddr ="    + this.CheckNULL(this._R(vo.getcAddr()))	+", ";
		sql += "comWeb ="     + this.CheckNULL(this._R(vo.getcWeb()))	+", ";
		sql += "comLDate = now()";
		sql += "where comNo = "	+vo.getcNo();
		// sql 구문 실행
		this.RunSQL(sql);
		this.DBClose();
		return true;
	}
	/**업체 정보 삭제하기
	* @param cNo 삭제할 업체 게시글 번호*/
	public boolean Delete(String cNo)
	{
		// DB 연결
		if(this.DBOpen() == false) return false;
		
		sql  = "";
		sql += "delete from company ";
		sql += "where comNo="+cNo;
		
		// sql 구문 실행
		if(this.RunSQL(sql)) { this.DBClose(); return true; }
		else { this.DBClose(); return false; }
	}
	
	public int OverLap(HttpServletRequest request)
    {
        String cIDstr = request.getParameter("cID");
        if( cIDstr == null || cIDstr.equals("")) { return COMID_ERROR; }
        return this.OverLap(cIDstr);
    }
	/**사업자번호 중복검사
	* @param comID 전달받을 사업자번호*/
	public int OverLap(String comID)
	{
		if(this.DBOpen() == false)
		{
			this.RunSQL(sql);
			this.DBClose();
			return COMID_ERROR;
		}
		sql =  "";
		sql += "select comID ";
		sql += "from company ";
		sql += "where comID = '" + comID +"' ";
		this.OpenQuery(sql);
		if(this.GetNext() == true)
		{
		    this.Close();
			return COMID_OVERLAP;
		}
		return COMID_NOT_OVERLAP;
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
		sql += "from company ";
		if(where.equals("") != true)
		{
			sql += "where " + where + "\n";
		}
		this.OpenQuery(sql);
		this.GetNext();
		total = this.GetInt("count");
		this.Close();
		return total;
	}
}