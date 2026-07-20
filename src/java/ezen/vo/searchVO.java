/*--------------------------------
 * Name     : searchVO
 * Author   : 송정현
 * Revision : 1.0 2022.10.01 New
 * Modified :
 * -------------------------------*/
package ezen.vo;

import java.sql.Date;
import java.sql.Time;
import javax.servlet.http.HttpServletRequest;

/**
 * @프로젝트명   :   recSearch
 * @패키지명    :   ezen.vo
 * @클래스명    :   searchVO.java
 */
public class searchVO
{
    // 검색용 필드 멤버 ======================================
    private String  type;                   // 검색할 종류 C : 업체 / R : 알선
    private String  key;                    // 검색할 키
    private String  value;                  // 검색할 키의 값
    // 정렬용 필드 멤버
    private String  sortCol;                // 정렬 컬럼
    private String  sortOrder;              // 오름/내림차순
    // 페이징을 위한 필드 멤버
    private int     curPage;                // 현재 페이지
    private int     listCount;              // 목록에 표시할 글 개수

    //
    public String getType()     { return this.type;     }
    public String getKey()      { return this.key;      }
    public String getValue()    { return this.value;    }
    public String getTypeTag()
    {
        if( this.getType() == null ) { return null;}
        return this.getType().equals("C") ? "comNo" : this.getType().equals("R") ? "recNo" : "" ;
    }

    public String   getSortCol()    { return sortCol;   }
    public String   getSortOrder()  { return sortOrder; }
    public int      getCurPage()    { return curPage;   }
    public int      getListCount()  { return listCount; }

    public String   getrCate()      { return rCate;     }
    public String   getrCFlag()     { return rCFlag;    }


    // comVO 변수들 ======================================
    private String  cNo;        //company number                구인 업체 등록 일련번호
    private String  cName;      //company Name                  구인 업체 명칭
    private String  cID;        //company ID number             업체 사업자번호
    private String  cAddr;      //company address               업체 주소
    private String  cWeb;       //company web site URL          업체 사이트
    private String  cWDate;     //company write date            업체 정보 등록 일자
    private String  cLDate;     //company last update date      업체 정보 수정 일자

    // recVO 변수들 ======================================
    private String  rNo;        //  recruit Number              알선 정보 등록 일련 번호
    private String  rCate;      //  recruit Category            알선 정보 구분
    private String  rMName;     //  recruit Manager Name        알선 정보 담당자 성명
    private String  rMTel;      //  recruit Manager Telephone   알선 정보 담당자 전화번호
    private String  rMEmail;    //  recruit Manager Email       알선 정보 담당자 이메일
    private String  rTitle;     //  recruit Title               알선 정보 채용 공고명
    private String  rWorks;     //  recruit Works               알선 정보 채용 담당업무
    private String  rWDate;     //  recruit Write Date          알선 정보 등록 일자
    private String  rSDate;     //  recruit Start Date          채용 시작 일자
    private String  rEDate;     //  recruit End Date            채용 마감 일자
    private String  rRegular;   //  recruit Regular             상시 채용 여부
    private String  rCFlag;     //  recruit Close Flag          알선 정보 마감 여부
    private String  rCDate;     //  recruit Close Date          알선 정보 마감 처리 일자
    private String  rCrr;       //  recruit Career              지원 자격 경력 조건
    private String  rCrrMin;    //  recruit Career Min          지원 자격의 최소 경력
    private String  rCrrMax;    //  recruit Career Max          지원 자격의 최대 경력
    private String  rEdu;       //  recruit Education           지원 자격의 학력 조건
    private String  rEType;     //  recruit Employ Type         근무 조건의 고용 형태
    private String  rPType;     //  recruit Pay Type            근무 조건의 급여 형태
    private String  rPMin;      //  recruit Pay Min             급여의 최저 금액
    private String  rPMax;      //  recruit Pay Max             급여의 최대 금액
    private String  rPBonus;    //  recruit Pay Bonus           근무 조건의 상여금 금액
    private String  rDType;     //  recruit Day Type            근무 조건의 근무 형태
    private String  rMeal;      //  recruit Meal                근무 조건의 식사(비) 제공
    private String  rMil;       //  recruit Military            지원 자격의 병역 형태
    private String  rLicense;   //  recruit License             지원 자격의 요구 자격증
    private String  rMajor;     //  recruit Major               지원 자격의 요구 전공
    private String  rEtc;       //  recruit Etc                 지원 자격의 기타 우대 사항
    private String  rTeam;      //  recruit Team Recommend      알선 정보의 지원팀 추천 여부
    private String  rTeacher;   //  recruit Teacher Recommend   알선 정보의 강사 추천 여부
    private String  rWSTime;    //  recruit Work Start Time     근무 조건의 근무 시작 시간
    private String  rWETime;    //  recruit Work End Time       근무 조건의 근무 마감 시간

