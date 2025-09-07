package com.devashish.dynamic.multitenant.security;

import java.lang.annotation.*;

/**
 * @author    devashish   
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@Documented
public @interface RequestAuthorization {
}
