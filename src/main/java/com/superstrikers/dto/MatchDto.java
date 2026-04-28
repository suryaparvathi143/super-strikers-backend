package com.superstrikers.dto;

import com.superstrikers.entity.Match;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class MatchDto {
    private Long id;
    private Long tournamentId;
    private String tournamentName;
    private Integer matchNumber;
    @NotBlank
    private String opponentTeam;
    @NotBlank
    private String venue;
    @NotNull
    private LocalDate matchDate;
    private LocalTime matchTime;
    private String status;
    private String matchType;
    private LocalDateTime votingDeadline;
    private String notes;
    private String result;
    private int voteCount;
    private int selectedCount;
    private Boolean userVoted;
    private Boolean userSelected;

    public static MatchDto from(Match m) {
        MatchDto dto = new MatchDto();
        dto.setId(m.getId());
        dto.setTournamentId(m.getTournament().getId());
        dto.setTournamentName(m.getTournament().getName());
        dto.setMatchNumber(m.getMatchNumber());
        dto.setOpponentTeam(m.getOpponentTeam());
        dto.setVenue(m.getVenue());
        dto.setMatchDate(m.getMatchDate());
        dto.setMatchTime(m.getMatchTime());
        dto.setStatus(m.getStatus().name());
        dto.setMatchType(m.getMatchType());
        dto.setVotingDeadline(m.getVotingDeadline());
        dto.setNotes(m.getNotes());
        dto.setResult(m.getResult());
        dto.setVoteCount(m.getVotes() != null ? (int) m.getVotes().stream().filter(v -> v.isAvailable()).count() : 0);
        dto.setSelectedCount(m.getSelections() != null ? m.getSelections().size() : 0);
        return dto;
    }
}