    //기본 생성자
    public searchVO() {}

    //모든 인자를 받는 생성자
    public searchVO(HttpServletRequest request)
    {
        Set(request);
    }

    // 수동 설정용 셋터들
    public void setType(        String  type        ) { this.type       = type;      }
    public void setValue(       String  value       ) { this.value      = value;     }
    public void setSortCol(     String  sortCol     ) { this.sortCol    = sortCol;   }
    public void setSortOrder(   String  sortOrder   ) { this.sortOrder  = sortOrder; }
    public void setListCount(   int     listCount   ) { this.listCount  = listCount; }
    public void setrTeam(       String  rTeam       ) { this.rTeam      = rTeam;     }
    public void setrTeacher(    String  rTeacher    ) { this.rTeacher   = rTeacher;  }
    public void setrCate(       String  rCate       ) { this.rCate      = rCate;     }
    public void setKey(         String  key         ) { this.key        = key;       }
    public void setrCFlag(      String  rCFlag      ) { this.rCFlag     = rCFlag;    }
    /**초깃값 설정 메소드
     * @param request 받은 파라미터 값*
     * @param name    파라미터 이름
     * @param initValue null값일 경우 이름 재설정*/
    private String GetParam(HttpServletRequest request,String name,String initValue)
    {
        String value = request.getParameter(name);
        if(value == null) value = initValue;
        return value;
    }

    /**초깃값 설정 메소드(null이면 ""로 자동 설정)
     * @param request 받은 파라미터 값*
     * @param name    파라미터 이름*/
    private String GetParam(HttpServletRequest request,String name)
    {
        return GetParam(request,name,"");
    }

    private String GetParamValues(HttpServletRequest request,String name,String initValue)
    {
        String[] strArr = request.getParameterValues(name);
        String result = convertStringArrayToString(strArr, ":");
        if(result == null) result = initValue;
        return result;
    }

    // private String GetParamValues(HttpServletRequest request,String name)
    // {
    //  return GetParamValues(request,name,"");
    // }

