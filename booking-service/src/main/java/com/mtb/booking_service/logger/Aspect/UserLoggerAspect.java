package com.mtb.booking_service.logger.Aspect;

import com.mtb.booking_service.logger.Client.LoggerClient;
import com.mtb.booking_service.logger.Dto.LogEvent;
import com.mtb.booking_service.security.RequestContext;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class UserLoggerAspect {

    private final LoggerClient loggerClient;

    @Around("execution(* com.mtb.booking_service.controller..*(..))")
    public Object logUserApis(ProceedingJoinPoint joinPoint) throws Throwable {

        Object response = null;
        Exception exception = null;

        try {
            response = joinPoint.proceed();
            return response;

        } catch (Exception ex) {
            exception = ex;
            throw ex;

        } finally {

            RequestContext ctx = RequestContext.get();

            LogEvent event = LogEvent.builder()
                    .serviceName("booking-service")
                    .level(exception == null ? "INFO" : "ERROR")
                    .action(joinPoint.getSignature().getName())
                    .message(exception == null
                            ? "User API executed successfully"
                            : "User API failed")

                    .userId(ctx != null ? ctx.getUserId() : null)
                    .email(ctx != null ? ctx.getEmail() : null)
                    .role(ctx != null ? ctx.getRole() : null)

                    .method("HTTP")
                    .path(joinPoint.getSignature().toShortString())

                    .requestBody(joinPoint.getArgs())
                    .responseBody(response)
                    .exception(exception != null ? exception.getMessage() : null)
                    .timestamp(LocalDateTime.now())
                    .build();

            loggerClient.send(event);
        }
    }
}
