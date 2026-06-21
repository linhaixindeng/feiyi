package edu.ytu.houduan;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenPwd {
    public static void main(String[] args) {
        String hash = new BCryptPasswordEncoder().encode("123456");
        System.out.println(hash);
    }
}