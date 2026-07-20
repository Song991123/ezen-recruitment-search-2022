/**
 * @프로젝트명	:	recSearch
 * @패키지명	:	ezen.test
 * @클래스명	:	temp.java
 */

package ezen.test;

import java.util.Arrays;

/**
 * @작성자		:	함경환
 * @작성일		:	Oct 6, 2022 / 2:15:33 PM
 *
 * @변경자		:
 * @변경일		:	Oct 6, 2022 / 2:15:33 PM
 *
 * @변경내용 ===================
 * 
 * =============================
 */

public class temp
{
    public static void main(String[] args)
    {
        String[] strArr = new String[] { "1", "2", "3" };

        String str = Arrays.toString(strArr);
        System.out.println("Java String array to String = " + str);

        str = convertStringArrayToString(strArr, ":");
        System.out.println("Convert Java String array to String = " + str);

    }

    private static String convertStringArrayToString(String[] strArr, String delimiter) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr)
            sb.append(str).append(delimiter);
        return sb.substring(0, sb.length() - 1);
    }
}
