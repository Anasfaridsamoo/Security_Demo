
package com.security.demo.Util;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PassGen implements CommandLineRunner {

    private final PasswordEncoder passwordEncoder;

    public PassGen(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        System.out.println(
                "Encoded password: " +
                        passwordEncoder.encode("abc123456")
        );
    }
}