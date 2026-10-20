package com.vito.akunkeuangan.kernel.security;

import com.vito.akunkeuangan.common.util.execption.AkunSecurityException;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.server.util.i18n.ErrorMessages;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Aspect
@Component
@Order(2100)
public class FunctionsAllowedAspect {

    @Around("@annotation(com.vito.akunkeuangan.kernel.security.FunctionsAllowed) || "
            + "@within(com.vito.akunkeuangan.kernel.security.FunctionsAllowed)")
    public Object checkFunctionAccessLevel(ProceedingJoinPoint pjp) throws Throwable {
        FunctionsAllowed anot = findFunctionsAllowed(pjp);

        if (ExecutingContext.get().isRunningAsSystem()) {
            return pjp.proceed();
        }

        for (FunctionAllowed fanot : anot.value()) {
            if (ExecutingContext.get().runningAs().hasAccess(fanot.name(), fanot.minimumAccessLevel())) {
                return pjp.proceed();
            }
        }

//        throw new AkunSecurityException(ErrorMessages.msg(
//                "functionaccesslevelinterceptor.insufficient.accesslevel",
//                new Object[]{ Stream.of(anot.value())
//                        .map(FunctionAllowed::name)
//                        .collect(Collectors.joining(",")) }));
        throw new AkunSecurityException(ErrorMessages.msg(
                "functionaccesslevelinterceptor.insufficient.accesslevel",
                new Object[]{ Stream.of(anot.value())
                        .map(FunctionAllowed::name)
                        .collect(Collectors.joining(",")) }));
    }

    private FunctionsAllowed findFunctionsAllowed(ProceedingJoinPoint pjp) {
        MethodSignature sig = (MethodSignature) pjp.getSignature();
        Method method = sig.getMethod();

        // Method dulu, lalu class (sama seperti AnnotationUtil.mandatoryMethodOrClassAnnotation)
        FunctionsAllowed anot = AnnotatedElementUtils.findMergedAnnotation(method, FunctionsAllowed.class);
        if (anot == null) {
            anot = AnnotatedElementUtils.findMergedAnnotation(method.getDeclaringClass(), FunctionsAllowed.class);
        }
        if (anot == null) {
            throw new IllegalStateException("@FunctionsAllowed tidak ditemukan pada " + method);
        }
        return anot;
    }
}
