package ynu.edu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServiceApplication18000 {
    public static void main(String[] args) {
        SpringApplication.run(EurekaServiceApplication18000.class, args);
    }
}