    public void Set(HttpServletRequest request)
    {
        this.type       = GetParam(request,"type", this.getType());

        this.sortCol   = GetParam(request,"sortCol", this.getTypeTag());       // 정렬 컬럼              (null : recNo)
        this.sortOrder = GetParam(request,"sortOrder","desc");                 // 오름/내림차순          (null : desc)
        this.curPage   = Integer.parseInt(GetParam(request,"curPage","1"));    // 현재 페이지             (null : 1)
        this.listCount = Integer.parseInt(GetParam(request,"listCount","10")); // 목록에 표시할 글 개수 (null : 10)

        this.cNo      = GetParam(request,"cNo");                            // 구인 업체 등록 일련번호
        this.cName    = GetParam(request,"cName");                          // 구인 업체 명칭
        this.cID      = GetParam(request,"cID");                            // 업체 사업자번호
        this.cAddr    = GetParam(request,"cAddr");                          // 업체 주소
        this.cWeb     = GetParam(request,"cWeb");                           // 업체 사이트
        this.cWDate   = GetParam(request,"cWDate");                         // 업체 정보 등록 일자
        this.cLDate   = GetParam(request,"cLDate");                         // 업체 정보 수정 일자

        this.rNo      = GetParam(request,"rNo");            // 알선 정보 등록 일련 번호
        this.rCate    = GetParam(request,"rCate");          // 알선 정보 구분
        this.rMName   = GetParam(request,"rMName");         // 알선 정보 담당자 성명

        this.rMTel    = GetParam(request,"rMTel");             // 알선 정보 담당자 전화번호
        if(this.rMTel!=null)
        {
            this.rMTel = this.rMTel.replace("-", "");
        }
        this.rMEmail  = GetParam(request,"rMEmail");        // 알선 정보 담당자 이메일
        this.rTitle   = GetParam(request,"rTitle");         // 알선 정보 채용 공고명
        this.rWorks   = GetParam(request,"rWorks");         // 알선 정보 채용 담당업무
        this.rWDate   = GetParam(request,"rWDate");         // 알선 정보 등록 일자
        this.rSDate   = GetParam(request,"rSDate");         // 채용 시작 일자
        this.rEDate   = GetParam(request,"rEDate");         // 채용 마감 일자
        this.rRegular = GetParam(request,"rRegular");       // 상시 채용 여부
        this.rCFlag   = GetParam(request,"rCFlag");         // 알선 정보 마감 여부
        this.rCDate   = GetParam(request,"rCDate");         // 알선 정보 마감 처리 일자
        this.rCrr     = GetParamValues(request,"rCrr","A");         // 지원 자격 경력 조건        (null : 전체)
        this.rCrrMin  = GetParam(request,"rCrrMin", "0");   // 지원 자격의 최소 경력   (null : 0)
        this.rCrrMax  = GetParam(request,"rCrrMax", "0");   // 지원 자격의 최대 경력       (null : 0)
        this.rEdu     = GetParamValues(request,"rEdu","F");         // 지원 자격의 학력 조건       (null : 무관)
        this.rEType   = GetParamValues(request,"rEType","A");       // 근무 조건의 고용 형태       (null : 정규직)
        this.rPType   = GetParamValues(request,"rPType", "C");    // 근무 조건의 급여 형태     (null : 면접 후 결정)
        this.rPMin    = GetParam(request,"rPMin");     // 급여의 최저 금액          (null : 0)
        this.rPMax    = GetParam(request,"rPMax");     // 급여의 최대 금액          (null : 0)
        this.rPBonus  = GetParam(request,"rPBonus");        // 근무 조건의 상여금 금액
        this.rDType   = GetParam(request,"rDType");     // 근무 조건의 근무 형태       (null : 주 5일)
        this.rMeal    = GetParam(request,"rMeal","0");      // 근무 조건의 식사(비) 제공 (null : 미지급)
        this.rMil     = GetParam(request,"rMil");           // 지원 자격의 병역 형태
        this.rLicense = GetParam(request,"rLicense");       // 지원 자격의 요구 자격증
        this.rMajor   = GetParam(request,"rMajor");         // 지원 자격의 요구 전공
        this.rEtc     = GetParam(request,"rEtc");           // 지원 자격의 기타 우대 사항
        this.rTeam    = GetParam(request,"rTeam", "0");          // 알선 정보의 지원팀 추천 여부
        this.rTeacher = GetParam(request,"rTeacher", "0");       // 알선 정보의 강사 추천 여부
        this.rWSTime  = GetParam(request,"rWSTime");        // 근무 조건의 근무 시작 시간
        this.rWETime  = GetParam(request,"rWETime");        // 근무 조건의 근무 마감 시간
//      this.printInfo();
    }

    public String GetViewLink(String str)
    {
        try
        {
            int reslut = Integer.parseInt(str);
            return GetViewLink(reslut);
        }catch (NumberFormatException e)
        {
            e.printStackTrace();
        }
        return "";
    }
    
