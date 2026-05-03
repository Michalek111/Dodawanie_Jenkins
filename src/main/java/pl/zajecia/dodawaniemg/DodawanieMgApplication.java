package pl.zajecia.dodawaniemg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DodawanieMgApplication {

    public static void main(String[] args) {
        SpringApplication.run(DodawanieMgApplication.class, args);
    }

    public int dodawanie (int a,int b)
    {
        return a*b;
    }
}
