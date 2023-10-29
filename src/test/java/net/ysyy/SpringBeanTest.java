package net.ysyy;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author Yin
 * @since 2023/10/23 9:05 星期一
 */
public class SpringBeanTest {


    @Component("a")
    @Scope(scopeName = "prototype")
    static class A {
        @Resource
        B b;

        @Override
        public String toString() {
            return super.toString() + "{" + b + "}";
        }
    }

    @Component("b")
    @Scope(scopeName = "prototype")
    static class B {

    }

    @Test
    public void test() {
        AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext();
        applicationContext.register(A.class);
        applicationContext.register(B.class);
        applicationContext.refresh();

        System.out.println(applicationContext.getBean("a"));
        System.out.println(applicationContext.getBean("a"));
    }
}
