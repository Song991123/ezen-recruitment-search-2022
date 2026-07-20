/*--------------------------------
 * Name     : recTest
 * Author   : 김정연
 * Revision : 1.0 2022.09.30 New
 * Modified :
 * -------------------------------*/
package ezen.test;

import ezen.dto.*;
import ezen.vo.*;

public class accTest
{

	public static void main(String[] args)
	{
		accVO vo = new accVO();
		accDTO dto = new accDTO();
		// 0:로그인 1:비번확인 2:비번변경
		int runmode = 0;

		if(runmode == 0)
		{
			//로그인
			accVO loginvo;
			loginvo = dto.Login("ezen", "ezen");
			if( loginvo == null)
			{
				System.out.println("로그인 실패");
				
			}else
			{
				System.out.println("로그인 성공");
				loginvo.PrintInfo();
			}
		}
		if(runmode == 1)
		{
			//비밀번호 일치 여부
			int pwmatch = dto.IsPwMatch("ezen","ezen");
			System.out.print(pwmatch);
			if( pwmatch == accDTO.PW_MATCH)
			{
				System.out.println("비밀번호 일치 -> 변경 페이지로 보냄");
			}
			else if(pwmatch == accDTO.PW_ERROR)
			{
				System.out.println("비밀번호 오류");
			}
			else if(pwmatch == accDTO.PW_NOT_MATCH)
			{
				System.out.println("비밀번호가 일치하지 않습니다.");
			}
		}
		if(runmode == 2)
		{
			//비밀번호 변경
			vo.setaPw("ezen");
			dto.PwUpdate(vo,"ezen2");
		}
	}
}
