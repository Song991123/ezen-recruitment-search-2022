/**
 * @프로젝트명	:	recSearch
 * @패키지명	:	ezen.test
 * @클래스명	:	listTest.java
 */

package ezen.test;

import ezen.dto.*;
import ezen.vo.*;

/**
 * @작성자		:	함경환
 * @작성일		:	Oct 5, 2022 / 2:34:10 PM
 *
 * @변경자		:
 * @변경일		:	Oct 5, 2022 / 2:34:10 PM
 *
 * @변경내용 ===================
 * 
 * =============================
 */

public class listTest
{
    public static void main(String[] args)
    {
        listDTO dto = new listDTO();
        System.out.println(dto.GetTotal("C"));
        dto.GetComList();
        for( comVO vo : dto.GetComListArray() ) { vo.PrintInfo(); }
    }
}
