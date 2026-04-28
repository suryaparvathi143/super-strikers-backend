package com.superstrikers.repository;

import com.superstrikers.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MatchRepository extends JpaRepository<Match, Long> {
    List<Match> findByTournamentIdOrderByMatchDateAscMatchTimeAsc(Long tournamentId);
    List<Match> findByTournamentIdAndStatus(Long tournamentId, Match.MatchStatus status);
}
