package com.beykent.kutuphane;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Kütüphane Yönetim Sistemi — Ana Uygulama Sınıfı
 *
 * @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
 */
@SpringBootApplication
public class KutuphaneYonetimApplication {

    public static void main(String[] args) {
        SpringApplication.run(KutuphaneYonetimApplication.class, args);
    }
}
