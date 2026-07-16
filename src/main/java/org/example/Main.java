package org.example;

import java.io.File;
import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) {

        try {
            // Path where your external compiled .class files live
            File classDir = new File("D:/Study/Java Projects/spring/rate-limiting/target/classes/");
           // D:\Study\Java Projects\spring\rate-limiting\target\classes\

            // Initialize your custom class loader
            CustomClassLoader loader = new CustomClassLoader(classDir);

            // Load the target class dynamically
            Class<?> targetClass = loader.loadClass("com.demo.rate_limiting.service.LibraryService");

            // Confirm which loader managed this class
            System.out.println("Class loaded by: " + targetClass.getClassLoader());

            // Execute a method via reflection
            Object instance = targetClass.getDeclaredConstructor().newInstance();
            Method runMethod = targetClass.getMethod("testMethod");
            runMethod.invoke(instance);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}