    /**
     * 게시물을 볼 때 받아서 가져오는 메소드
     * @param no 게시물 번호*/
    public String GetViewLink(int no)
    {
        String link = "";
        link  = "type="      + this.type;
        link += "&key="      + this.key;
        link += "&value="      + this.value;
        link += "&sortCol="      + this.sortCol;
        link += "&sortOrder="  + this.sortOrder;
        link += "&curPage="    + this.curPage;
        link += "&listCount="  + this.listCount;
        link += "&cNo="        + this.cNo;
        link += "&cName="      + this.cName;
        link += "&cID="        + this.cID;
        link += "&cAddr="      + this.cAddr;
        link += "&cWeb="       + this.cWeb;
        link += "&cWDate="     + this.cWDate;
        link += "&cLDate="     + this.cLDate;
        link += "&rNo="        + no;
        link += "&rCate="      + this.rCate;
        link += "&rMName="     + this.rMName;
        link += "&rMTel="      + this.rMTel;
        link += "&rMEmail="    + this.rMEmail;
        link += "&rTitle="     + this.rTitle;
        link += "&rWorks="     + this.rWorks;
        link += "&rWDate="     + this.rWDate;
        link += "&rSDate="     + this.rSDate;
        link += "&rEDate="     + this.rEDate;
        link += "&rRegular="   + this.rRegular;
        link += "&rCFlag="     + this.rCFlag;
        link += "&rCDate="     + this.rCDate;
        link += "&rCrr="       + this.rCrr;
        link += "&rCrrMin="    + this.rCrrMin;
        link += "&rCrrMax="    + this.rCrrMax;
        link += "&rEdu="       + this.rEdu;
        link += "&rEType="     + this.rEType;
        link += "&rPType="     + this.rPType;
        link += "&rPMin="      + this.rPMin;
        link += "&rPMax="      + this.rPMax;
        link += "&rPBonus="    + this.rPBonus;
        link += "&rDType="     + this.rDType;
        link += "&rMeal="      + this.rMeal;
        link += "&rMil="       + this.rMil;
        link += "&rLicense="   + this.rLicense;
        link += "&rMajor="     + this.rMajor;
        link += "&rEtc="       + this.rEtc;
        link += "&rTeam="      + this.rTeam;
        link += "&rTeacher="   + this.rTeacher;
        link += "&rWSTime="    + this.rWSTime;
        link += "&rWETime="    + this.rWETime;
        return link;
    }
    public String GetListLink()
    {
        String link = "";
        link  = "type="      + this.type;
        link += "&key="      + this.key;
        link += "&value="      + this.value;
        link += "&sortCol="      + this.sortCol;
        link += "&sortOrder="  + this.sortOrder;
        link += "&curPage="    + this.curPage;
        link += "&listCount="  + this.listCount;
        link += "&cNo="        + this.cNo;
        link += "&cName="      + this.cName;
        link += "&cID="        + this.cID;
        link += "&cAddr="      + this.cAddr;
        link += "&cWeb="       + this.cWeb;
        link += "&cWDate="     + this.cWDate;
        link += "&cLDate="     + this.cLDate;
        link += "&rCate="      + this.rCate;
        link += "&rMName="     + this.rMName;
        link += "&rMTel="      + this.rMTel;
        link += "&rMEmail="    + this.rMEmail;
        link += "&rTitle="     + this.rTitle;
        link += "&rWorks="     + this.rWorks;
        link += "&rWDate="     + this.rWDate;
        link += "&rSDate="     + this.rSDate;
        link += "&rEDate="     + this.rEDate;
        link += "&rRegular="   + this.rRegular;
        link += "&rCFlag="     + this.rCFlag;
        link += "&rCDate="     + this.rCDate;
        link += "&rCrr="       + this.rCrr;
        link += "&rCrrMin="    + this.rCrrMin;
        link += "&rCrrMax="    + this.rCrrMax;
        link += "&rEdu="       + this.rEdu;
        link += "&rEType="     + this.rEType;
        link += "&rPType="     + this.rPType;
        link += "&rPMin="      + this.rPMin;
        link += "&rPMax="      + this.rPMax;
        link += "&rPBonus="    + this.rPBonus;
        link += "&rDType="     + this.rDType;
        link += "&rMeal="      + this.rMeal;
        link += "&rMil="       + this.rMil;
        link += "&rLicense="   + this.rLicense;
        link += "&rMajor="     + this.rMajor;
        link += "&rEtc="       + this.rEtc;
        link += "&rTeam="      + this.rTeam;
        link += "&rTeacher="   + this.rTeacher;
        link += "&rWSTime="    + this.rWSTime;
        link += "&rWETime="    + this.rWETime;
        return link;
    }
    /**
     * 페이지 번호를 눌렀을 때 받아서 가져오는 메소드
     * @param pageno 페이지 번호*/
    public String GetPageLink(int pageNo)
    {
        String link = "";
        link  = "type="      + this.type;
        link += "&key="      + this.key;
        link += "&value="      + this.value;
        link += "&sortCol="      + this.sortCol;
        link += "&sortOrder="  + this.sortOrder;
        link += "&curPage="    + pageNo;
        link += "&listCount="  + this.listCount;
        link += "&cNo="        + this.cNo;
        link += "&cName="      + this.cName;
        link += "&cID="        + this.cID;
        link += "&cAddr="      + this.cAddr;
        link += "&cWeb="       + this.cWeb;
        link += "&cWDate="     + this.cWDate;
        link += "&cLDate="     + this.cLDate;
        link += "&rNo="        + this.rNo;
        link += "&rCate="      + this.rCate;
        link += "&rMName="     + this.rMName;
        link += "&rMTel="      + this.rMTel;
        link += "&rMEmail="    + this.rMEmail;
        link += "&rTitle="     + this.rTitle;
        link += "&rWorks="     + this.rWorks;
        link += "&rWDate="     + this.rWDate;
        link += "&rSDate="     + this.rSDate;
        link += "&rEDate="     + this.rEDate;
        link += "&rRegular="   + this.rRegular;
        link += "&rCFlag="     + this.rCFlag;
        link += "&rCDate="     + this.rCDate;
        link += "&rCrr="       + this.rCrr;
        link += "&rCrrMin="    + this.rCrrMin;
        link += "&rCrrMax="    + this.rCrrMax;
        link += "&rEdu="       + this.rEdu;
        link += "&rEType="     + this.rEType;
        link += "&rPType="     + this.rPType;
        link += "&rPMin="      + this.rPMin;
        link += "&rPMax="      + this.rPMax;
        link += "&rPBonus="    + this.rPBonus;
        link += "&rDType="     + this.rDType;
        link += "&rMeal="      + this.rMeal;
        link += "&rMil="       + this.rMil;
        link += "&rLicense="   + this.rLicense;
        link += "&rMajor="     + this.rMajor;
        link += "&rEtc="       + this.rEtc;
        link += "&rTeam="      + this.rTeam;
        link += "&rTeacher="   + this.rTeacher;
        link += "&rWSTime="    + this.rWSTime;
        link += "&rWETime="    + this.rWETime;
        return link;
    }

