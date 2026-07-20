/*--------------------------------
 * Name     : recTest
 * Author   : 함경환
 * Revision : 1.0 2022.09.29 New
 * Modified : 2022.09.30 송정현 수정
 * -------------------------------*/
package ezen.test;

import java.util.List;

import ezen.vo.*;

public class test {

	public static void printList(List<String> list)
	{
		if( list == null ) return;
		for( String key : list)
		{
			System.out.println(key);
		}
		System.out.println("");
	}

	public static void main(String[] args) {
		recVO vo = new recVO();
		List<String> list = null;

		vo.setrNo(1);
		vo.setrCate('A');
		vo.setrMName("홍길동");
		vo.setrMTel("01012341234");
		vo.setrMEmail("	test@ezen.co.kr");
		vo.setrTitle("자바 개발자 모집");
		vo.setrWorks("자바 웹 앱 개발");
		vo.setrWDate(java.sql.Date.valueOf("2022-09-29"));
		vo.setrSDate(java.sql.Date.valueOf("2022-09-30"));
		vo.setrEDate(java.sql.Date.valueOf("2022-10-30"));
		vo.setrRegular(false);
		vo.setrCFlag(false);
		vo.setrCDate("");
		vo.setrCrr("  A : B : C : D   "); 
		vo.setrCrrMin(1);
		vo.setrCrrMax(10);
		vo.setrEdu(" B :  D : E    : F ");
		vo.setrEType("A");
		vo.setrPType("A:C");
		vo.setrPMin(230);
		vo.setrPMax(500);
		vo.setrPBonus(500);
		vo.setrDType("5");
		vo.setrMeal("1");
		vo.setrMil(true);
		vo.setrLicense("정보처리기사:정보처리산업기사:정보처리기능사");
		vo.setrMajor("컴퓨터공학:소프트웨어공학");
		vo.setrEtc("  A : B : C : D : F  ");
		vo.setrTeam(true);
		vo.setrTeacher(false);
		vo.setrWSTime(java.sql.Time.valueOf("09:00:00"));
		vo.setrWETime(java.sql.Time.valueOf("18:00:00"));
		// vo.setVo();
		vo.PrintInfo();

		// 카테고리
		printList(vo.getCareerTag());
		// 상시채용 여부
		System.out.println(vo.getRegularTag());
		// 알선 마감 여부
		System.out.println(vo.getCloseFlagTag());
		// 경력 구분
		printList(vo.getCareerTag());
		// 학력 구분
		printList(vo.getEduTag());
		// 고용 형태
		printList(vo.getETypeTag());
		// 급여 형태
		printList(vo.getPTypeTag());
		// 근무 형태
		System.out.println(vo.getDTypeTag());
		// 식비 제공
		System.out.println(vo.getMealTag());
		// 자격증
		printList(vo.getLicenseTag());
		// 전공
		printList(vo.getMajorTag());
		// 기타우대 사항
		list = vo.getETCTag();
		printList(list);
		// 취업 지원팀 추천 여부
		System.out.println(vo.getTeamFlagTag());
		// 강사 추천 여부
		System.out.println(vo.getTeacherFlagTag());
	}
}
