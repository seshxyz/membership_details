package com.thiscompany.membership_details.camel.router;

import com.thiscompany.membership_details.camel.processor.ExternalApiErrorProcessor;
import com.thiscompany.membership_details.utils.CamelRouteDirects;
import com.thiscompany.membership_details.utils.Utils;
import lombok.RequiredArgsConstructor;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.processor.ThrottlerRejectedExecutionException;
import org.springframework.stereotype.Component;

import java.util.concurrent.RejectedExecutionException;

import static com.thiscompany.membership_details.utils.ExternalApiConst.Path;
import static com.thiscompany.membership_details.utils.ExternalApiConst.Url;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;


@Component
@RequiredArgsConstructor
public class ApplicationRouter extends RouteBuilder {

    private final ExternalApiErrorProcessor apiErrorProcessor;

    @Override
    public void configure() throws RejectedExecutionException {
        onException(ThrottlerRejectedExecutionException.class)
             .handled(false);
        callGetUserFullname();
        callIsUserMember();
    }

    private void callGetUserFullname() {
        from(CamelRouteDirects.GET_USER_DETAILS)
            .setHeader("Content-Type", constant(APPLICATION_JSON_VALUE))
            .setHeader(Utils.Const.AUTH_HEADER, simple("Bearer ${header.token}"))
            .removeHeader("token")
            .throttle(2)
            .totalRequestsMode()
            .timePeriodMillis(1000)
            .rejectExecution(true)
            .to(Url.VK_BASE_URL + Path.GET_USER_DETAILS_PATH)
            .process(apiErrorProcessor);
    }

    private void callIsUserMember() {
        from(CamelRouteDirects.GET_IS_MEMBER)
            .setHeader("Content-Type", constant(APPLICATION_JSON_VALUE))
            .setHeader(Utils.Const.AUTH_HEADER, simple("Bearer ${header.token}"))
            .removeHeader("token")
            .throttle(2)
            .totalRequestsMode()
            .timePeriodMillis(1000)
            .rejectExecution(true)
            .to(Url.VK_BASE_URL + Path.GET_IS_MEMBER)
            .process(apiErrorProcessor);
    }

}
