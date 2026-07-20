package ezen.vo;

import javax.servlet.http.HttpServletRequest;

import ezen.dto.recDTO;

public class slideVO {
    
    
    public String getSlideParam(int rNo, HttpServletRequest request) {
        
        recDTO dto = new recDTO();
        
        int NextRno = dto.getNextRno(rNo, request);
        
        
        String cate[]      = request.getParameterValues("cate");
        String recommend[] = request.getParameterValues("recommend");
        String param = "";
        param  = "no=" + NextRno + "&";
        if(cate!=null) {
            for(String fcate : cate)
            {
                param += "cate=" + fcate +"&"; 
            }
        }
        else {
            param += "cate=&"; 
        }
        if(recommend!=null) {
            int Count = 0;
            for(String frecommend : recommend)
            {
                Count++;
                if(recommend==null) frecommend = "";
                param += "recommend=" + frecommend; 
                if(Count!= recommend.length) param += "&";
            }
        }
        else {
            param += "recommend="; 
        }
        return param;
    }
}
