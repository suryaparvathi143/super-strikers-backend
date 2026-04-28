package com.superstrikers.repository;

import com.superstrikers.entity.MatchVote;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MatchVoteRepository extends JpaRepository<MatchVote, Long> {
    List<MatchVote> findByMatchId(Long matchId);
    List<MatchVote> findByMatchIdAndAvailableTrue(Long matchId);
    Optional<MatchVote> findByMatchIdAndUserId(Long matchId, Long userId);
    boolean existsByMatchIdAndUserId(Long matchId, Long userId);
}
