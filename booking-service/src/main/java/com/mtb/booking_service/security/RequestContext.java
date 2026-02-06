package com.mtb.booking_service.security;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RequestContext {

    private Long userId;
    private String email;
    private String role;

    private static final ThreadLocal<RequestContext> CONTEXT =
            new ThreadLocal<>();

    public static void set(RequestContext context) {
        CONTEXT.set(context);
    }

    public static RequestContext get() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove();
    }
}
