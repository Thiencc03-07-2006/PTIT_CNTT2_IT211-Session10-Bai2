package com.session10_bai2;



import com.session10_bai2.entity.User;
import com.session10_bai2.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Session10Bai2Application {

    public static void main(String[] args) {
        SpringApplication.run(Session10Bai2Application.class, args);
    }

    // Tu dong them user mau khi khoi dong
    @Bean
    CommandLineRunner initData(UserRepository userRepository) {
        return args -> {
            userRepository.save(new User("nguyen_van_a", "a@gmail.com"));
            userRepository.save(new User("tran_thi_b", "b@gmail.com"));
            System.out.println("Da them 2 user mau vao DB");
        };
    }
}
