package com.alibou.example;

import org.springframework.stereotype.Component;

@Component
public class MyFirstClass {
    public String sayHello(){
        return "Hello from the MyFirst Class";
    }
}
// due to component springboot will consider this thing as a bean
