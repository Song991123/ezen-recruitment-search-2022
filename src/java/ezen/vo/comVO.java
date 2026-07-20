/*--------------------------------
 * Name     : comVO
 * Author   : 송정현
 * Revision : 1.0 2022.09.29 New
 * Modified : 함경환 2022 10 03 16:00
 * -------------------------------*/

package ezen.vo;

import java.sql.Date;
import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

/**
 * @프로젝트명	:	recSearch
 * @패키지명		:	ezenrec.vo
 * @클래스명		:	comVO.java
 */

public class comVO {
	//필드 선언부 =================================
	private int		cNo;						//구인 업체 등록 일련번호	company number
	private String	cName;						//구인 업체 명칭		company Name
	private String	cID;						//업체 사업자번호		company ID number
	private String	cAddr;						//업체 주소			company address
	private String	cWeb;						//업체 사이트			company web site URL
	private Date	cWDate;						//업체 정보 등록 일자		company write date
	private Date	cLDate;						//업체 정보 수정 일자		company last update date

	// 기본 생성자
	public comVO() {}
	
	// request를 인자로 받는 생성자
	public comVO(HttpServletRequest request)
	{
		// request에서 파싱
		String cNo			= request.getParameter("cNo");
		String cName		= request.getParameter("cName");
		String cID			= request.getParameter("cID");
		String cAddr_pre	= request.getParameter("cAddr_pre");
		String cAddr_post	= request.getParameter("cAddr_post");
		String cWeb			= request.getParameter("cWeb");

		// 유효값 체크
		if( cNo			== null || cNo.equals("")			) { cNo			= "0"; };
		if( cName		== null || cName.equals("")			) { cName		= "ERROR"; };
		if( cID			== null || cID.equals("")			) { cID			= "ERROR"; };
		if( cAddr_pre	== null || cAddr_pre.equals("")		) { cAddr_pre	= "ERROR"; };
		if( cAddr_post	== null || cAddr_post.equals("")	) { cAddr_post	= ""; };
		if( cWeb		== null || cWeb.equals("")			) { cWeb		= ""; };

		// 앞뒤 빈칸 제거
		cNo			= cNo.trim();
		cName		= cName.trim();
		cID			= cID.trim();
		cAddr_pre	= cAddr_pre.trim();
		cAddr_post	= cAddr_post.trim();
		cWeb		= cWeb.trim();

		// 유효 범위 체크
		if( cID.length() != 12 ) { cID = "ERROR"; };
		String cAddr = cAddr_pre + " : " + cAddr_post;

		this.setcNo(	cNo		);
		this.setcName(	cName	);
		this.setcID(	cID		);
		this.setcAddr(	cAddr	);
		this.setcWeb(	cWeb	);
	}

	/**
	 * 변수형에 맞게 입력 받는 생성자
	 * @param companyNumber						//구인 업체 등록 일련번호	company number
	 * @param companyName						//구인 업체 명칭		company Name
	 * @param companyIDNumber					//업체 사업자번호		company ID number
	 * @param companyAddress					//업체 주소			company address
	 * @param companyWebSiteURL					//업체 사이트			company web site URL
	 * @param companyWriteDate					//업체 정보 등록 일자		company write date
	 * @param companyLastUpdateDate				//업체 정보 수정 일자		company last update date
	 */
	public comVO(
		int		companyNumber,					//구인 업체 등록 일련번호	company number
		String	companyName,					//구인 업체 명칭		company Name
		String	companyIDNumber,				//업체 사업자번호		company ID number
		String	companyAddress,					//업체 주소			company address
		String	companyWebSiteURL,				//업체 사이트			company web site URL
		Date	companyWriteDate,				//업체 정보 등록 일자		company write date
		Date	companyLastUpdateDate			//업체 정보 수정 일자		company last update date
	)
	{
		this.setcNo(	companyNumber			);	//구인 업체 등록 일련번호	company number
		this.setcName(	companyName				);	//구인 업체 명칭		company Name
		this.setcID(	companyIDNumber			);	//업체 사업자번호		company ID number
		this.setcAddr(	companyAddress			);	//업체 주소			company address
		this.setcWeb(	companyWebSiteURL		);	//업체 사이트			company web site URL
		this.setcWDate(	companyWriteDate		);	//업체 정보 등록 일자		company write date
		this.setcLDate(	companyLastUpdateDate	);	//업체 정보 수정 일자		company last update date
	}
	/**
	 * 문자열로 입력 받는 생성자
	 * @param companyNumber						//구인 업체 등록 일련번호	company number
	 * @param companyName						//구인 업체 명칭		company Name
	 * @param companyIDNumber					//업체 사업자번호		company ID number
	 * @param companyAddress					//업체 주소			company address
	 * @param companyWebSiteURL					//업체 사이트			company web site URL
	 * @param companyWriteDate					//업체 정보 등록 일자		company write date
	 * @param companyLastUpdateDate				//업체 정보 수정 일자		company last update date
	 */
	public comVO(
		String	companyNumber,					//구인 업체 등록 일련번호	company number
		String	companyName,					//구인 업체 명칭		company Name
		String	companyIDNumber,				//업체 사업자번호		company ID number
		String	companyAddress,					//업체 주소			company address
		String	companyWebSiteURL				//업체 사이트			company web site URL
//		String	companyWriteDate,				//업체 정보 등록 일자		company write date
//		String	companyLastUpdateDate			//업체 정보 수정 일자		company last update date
	)
	{
		this.setcNo(	companyNumber			);	//구인 업체 등록 일련번호	company number
		this.setcName(	companyName				);	//구인 업체 명칭		company Name
		this.setcID(	companyIDNumber			);	//업체 사업자번호		company ID number
		this.setcAddr(	companyAddress			);	//업체 주소			company address
		this.setcWeb(	companyWebSiteURL		);	//업체 사이트			company web site URL
//		this.setcWDate(	companyWriteDate		);	//업체 정보 등록 일자		company write date
//		this.setcLDate(	companyLastUpdateDate	);	//업체 정보 수정 일자		company last update date
	}

