package com.vito.akunkeuangan.kernel.validation;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

import com.vito.akunkeuangan.common.util.execption.AkunRestValidationException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ValidateParameterAspect {

    private final ApplicationContext applicationContext;

    public ValidateParameterAspect(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @Around("execution(public * com.vito..*(..)) && args(..)")
    @SuppressWarnings("unchecked")
    public Object validateParameters(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        Object[] args = joinPoint.getArgs();

        for (int i = 0; i < parameterAnnotations.length; i++) {
            for (Annotation annotation : parameterAnnotations[i]) {
                if (!(annotation instanceof Validate)) {
                    continue;
                }
                Validate validate = (Validate) annotation;
                for (Class<? extends Validator<?>> validatorClass : validate.value()) {
                    Validator<Object> validator =
                            (Validator<Object>) applicationContext.getBean(validatorClass);

                    ValidationResult result = validator.validate(args[i]);
                    if (!result.isOk()) {
                        // Sesuaikan dengan exception yang dipakai interceptor lama
                        throw new AkunRestValidationException(
                                result.getErrorMessage().orElse(""));
                    }
                }
            }
        }

        return joinPoint.proceed();
    }
}
