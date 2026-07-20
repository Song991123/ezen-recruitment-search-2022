/*--------------------------------
 * Name     : recTest
 * Author   : 송정현
 * Revision : 1.0 2022.09.30 New
 * Modified : 
 * -------------------------------*/
package ezen.test;

import java.util.List;

import ezen.dto.*;
import ezen.vo.*;

/**
 * @프로젝트명	:	recSearch
 * @패키지명		:	ezenrec.test
 * @클래스명		:	recTest.java
 */
public class recTest {
	
	public static void main(String[] args) {
		comVO cvo   = new comVO();
		
		recDTO dto = new recDTO();
		List<String> list = null;
		
		/*========================
		 * INSERT = 정보 등록
		 * READ   = 정보 조회
		 * UPDATE = 정보 수정
		 * DELETE = 정보 삭제
		 * ======================*/
		final int INSERT = 0;
		final int READ   = 1;
		final int UPDATE = 2;
		final int DELETE = 3;
		
		// 어떤 모드로 실행할지 변수로 설정
		int runMode = UPDATE;
		
		if(runMode == INSERT)
		{
		    int startNo = 200;
		    recVO vo   = new recVO();
		    for( int i = startNo ; i < 260 ; i++ )
		    {
    			// 번호를 받아오기 위해 comVO 객체 생성
    			cvo.setcNo((i%20)+210);
    			
    			// recVO 객체 생성
    			vo.setVo(cvo);
    			vo.setrCate('C');
    			vo.setrMName(String.format("박길동%03d",i));
    			vo.setrMTel("01024243535");
    			vo.setrMEmail(String.format("test%03d@ezen.co.kr",i));
    			vo.setrTitle(String.format("설계사 모집%03d",i));
    			vo.setrWorks("건축 설계 및 디자인");
    //			vo.setrSDate(java.sql.Date.valueOf("2022-09-30"));
    			vo.setrSDate("2022-11-20");
    			vo.setrEDate("2023-02-20");
    			vo.setrRegular(false);
//    			vo.setrCFlag(false);
//    			vo.setrCDate("2022-10-30");
    			vo.setrCrr("C:D");
    			vo.setrCrrMin(1);
    			vo.setrCrrMax(10);
    			vo.setrEdu("E:F");
    			vo.setrEType("A");
    			vo.setrPType("A:C");
    			vo.setrPMin(200);
    			vo.setrPMax(300);
    			vo.setrPBonus(200);
    			vo.setrDType("5");
    			vo.setrMeal("1");
    			vo.setrMil(true);
    			vo.setrLicense("건축설계사");
    			vo.setrMajor("건축과:토목과:디자인");
    			vo.setrEtc("A:B:C:D:F");
    			vo.setrTeam(true);
    			vo.setrTeacher(false);
    			vo.setrWSTime("09:00:00");
    			vo.setrWETime("18:00:00");
    			vo.PrintInfo();
    			dto.Insert(vo);
		    }
		}
		else if(runMode == READ)
		{
			recVO vo = dto.Read(35);
			vo.PrintInfo();	
			
		}
		else if(runMode == UPDATE)
		{
			recVO vo   = new recVO();
			// 번호를 받아오기 위해 comVO 객체 생성
			cvo.setcNo(1);
			
			// recVO 객체 생성
			vo.setrNo(5);
			vo.setVo(cvo);
			vo.setrCate('A');
			vo.setrMName("성춘향");
			vo.setrMTel("01098749874");
			vo.setrMEmail("	test2@ezen.co.kr");
			vo.setrTitle("자바 개발자 모집2");
			vo.setrWorks("자바 웹 앱 개발2");
			vo.setrSDate(java.sql.Date.valueOf("2022-09-30"));
			vo.setrEDate(java.sql.Date.valueOf("2022-10-30"));
			vo.setrRegular(false);
			vo.setrCFlag(false);
			vo.setrCDate(java.sql.Date.valueOf("2022-10-30"));
			vo.setrCrr("  A : B : C : D   ");
			vo.setrCrrMin(1);
			vo.setrCrrMax(10);
			vo.setrEdu(" B :  D : E  : F ");
			vo.setrEType("A");
			vo.setrPType("A:C");
			vo.setrPMin(230);
			vo.setrPMax(500);
			vo.setrPBonus(500);
			vo.setrDType("5");
			vo.setrMeal("1");
			vo.setrMil(true);
			vo.setrLicense("정보처리기사:정보처리산업기사:정보처리기능사");
			vo.setrMajor("컴퓨터공학:컴퓨터소프트웨어공학");
			vo.setrEtc("  A : B : C : D : F  ");
			vo.setrTeam(false);
			vo.setrTeacher(false);
			vo.setrWSTime(java.sql.Time.valueOf("09:00:00"));
			vo.setrWETime(java.sql.Time.valueOf("18:00:00"));

			vo.PrintInfo();
			
			dto.Update(vo);
		}
		else if(runMode == DELETE)
		{
			dto.Delete("10");
		}
	}
	
	public static void printList(List<String> list)
	{
		if( list == null ) return;
		for( String key : list)
		{
			System.out.println(key);
		}
		System.out.println("");
	}
}
