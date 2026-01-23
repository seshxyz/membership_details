package com.thiscompany.membership_details.utils_test_helper;

import com.thiscompany.membership_details.utils.Utils;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

public class Helper {

	public static void mockServiceToken(){
		MockHttpServletRequest mockTokenHeaderRequestHolder = new MockHttpServletRequest();
		mockTokenHeaderRequestHolder.setAttribute(Utils.Const.TOKEN_HEADER, "token token");
		RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(mockTokenHeaderRequestHolder));
	}

}
