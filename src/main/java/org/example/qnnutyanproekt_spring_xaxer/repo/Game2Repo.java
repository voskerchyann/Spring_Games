package org.example.qnnutyanproekt_spring_xaxer.repo;

import org.example.qnnutyanproekt_spring_xaxer.models.Game2;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Game2Repo extends JpaRepository<Game2,Long> {
    List<Game2> findByLogin(String login);
}
