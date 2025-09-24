package com.example.ac1pt2;

import com.example.ac1pt2.model.Diretor;
import com.example.ac1pt2.model.Filme;
import com.example.ac1pt2.repository.DiretorRepository;
import com.example.ac1pt2.repository.FilmeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;

@SpringBootApplication
public class Ac1pt2Application {

    public static void main(String[] args) {
        SpringApplication.run(Ac1pt2Application.class, args);
    }

    @Bean
    CommandLineRunner init(FilmeRepository filmeRepo, DiretorRepository diretorRepo) {
        return args -> {
            // Criando diretores
            Diretor spielberg = new Diretor(null, "Steven Spielberg", new ArrayList<>());
            Diretor nolan = new Diretor(null, "Christopher Nolan", new ArrayList<>());

            diretorRepo.save(spielberg);
            diretorRepo.save(nolan);

            // Criando filmes
            Filme f1 = new Filme(null, "Velozes e furiosos 11", 127, spielberg);
            Filme f2 = new Filme(null, "Inuyasha ", 115, spielberg);
            Filme f3 = new Filme(null, "Gladiador", 148, nolan);

            // Relacionando nos dois lados
            spielberg.getFilmes().add(f1);
            spielberg.getFilmes().add(f2);
            nolan.getFilmes().add(f3);

            filmeRepo.save(f1);
            filmeRepo.save(f2);
            filmeRepo.save(f3);

            // Testes dos métodos
            System.out.println("\n--- Filmes com duração > 120 ---");
            filmeRepo.findByDuracaoGreaterThan(120).forEach(System.out::println);

            System.out.println("\n--- Filmes com duração <= 120 ---");
            filmeRepo.findByDuracaoLessThanEqual(120).forEach(System.out::println);

            System.out.println("\n--- Filmes cujo título começa com 'V' ---");
            filmeRepo.findByTituloStartingWith("J").forEach(System.out::println);

            System.out.println("\n--- Diretores cujo nome começa com 'C' ---");
            diretorRepo.findByNomeStartingWith("C").forEach(System.out::println);

            System.out.println("\n--- Diretor com filmes (Nolan) ---");
            Diretor d = diretorRepo.findDiretorComFilmesById(nolan.getId());
            System.out.println("Diretor: " + d.getNome());
            d.getFilmes().forEach(f -> System.out.println(" - " + f.getTitulo()));
        };
    }
}