    // searchVO를 이용해 값을 받을 때 형변환용 메소드들 =================================
    // searchVO를 쓸 때 값 변환을 위한 메소드 ============================
    public char ToChar(String name)
    {
        if(name == null) { return 0; }
        else { return name.trim().charAt(0); }
    }
    public int ToInt(String name)
    {
        if(name == null) { return 0; }
        else { return Integer.parseInt(name); }
    }
    public Date ToDate(String name)
    {
        if(name == null) { return null; }
        else { return java.sql.Date.valueOf(name); }
    }
    public Time ToTime(String name)
    {
        if(name == null) { return null; }
        else { return java.sql.Time.valueOf(name); }
    }
    public boolean ToBoolean(String name)
    {
        if(name == null) { return false; }
        else { return Boolean.getBoolean(name); }
    }

    // 배열을 문자열로
    private static String convertStringArrayToString(String[] strArr, String delimiter)
    {
        if( strArr == null || strArr.length < 1 ) { return ""; }
        else
        {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr)
            sb.append(str).append(delimiter);
        return sb.substring(0, sb.length() - 1);
        }
    }

    public String getWhereSQL( String type )
    {
        if( type.equals("R") ) return getWhereRec();
        if( type.equals("C") ) return getWhereCom();
        return "";
    }

    public String getWhereRec()
    {
        String where = "";
        // 서치 필드 멤버에 값이 있을때,SQL구문의 where에 쓰일 구문을 만든다
        // where의 길이가 0이면 조건문을 0이 아니면 and를 붙인 후 조건문을 넣는다
        if( this.rNo        != null && !this.rNo.equals("")     ) { if( !where.equals("")) { where += " and ";} where += " recNo            =    " + "  " + this.rNo        + "   \n";}
        if( this.cNo        != null && !this.cNo.equals("")     ) { if( !where.equals("")) { where += " and ";} where += " comNo            =    " + "  " + this.cNo        + "   \n";}
        if( this.rCate      != null && !this.rCate.equals("")   ) { if( !where.equals("")) { where += " and ";} where += " recCategory      =    " + " '" + this.rCate      + "'  \n";}
        if( this.rMName     != null && !this.rMName.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " recMngName       like " + "'%" + this.rMName     + "%' \n";}
        if( this.rMTel      != null && !this.rMTel.equals("")   ) { if( !where.equals("")) { where += " and ";} where += " recMngTel        like " + "'%" + this.rMTel      + "%' \n";}
        if( this.rMEmail    != null && !this.rMEmail.equals("") ) { if( !where.equals("")) { where += " and ";} where += " recMngEmail      like " + "'%" + this.rMEmail    + "%' \n";}
        if( this.rTitle     != null && !this.rTitle.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " recTitle         like " + "'%" + this.rTitle     + "%' \n";}
        if( this.rWorks     != null && !this.rWorks.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " recWorks         like " + "'%" + this.rWorks     + "%' \n";}
        if( this.rRegular   != null && !this.rRegular.equals("")) { if( !where.equals("")) { where += " and ";} where += " recRegular       =    " + "  " + this.rRegular   + "   \n";}
        if( this.rCFlag     != null && !this.rCFlag.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " recCloseFlag     =    " + "  " + this.rCFlag     + "   \n";}
        if( this.rCrr       != null && !this.rCrr.equals("")    ) { if( !where.equals("")) { where += " and ";} where += " recCareer        =    " + "  " + this.rCrr       + "   \n";}
        if( this.rEdu       != null && !this.rEdu.equals("")    ) { if( !where.equals("")) { where += " and ";} where += " recEdu           like " + "'%" + this.rEdu       + "%' \n";}
        if( this.rEType     != null && !this.rEType.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " recEmployType    like " + "'%" + this.rEType     + "%' \n";}
        if( this.rPType     != null && !this.rPType.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " recPayType       like " + "'%" + this.rPType     + "%' \n";}
        if( this.rPMin      != null && !this.rPMin.equals("")   ) { if( !where.equals("")) { where += " and ";} where += " recPayMin        >=    " + "  " + this.rPMin      + "   \n";}
        if( this.rPMax      != null && !this.rPMax.equals("")   ) { if( !where.equals("")) { where += " and ";} where += " recPayMax        >=    " + "  " + this.rPMax      + "   \n";}
        if( this.rPBonus    != null && !this.rPBonus.equals("") ) { if( !where.equals("")) { where += " and ";} where += " recPayBonus      >=    " + "  " + this.rPBonus    + "   \n";}
        if( this.rDType     != null && !this.rDType.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " recDayType       =    " + "  " + this.rDType     + "   \n";}
        if( this.rMil       != null && !this.rMil.equals("")    ) { if( !where.equals("")) { where += " and ";} where += " recMil           =    " + "  " + this.rMil       + "   \n";}
        if( this.rLicense   != null && !this.rLicense.equals("")) { if( !where.equals("")) { where += " and ";} where += " recLicense       like " + "'%" + this.rLicense   + "%' \n";}
        if( this.rMajor     != null && !this.rMajor.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " recMajor         like " + "'%" + this.rMajor     + "%' \n";}
        if( this.rEtc       != null && !this.rEtc.equals("")    ) { if( !where.equals("")) { where += " and ";} where += " recETC           like " + "'%" + this.rEtc       + "%' \n";}

        if( this.rTeam      != null && !this.rTeam.equals("")   )
        {
            if( !where.equals(""))
            {
                    where += " and ";
            }
            where += " ( recTeam = " + this.rTeam + " \n";
        }

        if( this.rTeacher   != null && !this.rTeacher.equals(""))
        {
            if( !where.equals(""))
            {
                // 키 밸류가 없을때
                if(this.key == null || this.value == null )
                {
                    where += " and ";
                }else if(this.key.equals("search") && this.value.equals("or"))
                {
                    // 키 밸류가 있고, search / or 를 지정했을때
                    where += " or ";
                }else
                {
                    // 키 밸류가 있고 다른 값일때
                    where += " and ";
                }
            }
            where += " recTeacher = " + this.rTeacher + " ) \n";
        }
//      if( this.rWDate     != null && !this.rWDate.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " recWriteDate     =    " + "'%" + this.rWDate     + "%' \n";}
//      if( this.rSDate     != null && !this.rSDate.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " recStartDate     =    " + "'%" + this.rSDate     + "%' \n";}
        if( this.rEDate     != null && !this.rEDate.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " recEndDate       >    " + "'%" + this.rEDate     + "%' \n";}
//      if( this.rCDate     != null && !this.rCDate.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " recCloseDate     =    " + "'%" + this.rCDate     + "%' \n";}
//      if( this.rCrrMin    != null && !this.rCrrMin.equals("") ) { if( !where.equals("")) { where += " and ";} where += " recCareerMin     like " + "'%" + this.rCrrMin    + "%' \n";}
//      if( this.rCrrMax    != null && !this.rCrrMax.equals("") ) { if( !where.equals("")) { where += " and ";} where += " recCareerMax     like " + "'%" + this.rCrrMax    + "%' \n";}
//      if( this.rMeal      != null && !this.rMeal.equals("")   ) { if( !where.equals("")) { where += " and ";} where += " recMeal          like " + "'%" + this.rMeal      + "%' \n";}
//      if( this.rWSTime    != null && !this.rWSTime.equals("") ) { if( !where.equals("")) { where += " and ";} where += " recWorkStartTime like " + "'%" + this.rWSTime    + "%' \n";}
//      if( this.rWETime    != null && !this.rWETime.equals("") ) { if( !where.equals("")) { where += " and ";} where += " recWorkEndTime   like " + "'%" + this.rWETime    + "%' \n";}
        
        // 업체 정보 검색
        if( this.cNo    != null && !this.cNo.equals("")     ) { if( !where.equals("")) { where += " and ";} where += " comNo    =    " + "  " + this.cNo    + "   \n";}
        if( this.cName  != null && !this.cName.equals("")   ) { if( !where.equals("")) { where += " and ";} where += " comName  like " + "'%" + this.cName  + "%' \n";}
        if( this.cAddr  != null && !this.cAddr.equals("")   ) { if( !where.equals("")) { where += " and ";} where += " comAddr  like " + "'%" + this.cAddr  + "%' \n";}
        
        System.out.println("getWhereRec() : \n" + where);
        return where;
    }

    public String getWhereCom()
    {
        String where ="";
        if( this.cNo    != null && !this.cNo.equals("")     ) { if( !where.equals("")) { where += " and ";} where += " comNo    like " + "'%" + this.cNo        + "%' \n";}
        if( this.cName  != null && !this.cName.equals("")   ) { if( !where.equals("")) { where += " and ";} where += " comName  like " + "'%" + this.cName  + "%' \n";}
        if( this.cAddr  != null && !this.cAddr.equals("")   ) { if( !where.equals("")) { where += " and ";} where += " comAddr  like " + "'%" + this.cAddr  + "%' \n";}
//      if( this.cID    != null && !this.cID.equals("")     ) { if( !where.equals("")) { where += " and ";} where += " comID    like " + "'%" + this.cID        + "%' \n";}
//      if( this.cWeb   != null && !this.cWeb.equals("")    ) { if( !where.equals("")) { where += " and ";} where += " comWeb   like " + "'%" + this.cWeb   + "%' \n";}
//      if( this.cWDate != null && !this.cWDate.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " comWDate like " + "'%" + this.cWDate     + "%' \n";}
//      if( this.cLDate != null && !this.cLDate.equals("")  ) { if( !where.equals("")) { where += " and ";} where += " comLDate like " + "'%" + this.cLDate     + "%' \n";}
        System.out.println("getWhereCom() : \n" + where);
        return where;
    }

    public void printInfo()
    {
        System.out.println("========================================");
        System.out.println("type       : " + type       );          // 검색할 종류 C : 업체 / R : 알선
        System.out.println("key        : " + key        );          // 검색할 키
        System.out.println("value      : " + value      );          // 검색할 키의 값
        System.out.println("sortCol    : " + sortCol    );          // 정렬 컬럼
        System.out.println("sortOrder  : " + sortOrder  );          // 오름/내림차순
        System.out.println("curPage    : " + curPage    );          // 현재 페이지
        System.out.println("listCount  : " + listCount  );          // 목록에 표시할 글 개수
        System.out.println("========================================");
        System.out.println("cNo        : " + cNo        );          //company number                구인 업체 등록 일련번호
        System.out.println("cName      : " + cName      );          //company Name                  구인 업체 명칭
        System.out.println("cID        : " + cID        );          //company ID number             업체 사업자번호
        System.out.println("cAddr      : " + cAddr      );          //company address               업체 주소
        System.out.println("cWeb       : " + cWeb       );          //company web site URL          업체 사이트
        System.out.println("cWDate     : " + cWDate     );          //company write date            업체 정보 등록 일자
        System.out.println("cLDate     : " + cLDate     );          //company last update date      업체 정보 수정 일자
        System.out.println("========================================");
        System.out.println("rNo        : " +  rNo       );          //  recruit Number              알선 정보 등록 일련 번호
        System.out.println("rCate      : " + rCate      );          //  recruit Category            알선 정보 구분
        System.out.println("rMName     : " + rMName     );          //  recruit Manager Name        알선 정보 담당자 성명
        System.out.println("rMTel      : " + rMTel      );          //  recruit Manager Telephone   알선 정보 담당자 전화번호
        System.out.println("rMEmail    : " + rMEmail    );          //  recruit Manager Email       알선 정보 담당자 이메일
        System.out.println("rTitle     : " + rTitle     );          //  recruit Title               알선 정보 채용 공고명
        System.out.println("rWorks     : " + rWorks     );          //  recruit Works               알선 정보 채용 담당업무
        System.out.println("rWDate     : " + rWDate     );          //  recruit Write Date          알선 정보 등록 일자
        System.out.println("rSDate     : " + rSDate     );          //  recruit Start Date          채용 시작 일자
        System.out.println("rEDate     : " + rEDate     );          //  recruit End Date            채용 마감 일자
        System.out.println("rRegular   : " + rRegular   );          //  recruit Regular             상시 채용 여부
        System.out.println("rCFlag     : " + rCFlag     );          //  recruit Close Flag          알선 정보 마감 여부
        System.out.println("rCDate     : " + rCDate     );          //  recruit Close Date          알선 정보 마감 처리 일자
        System.out.println("rCrr       : " + rCrr       );          //  recruit Career              지원 자격 경력 조건
        System.out.println("rCrrMin    : " + rCrrMin    );          //  recruit Career Min          지원 자격의 최소 경력
        System.out.println("rCrrMax    : " + rCrrMax    );          //  recruit Career Max          지원 자격의 최대 경력
        System.out.println("rEdu       : " + rEdu       );          //  recruit Education           지원 자격의 학력 조건
        System.out.println("rEType     : " + rEType     );          //  recruit Employ Type         근무 조건의 고용 형태
        System.out.println("rPType     : " + rPType     );          //  recruit Pay Type            근무 조건의 급여 형태
        System.out.println("rPMin      : " + rPMin      );          //  recruit Pay Min             급여의 최저 금액
        System.out.println("rPMax      : " + rPMax      );          //  recruit Pay Max             급여의 최대 금액
        System.out.println("rPBonus    : " + rPBonus    );          //  recruit Pay Bonus           근무 조건의 상여금 금액
        System.out.println("rDType     : " + rDType     );          //  recruit Day Type            근무 조건의 근무 형태
        System.out.println("rMeal      : " + rMeal      );          //  recruit Meal                근무 조건의 식사(비) 제공
        System.out.println("rMil       : " + rMil       );          //  recruit Military            지원 자격의 병역 형태
        System.out.println("rLicense   : " + rLicense   );          //  recruit License             지원 자격의 요구 자격증
        System.out.println("rMajor     : " + rMajor     );          //  recruit Major               지원 자격의 요구 전공
        System.out.println("rEtc       : " + rEtc       );          //  recruit Etc                 지원 자격의 기타 우대 사항
        System.out.println("rTeam      : " + rTeam      );          //  recruit Team Recommend      알선 정보의 지원팀 추천 여부
        System.out.println("rTeacher   : " + rTeacher   );          //  recruit Teacher Recommend   알선 정보의 강사 추천 여부
        System.out.println("rWSTime    : " + rWSTime    );          //  recruit Work Start Time     근무 조건의 근무 시작 시간
        System.out.println("rWETime    : " + rWETime    );          //  recruit Work End Time       근무 조건의 근무 마감 시간
        System.out.println("========================================");
    }
}