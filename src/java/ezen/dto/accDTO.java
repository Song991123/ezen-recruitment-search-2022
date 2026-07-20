/**--------------------------------
 * Name     : accDTO
 * Author   : 송정현
 * Revision : 1.0 2022.09.29 New
 * Modified : 2022.10.04 송정현
 * -------------------------------*/

package ezen.dto;

import ezen.dbms.*;
import ezen.vo.*;

/**
 * @프로젝트명   	:	recSearch
 * @패키지명		:	ezenrec.dto
 * @클래스명		:	accDTO.java
 */
public class accDTO extends DBManager
{
	/** ============================
	 * 비밀번호 변경 시 비밀번호 일치 검사용 변수
	 * [0] PW_ERROR			= 비번 오류
	 * [1] PW_NOT_MATCH		= 비번 일치하지 않음
	 * [2] PW_MATCH			= 비번 일치
	 * [3] PW_CHANGE_OK		= 비번 변경 완료
	 * [4] PW_CHANGE_FAIL	= 비번 변경 실패
	 * [5] DB_ERROR			= 디비연결 오류
	 * [6] ERROR			= 기타 오류
	 * ============================ */
	public final static	int		PW_ERROR		= 0;
	public final static	int		PW_NOT_MATCH	= 1;
	public final static	int		PW_MATCH		= 2;
	public final static	int		PW_CHANGE_OK	= 3;
	public final static	int		PW_CHANGE_FAIL	= 4;
	public final static	int		DB_ERROR		= 5;
	public final static	int		ERROR			= 6;

	// 계정 정보 읽어오는 SQL 구문
	private String selectSQL(String ID, String PW)
	{
		String sql = "";
		sql  = "select accNO, accID, accEmail, accName, accCDate ";
		sql += "from account ";
		sql += "where accID = '"	+ ID + "' ";
		sql += "and accPW = md5('"	+ PW + "')";
		return sql;
	}

	// 비번 변경하는 SQL 구문
	private String updateSQL(String ID, String PW)
	{
		String sql = "";
		sql  = "update account ";
		sql += "set accPw = md5('"	+ PW + "') ";
		sql += "where accID = '"	+ ID +"'";
		return sql;
	}

	/**로그인 메소드
	 * @param aID 입력된 아이디
	 * @param aPw 입력된 패스워드*/
	public accVO Login(String aID, String aPw)
	{
		// 계정 객체 생성
		accVO vo = null;
		// DB에 연결 시도
		if(this.DBOpen() == false) { return vo; }
		// 인자로 받은 ID / PW 로 계정 정보를 받아옴
		this.OpenQuery(this.selectSQL(aID,aPw));
		if(this.GetNext() == false) { this.Close(); return vo; }
		// 읽어온 계정 정보로 계정 객체 생성
		vo = new accVO(
		this.GetInt("accNO"),				// 계정 일련번호		user account number
		aID,								// 계정 아이디			user account ID
		null,								// 계정 비밀번호		user account password
		this.GetValue("accEmail"),			// 계정 이메일			user Email
		this.GetValue("accName"),			// 관리자 이름			user name
		this.GetDate("accCDate")			// 관리자 계정 생성일	user account create date
		);
		this.Close();
		return vo;
	}

	/**사용 비밀번호 일치 검사 메소드
	 * @param aID 사용자 아이디
	 * @param aPw 사용자 비밀번호
	 */
	// 사용자 번호와 패스워드를 입력받아 비밀번호 일치 검사
	public int IsPwMatch(String aID, String aPw)
	{
		// 입력받은 아이디와 비번 검사
		if( aID == null || aID.equals("") ) { return ERROR;		}
		if( aPw == null || aPw.equals("") ) { return PW_ERROR;	}
		// DB 연결 시도 
		if(this.DBOpen() == false) { return DB_ERROR; }
		// 아이디 비번으로 계정 정보를 불러옴
		this.OpenQuery(this.selectSQL(aID,aPw));
		if(this.GetNext() == false) { this.Close(); return PW_NOT_MATCH; }
		else { this.Close(); return PW_MATCH; }
	}

	 /**로그인 된 상태에서 사용자 비밀번호 변경 메소드
	 * @param vo 사용자 정보 객체 ( 기존 비번을 입력받아 객체에 포함해야 한다)
	 * @param aPw 변경할 사용자 비밀번호*/
	public int PwUpdate(accVO vo, String aPw)
	{
		// 사용자 정보와 바꿀 비번 체크
		if(vo == null || aPw == null || aPw.equals("")) { return PW_ERROR; }
		if(this.DBOpen() == false) { return DB_ERROR; }
		this.OpenQuery(this.selectSQL(vo.getaID(),vo.getaPw()));
		if(this.GetNext() == false) { this.Close(); return PW_NOT_MATCH; }
		// 객체에 있는 기존 비번 정보를 지움
		vo.setaPw(null);
		// 로그인 된 사용자 번호와 변경할 패스워드를 가져와 DB에 비밀번호 재설정
		if(this.RunSQL(this.updateSQL(vo.getaID(), aPw))) { this.Close(); return PW_CHANGE_OK; }
		else { this.DBClose(); return PW_CHANGE_FAIL; }
	}
}