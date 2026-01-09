package root.shadingv4;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages = {"root.shadingv4.mapper"})
public class ShadingV4Application {

    public static void main(String[] args) {
        SpringApplication.run(ShadingV4Application.class, args);
    }

}
