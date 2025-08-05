package dio.springboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MyApp implements CommandLineRunner {
    @Autowired
    private Calculadora calculadora;
    @Autowired
    private HelloWorld helloWorld;
    @Override
    public void run(String... args) throws Exception {
        System.out.println(calculadora.somar(2, 7));
        System.out.println(helloWorld.getMessage());
    }
}
