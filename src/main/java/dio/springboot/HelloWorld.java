package dio.springboot;

import org.springframework.stereotype.Component;

@Component
public class HelloWorld {
    private String message = "Hello World!";

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
