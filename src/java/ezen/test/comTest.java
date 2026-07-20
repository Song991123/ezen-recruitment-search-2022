package ezen.test;

import ezen.dto.*;
import ezen.vo.*;

public class comTest 
{
	public static void main (String[] args)
	{
		comVO vo = new comVO();
		comDTO dto = new comDTO();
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
        int runMode = INSERT;
		
		//0(Insert)
		if(runMode == INSERT)
		{
		    for ( int i = 0 ; i < 100 ; i++ )
		    {
		    vo.setcName(String.format("업체%03d",i));
	        vo.setcID(String.format("123-12-%05d",i));
	        vo.setcAddr("서울");
	        vo.setcWeb("www.abc.abc");
	        vo.PrintInfo();
	        
	        if(dto.OverLap(vo.getcID()) == dto.COMID_NOT_OVERLAP)
	        {
	            dto.Insert(vo);
	        }
	        else System.out.println("중복된 사업자번호입니다.");
		    }
		}
		
		if(runMode == READ)
		{
			
		    comVO Rvo = dto.Read(12);
		    Rvo.PrintInfo();
		}
		
	
		if(runMode == UPDATE)
		{
		    vo.setcName("이젠아카데미");
            vo.setcID("123-567892");
            vo.setcAddr("전주");
            vo.setcWeb("www.abc.abc");
            vo.PrintInfo();
            
			dto.Update(vo);
		}
		
	
		if(runMode == DELETE)
		{
			
			dto.Delete("17");
		}
		
		
		
	}
}
