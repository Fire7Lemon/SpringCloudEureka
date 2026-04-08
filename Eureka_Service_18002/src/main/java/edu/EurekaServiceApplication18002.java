package edu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServiceApplication18002 {
    public static void main(String[] args) {
        SpringApplication.run(EurekaServiceApplication18002.class, args);
    }
}
