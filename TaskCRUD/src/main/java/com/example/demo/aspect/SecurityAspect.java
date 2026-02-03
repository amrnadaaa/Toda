package com.example.demo.aspect;

import com.example.demo.client.userClient;
import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.AuthResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class SecurityAspect {
    @Autowired
    private userClient userClient;

    @Autowired
    private HttpServletRequest request;

    @Around("@annotation(com.example.demo.annotation.SecuredTask) && args(.., token)")
    public Object validateAndProceed(ProceedingJoinPoint joinPoint, String token) throws Throwable {
        ApiResponse<AuthResponse> authCheck = userClient.checkToken(token);
        if (authCheck == null || authCheck.data() == null) {
            throw new RuntimeException("Unauthorized: Invalid token data");
        }

        Long verifiedUserId = authCheck.data().userId();
        request.setAttribute("verifiedUserId", verifiedUserId);
        // i use this ya deep for debugIng the code
        System.out.println("aspect verifiedUserId: " + verifiedUserId);
        return joinPoint.proceed();
    }
}
