/**
 * @프로젝트명	:	recSearch
 * @패키지명	:	ezen.test
 * @클래스명	:	tempVO.java
 */

package ezen.test;

/**
 * @작성자		:	함경환
 * @작성일		:	Oct 6, 2022 / 2:16:32 PM
 *
 * @변경자		:
 * @변경일		:	Oct 6, 2022 / 2:16:32 PM
 *
 * @변경내용 ===================
 * 
 * =============================
 */

public class tempVO
{
    private String str;
    public String getStr() { return str; }
    public void setStr(String str)
    {
        if( str == null )
        {
            
        }
            this.str = str;
    }
    public tempVO() {}
    public tempVO(String str) { this.setStr(str); }

}
