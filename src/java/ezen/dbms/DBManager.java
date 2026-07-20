/**
 * @프로젝트명   	:	recSearch
 * @패키지명		:	ezen.dbms
 * @클래스명		:	DBManager.java
 */

package ezen.dbms;

/**
 * @작성자		:	함경환
 * @작성일		:	Sep 29, 2022 / 12:35:12 PM
 *
 * @변경자		:	함경환
 * @변경일		:	Oct 6, 2022
 *
 * @변경내용 ===================
 * 정리
 * =============================
 */

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;

public class DBManager
{
	private Connection		conn			= null;
	private String			host			= "";
	private String			userid			= "";
	private String			passwd			= "";
	private Statement		stmt			= null;
	private ResultSet		result			= null;
	private boolean			isMonitoring	= true;

	// 기본 생성자
	public DBManager()
	{
		this.setHost(System.getenv("DTEAM_DB_URL"));
		this.setUserid(System.getenv("DTEAM_DB_USER"));
		this.setPasswd(System.getenv("DTEAM_DB_PASSWORD"));
	}

	private void setHost(	String host		) { this.host	= host;		}
	private void setUserid(	String userid	) { this.userid	= userid;	}
	private void setPasswd(	String passwd	) { this.passwd	= passwd;	}

	//DB를 연결한다. 리턴값 : 성공 true, 실패 false
	public boolean DBOpen()
	{
		//JDBC 드라이버를 로딩한다. //데이터베이스에 연결한다.
		try { Class.forName("com.mysql.cj.jdbc.Driver"); this.conn = DriverManager.getConnection(this.host,this.userid,this.passwd); }
		catch (Exception e) { e.printStackTrace(); return false; }
		return true;
	}

	// 데이터베이스 연결을 닫는다.
	public void DBClose() { try { this.conn.close(); } catch (SQLException e) { e.printStackTrace(); } }

	//Insert, Update, Delete SQL 구문 처리
	public boolean RunSQL(String sql)
	{
		if(isMonitoring == true) { this.Sysout(sql); }
		//작업 처리용 클래스를 할당 받는다.
		//SQL 구문을 실행한다.
		try { Statement stmt = this.conn.createStatement(); stmt.executeUpdate(sql); stmt.close(); }
		catch(Exception e) { e.printStackTrace(); return false; }
		return true;
	}

	//SQL Query를 실행한다.
	public boolean OpenQuery(String sql)
	{
		if(isMonitoring == true) { this.Sysout(sql); }
		//작업 처리용 클래스를 할당 받는다.
		try { this.stmt   = this.conn.createStatement(); this.result = this.stmt.executeQuery(sql); }
		catch(Exception e) { e.printStackTrace(); return false; }
		return true;
	}

	//다음 결과를 가져온다.
	public boolean GetNext() { try { return this.result.next(); } catch (SQLException e) { e.printStackTrace(); return false; } }

	//컬럼 값을 문자열로 가져온다.
	public String GetValue(String column) {
		try { return this.result.getString(column); }
		catch (SQLException e) { e.printStackTrace(); return null; }
	}

	//컬럼 값을 불리언으로 가져온다.
	public Boolean GetBoolean(String column) {
		try { return this.result.getBoolean(column); }
		catch (SQLException e) { e.printStackTrace(); return null; }
	}

	//컬럼 값을 정수로 가져온다.
	public int GetInt(String column) {
		try { return this.result.getInt(column); }
		catch (SQLException e) { e.printStackTrace(); return 0; }
	}

	//컬럼 값을 날짜로 가져온다.
	public Date GetDate(String column) {
		try { return this.result.getDate(column); }
		catch (SQLException e) { e.printStackTrace(); return null; }
	}

	//컬럼 값을 시간으로 가져온다.
	public Time GetTime(String column) {
		try { return this.result.getTime(column); }
		catch (SQLException e) { e.printStackTrace(); return null; }
	}

	//컬럼 값을 문자로 가져온다.
	public char GetChar(String column) {
		try { return this.result.getString(column).charAt(0); }
		catch (SQLException e) { e.printStackTrace(); return 0; }
	}

	//SQL Query를 종료한다.
	public void CloseQuery() {
		try { this.result.close(); this.stmt.close(); }
		catch (SQLException e) { e.printStackTrace(); }
	}

	public void Close() {
		this.CloseQuery();
		this.DBClose();
	}

	//sql 구문 따옴표(')재설정
	public String _R(String str)
	{
	    if( str == null || str.equals("") ) return str;
		return str.replace("'","''");
	}

	//널값체크
	public String CheckNULL(Object obj)
	{
		String result = "null";
		if( obj == null || obj.equals("")) return result;
		try
		{
			result = obj.toString();
			if( result == null || result.equals("") ) { return "null"; }
			else
			{
			    if(result.equals("false")||result.equals("true")) return result;
			    return "'" + result + "'";
			}
		}
		catch (Exception e) { e.printStackTrace(); }
		return result;
	}
	// SQL 구문 출력하는 메소드
	public void Sysout(String mesage)
	{
		System.out.println("----------------------------------");
		System.out.println(mesage);
		System.out.println("----------------------------------");
	}
}