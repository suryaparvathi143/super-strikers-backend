package com.superstrikers.repository;

import com.superstrikers.entity.Tournament;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TournamentRepository extends JpaRepository<Tournament, Long> {
    List<Tournament> findAllByOrderByStartDateDesc();
    List<Tournament> findByStatus(Tournament.TournamentStatus status);
}
