# Java Annotation Example

A small example of custom annotations and reflection in Java. It mimics, in a few lines, how web frameworks such as Spring discover controllers and route handlers.

## How it works

1. `@Controller` marks a class and `@Get("/path")` marks a method. Both use `RetentionPolicy.RUNTIME`, so they can be read while the program runs.
2. `Main` scans the `org.example.controllers` package with the [Reflections](https://github.com/ronmamo/reflections) library and finds every class annotated with `@Controller`.
3. For each class it creates an instance, looks for methods annotated with `@Get`, prints the route and invokes the method.

```java
@Controller
public class HelloController {
    @Get("/hello")
    public void sayHello() {
        System.out.println("Hello!");
    }
}
```

Methods without `@Get`, such as `internal()`, are ignored.

This is not an HTTP server. The path is only printed.

## Run it

Requires JDK 21.

```bash
./gradlew run
```

Output (the order of the routes may differ):

```text
  [GET] /hello -> sayHello
Hello!
  [GET] /hi -> sayHi
Hi!
```

## Project structure

```text
src/main/java/org/example/
├── Main.java                  # scans, then invokes the annotated methods
├── annotations/
│   ├── Controller.java        # class-level marker
│   └── Get.java               # method-level route
└── controllers/
    └── HelloController.java   # sample controller
```

## Things to try

- Add a `@Post` annotation and handle it in `Main`.
- Add a second controller and check that it is discovered without changing `Main`.
- Remove `@Retention` from `@Get` and see what happens.
