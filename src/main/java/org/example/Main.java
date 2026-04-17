package org.example;

import org.example.annotations.Controller;
import org.example.annotations.Get;
import org.reflections.Reflections;

import java.lang.reflect.Method;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Reflections reflections = new Reflections("org.example.controllers"); // load files in dir
        Set<Class<?>> controllerClasses = reflections.getTypesAnnotatedWith(Controller.class); // get all classes with controller annotation
        // loop controller classes
        for (Class<?> clazz : controllerClasses) {
            try {
                Object instance = clazz.getDeclaredConstructor().newInstance(); // init controller instance
                // loop all methods of controller class
                for (Method method : clazz.getDeclaredMethods()) {
                    // check if method with get annotation
                    if (method.isAnnotationPresent(Get.class)) {
                        Get getAnnotation = method.getAnnotation(Get.class); // get annotation of method
                        System.out.println("  [GET] " + getAnnotation.value() + " -> " + method.getName()); // log annotation value and method name
                        method.invoke(instance); // execute method with instance
                    }
                }
            } catch (Exception e) {
                // error when init controller instance failed
                System.err.println("Error handling class " + clazz.getName() + ": " + e.getMessage());
                e.printStackTrace(); // show detail errors
            }
        }
    }
}