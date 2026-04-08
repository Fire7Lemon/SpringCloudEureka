package edu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServiceApplication18001 {
    public static void main(String[] args) {
        SpringApplication.run(EurekaServiceApplication18001.class, args);
    }
}
