/*--------------------------------
 * Name     : accVO
 * Author   : 김정연
 * Revision : 1.0 2022.09.29 New
 * Modified : 함경환 2022 10 03 15:52
 * -------------------------------*/

package ezen.vo;

import java.sql.Date;

/**
 * @프로젝트명   : recSearch
 * @패키지명     : ezenrec.vo
 * @클래스명     : accVO.java
 */
public class accVO {
	// 필드 선언부 =================================
	private int		    aNo;			// 계정 일련번호		user account number
	private String		aID;			// 계정 아이디			user account ID
	private String		aPw;			// 계정 비밀번호		user account password
	private String		aEmail;			// 계정 이메일			user Email
	private String		aName;			// 관리자 이름			user name
	private Date		aCDate;			// 관리자 계정 생성일	user account create date

	// 기본 생성자
	public accVO() {}

	/**
	 * 변수형에 맞게 입력 받는 생성자
	 * @param userAccountNumber     //계정 일련번호
	 * @param userAccountID         //계정 아이디
	 * @param userAccountPassword   //계정 비밀번호
	 * @param userEmail             //계정 이메일
	 * @param userName              //관리자 이름
	 * @param userAccountCreateDate //관리자 계정 생성일
	 */
	public accVO( int userAccountNumber, String userAccountID, String userAccountPassword, String userEmail, String userName, Date userAccountCreateDate)
	{
		this.setaNo(	userAccountNumber		); // 계정 일련번호
		this.setaID(	userAccountID			); // 계정 아이디
		this.setaPw(	userAccountPassword		); // 계정 비밀번호
		this.setaEmail(	userEmail				); // 계정 이메일
		this.setaName(	userName				); // 관리자 이름
		this.setaCDate(	userAccountCreateDate	); // 관리자 계정 생성일
	}
	/**
	 * 문자열로 입력받는 생성자
	 * @param userAccountNumber			//계정 일련번호
	 * @param userAccountID				//계정 아이디
	 * @param userAccountPassword		//계정 비밀번호
	 * @param userEmail					//계정 이메일
	 * @param userName					//관리자 이름
	 * @param userAccountCreateDate		//관리자 계정 생성일
	 */
	public accVO( String userAccountNumber, String userAccountID, String userAccountPassword, String userEmail, String userName, String userAccountCreateDate)
	{
		this.setaNo(	userAccountNumber		); // 계정 일련번호
		this.setaID(	userAccountID			); // 계정 아이디
		this.setaPw(	userAccountPassword		); // 계정 비밀번호
		this.setaEmail(	userEmail				); // 계정 이메일
		this.setaName(	userName				); // 관리자 이름
		this.setaCDate(	userAccountCreateDate	); // 관리자 계정 생성일
	}

	// getter ==================================
	public int          getaNo()		{ return this.aNo;		}
	public String		getaID()		{ return this.aID;		}
	public String		getaPw()		{ return this.aPw;		}
	public String		getaEmail()		{ return this.aEmail;		}
	public String		getaName()		{ return this.aName;		}
	public Date		    getaCDate()		{ return this.aCDate;		}

	// setter ==================================
	public void setaNo(		int		userAccountNumber		) { this.aNo	 = userAccountNumber;		}
	public void setaID(		String	userAccountID			) { this.aID	 = userAccountID;			}
	public void setaPw(		String	userAccountPassword		) { this.aPw	 = userAccountPassword;		}
	public void setaEmail(	String	userEmail				) { this.aEmail	 = userEmail;				}
	public void setaName(	String	userName				) { this.aName	 = userName;				}
	public void setaCDate(	Date	userAccountCreateDate	) { this.aCDate	 = userAccountCreateDate;	}
	// "2022-10-03" 등의 문자열로 입력 받았을때 처리
	public void setaCDate(	String	userAccountCreateDate	) { this.aCDate = java.sql.Date.valueOf(userAccountCreateDate); }
	// "12" 등의 문자열로 입력 받았을때 처리
	public void setaNo(		String	userAccountNumber		)
	{
		try { this.aNo	= Integer.parseInt(userAccountNumber); }
		catch (NumberFormatException e) { e.printStackTrace(); }
	}

	/** accVO 데이터 출력 메소드 */
	public void PrintInfo() {
		System.out.println("계정 일련번호: " + this.getaNo());
		System.out.println("계정 아이디  : " + this.getaID());
		System.out.println("계정 비밀번호: " + this.getaPw());
		System.out.println("계정 이메일  : " + this.getaEmail());
		System.out.println("관리자 이름  : " + this.getaName());
		System.out.println("계정 생성일  : " + this.getaCDate());
	}
}
