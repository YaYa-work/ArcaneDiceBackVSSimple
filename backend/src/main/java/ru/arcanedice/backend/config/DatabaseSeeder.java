package ru.arcanedice.backend.config;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.core.type.TypeReference;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import ru.arcanedice.backend.entity.DirectoryEntry;
import ru.arcanedice.backend.repository.DirectoryRepository;

import java.io.InputStream;
import java.util.List;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final DirectoryRepository repository;

    public DatabaseSeeder(DirectoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() == 0) {
            System.out.println("База пуста. Начинаю загрузку из clean_srd_data.json...");
            ObjectMapper mapper = new ObjectMapper();
            InputStream inputStream = new ClassPathResource("clean_srd_data.json").getInputStream();
            List<DirectoryEntry> entries = mapper.readValue(inputStream, new TypeReference<List<DirectoryEntry>>() {});
            repository.saveAll(entries);
            System.out.println("БАЗА ЗАПОЛНЕНА! Загружено записей: " + entries.size());
        } else {
            System.out.println("База уже содержит данные (" + repository.count() + " записей).");
        }
    }
}