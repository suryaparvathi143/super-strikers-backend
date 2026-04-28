package com.superstrikers.repository;

import com.superstrikers.entity.MatchSelection;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MatchSelectionRepository extends JpaRepository<MatchSelection, Long> {
    List<MatchSelection> findByMatchId(Long matchId);
    Optional<MatchSelection> findByMatchIdAndUserId(Long matchId, Long userId);
    boolean existsByMatchIdAndUserId(Long matchId, Long userId);
    void deleteByMatchIdAndUserId(Long matchId, Long userId);
    void deleteByMatchId(Long matchId);
}
