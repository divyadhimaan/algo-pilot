package com.algopilot.config;

import com.algopilot.model.Problem;
import com.algopilot.repository.ProblemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProblemRepository repo;

    @Override
    public void run(String... args) {

        if (repo.count() == 0) {

            Problem p1 = new Problem();
            p1.setTitle("Two Sum");
            p1.setDescription("Find two numbers that add up to target");
            p1.setDifficulty("EASY");
            p1.setTags("array,hashmap");

            repo.save(p1);
        }
    }
}
