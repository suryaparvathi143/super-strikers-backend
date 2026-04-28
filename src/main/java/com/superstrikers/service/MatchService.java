package com.superstrikers.service;

import com.superstrikers.dto.MatchDto;
import com.superstrikers.dto.UserDto;
import com.superstrikers.entity.*;
import com.superstrikers.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepository matchRepository;
    private final TournamentRepository tournamentRepository;
    private final MatchVoteRepository voteRepository;
    private final MatchSelectionRepository selectionRepository;
    private final UserRepository userRepository;

    public List<MatchDto> getByTournament(Long tournamentId) {
        return matchRepository.findByTournamentIdOrderByMatchDateAscMatchTimeAsc(tournamentId)
                .stream().map(MatchDto::from).collect(Collectors.toList());
    }

    public MatchDto getById(Long id) {
        return MatchDto.from(matchRepository.findById(id).orElseThrow());
    }

    public MatchDto create(Long tournamentId, MatchDto dto) {
        Tournament tournament = tournamentRepository.findById(tournamentId).orElseThrow();
        Match match = Match.builder()
                .tournament(tournament)
                .matchNumber(dto.getMatchNumber())
                .opponentTeam(dto.getOpponentTeam())
                .venue(dto.getVenue())
                .matchDate(dto.getMatchDate())
                .matchTime(dto.getMatchTime())
                .matchType(dto.getMatchType())
                .votingDeadline(dto.getVotingDeadline())
                .notes(dto.getNotes())
                .build();
        return MatchDto.from(matchRepository.save(match));
    }

    public MatchDto update(Long id, MatchDto dto) {
        Match match = matchRepository.findById(id).orElseThrow();
        if (dto.getOpponentTeam() != null) match.setOpponentTeam(dto.getOpponentTeam());
        if (dto.getVenue() != null) match.setVenue(dto.getVenue());
        if (dto.getMatchDate() != null) match.setMatchDate(dto.getMatchDate());
        if (dto.getMatchTime() != null) match.setMatchTime(dto.getMatchTime());
        if (dto.getStatus() != null) match.setStatus(Match.MatchStatus.valueOf(dto.getStatus()));
        if (dto.getMatchType() != null) match.setMatchType(dto.getMatchType());
        if (dto.getVotingDeadline() != null) match.setVotingDeadline(dto.getVotingDeadline());
        if (dto.getNotes() != null) match.setNotes(dto.getNotes());
        if (dto.getResult() != null) match.setResult(dto.getResult());
        if (dto.getMatchNumber() != null) match.setMatchNumber(dto.getMatchNumber());
        return MatchDto.from(matchRepository.save(match));
    }

    public void delete(Long id) {
        matchRepository.deleteById(id);
    }

    @Transactional
    public void vote(Long matchId, String userEmail, boolean available, String comment) {
        User user = userRepository.findByEmail(userEmail).orElseThrow();
        Optional<MatchVote> existing = voteRepository.findByMatchIdAndUserId(matchId, user.getId());
        if (existing.isPresent()) {
            MatchVote vote = existing.get();
            vote.setAvailable(available);
            vote.setComment(comment);
            voteRepository.save(vote);
        } else {
            Match match = matchRepository.findById(matchId).orElseThrow();
            voteRepository.save(MatchVote.builder()
                    .match(match).user(user).available(available).comment(comment).build());
        }
    }

    public List<UserDto> getVoters(Long matchId) {
        return voteRepository.findByMatchIdAndAvailableTrue(matchId)
                .stream().map(v -> UserDto.from(v.getUser())).collect(Collectors.toList());
    }

    public List<UserDto> getAllVotes(Long matchId) {
        return voteRepository.findByMatchId(matchId)
                .stream().map(v -> {
                    UserDto dto = UserDto.from(v.getUser());
                    return dto;
                }).collect(Collectors.toList());
    }

    @Transactional
    public void selectPlayers(Long matchId, List<Long> userIds, String adminEmail) {
        User admin = userRepository.findByEmail(adminEmail).orElseThrow();
        Match match = matchRepository.findById(matchId).orElseThrow();
        selectionRepository.deleteByMatchId(matchId);
        for (Long userId : userIds) {
            User player = userRepository.findById(userId).orElseThrow();
            selectionRepository.save(MatchSelection.builder()
                    .match(match).user(player).selectedBy(admin).build());
        }
    }

    public List<UserDto> getSelectedPlayers(Long matchId) {
        return selectionRepository.findByMatchId(matchId)
                .stream().map(s -> UserDto.from(s.getUser())).collect(Collectors.toList());
    }

    public Map<String, Object> getMatchDetails(Long matchId, String userEmail) {
        Match match = matchRepository.findById(matchId).orElseThrow();
        MatchDto matchDto = MatchDto.from(match);
        if (userEmail != null) {
            User user = userRepository.findByEmail(userEmail).orElseThrow();
            matchDto.setUserVoted(voteRepository.existsByMatchIdAndUserId(matchId, user.getId()));
            matchDto.setUserSelected(selectionRepository.existsByMatchIdAndUserId(matchId, user.getId()));
        }
        List<UserDto> selected = getSelectedPlayers(matchId);
        Map<String, Object> result = new HashMap<>();
        result.put("match", matchDto);
        result.put("selectedPlayers", selected);
        return result;
    }
}