	//getter ==================================
	public int		getcNo()	{ return this.cNo;		}		//구인 업체 등록 일련번호	company number
	public String	getcName()	{ return this.cName;	}		//구인 업체 명칭		company Name
	public String	getcID()	{ return this.cID;		}		//업체 사업자번호		company ID number
	public String	getcAddr()	{ return this.cAddr;	}		//업체 주소			company address
	public String	getcWeb()	{ return this.cWeb;		}		//업체 사이트			company web site URL
	public Date		getcWDate()	{ return this.cWDate;	}		//업체 정보 등록 일자		company write date
	public Date		getcLDate()	{ return this.cLDate;	}		//업체 정보 수정 일자		company last update date

	//setter ==================================
	public void setcNo(		int		companyNumber			) { this.cNo	= companyNumber;			}
	public void setcName(	String	companyName				) { this.cName	= companyName;				}
	public void setcID(		String	companyIDNumber			) { this.cID	= companyIDNumber;			}
	public void setcAddr(	String	companyAddress			) { this.cAddr	= companyAddress;	        }
	public void setcWeb(	String	companyWebSiteURL		) { this.cWeb	= companyWebSiteURL;        }
	public void setcWDate(	Date	companyWriteDate		) { this.cWDate	= companyWriteDate;			}
	public void setcLDate(	Date	companyLastUpdateDate	) { this.cLDate	= companyLastUpdateDate;	}
	// 문자열로 받았을때 처리
	public void setcWDate(	String	companyWriteDate		) { this.cWDate	= java.sql.Date.valueOf(companyWriteDate);		}
	// 문자열로 받았을때 처리
	public void setcLDate(	String	companyLastUpdateDate	) { this.cLDate	= java.sql.Date.valueOf(companyLastUpdateDate);	}
	// 문자열로 받았을때 처리
	public void setcNo(		String	companyNumber			) { try { this.cNo = Integer.parseInt(companyNumber); } catch (NumberFormatException e) { e.printStackTrace(); } }

	public List<String> getcAddrValue()
	{
	    if(this.getcAddr() == null) return null;
	    List<String> list = null;
	    list = Arrays.asList(this.getcAddr().split(":"));
	    
	    return list;
	}
	
	/**comVO 데이터 출력 메소드*/
	public void PrintInfo()
	{
		System.out.println("구인 업체 등록 일련번호  : " + this.getcNo()		);
		System.out.println("구인 업체 명칭           : " + this.getcName()		);
		System.out.println("업체 사업자번호          : " + this.getcID()		);
		System.out.println("업체 주소                : " + this.getcAddr()		);
		System.out.println("업체 사이트              : " + this.getcWeb()		);
		System.out.println("업체 정보 등록 일자      : " + this.getcWDate()		);
		System.out.println("업체 정보 수정 일자      : " + this.getcLDate()		);
	}
}
