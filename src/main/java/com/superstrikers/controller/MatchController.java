package com.superstrikers.controller;

import com.superstrikers.dto.MatchDto;
import com.superstrikers.dto.UserDto;
import com.superstrikers.service.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MatchController {

    private final MatchService matchService;

    @GetMapping("/tournaments/{tournamentId}/matches")
    public ResponseEntity<List<MatchDto>> getByTournament(@PathVariable Long tournamentId) {
        return ResponseEntity.ok(matchService.getByTournament(tournamentId));
    }

    @GetMapping("/matches/{id}")
    public ResponseEntity<Map<String, Object>> getMatch(@PathVariable Long id, Principal principal) {
        String email = principal != null ? principal.getName() : null;
        return ResponseEntity.ok(matchService.getMatchDetails(id, email));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/tournaments/{tournamentId}/matches")
    public ResponseEntity<MatchDto> create(@PathVariable Long tournamentId, @RequestBody MatchDto dto) {
        return ResponseEntity.ok(matchService.create(tournamentId, dto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/matches/{id}")
    public ResponseEntity<MatchDto> update(@PathVariable Long id, @RequestBody MatchDto dto) {
        return ResponseEntity.ok(matchService.update(id, dto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/matches/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        matchService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/matches/{matchId}/vote")
    public ResponseEntity<Void> vote(@PathVariable Long matchId,
                                     @RequestBody Map<String, Object> body,
                                     Principal principal) {
        boolean available = (Boolean) body.getOrDefault("available", true);
        String comment = (String) body.getOrDefault("comment", "");
        matchService.vote(matchId, principal.getName(), available, comment);
        return ResponseEntity.ok().build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/matches/{matchId}/votes")
    public ResponseEntity<List<UserDto>> getVotes(@PathVariable Long matchId) {
        return ResponseEntity.ok(matchService.getVoters(matchId));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/matches/{matchId}/selections")
    public ResponseEntity<Void> selectPlayers(@PathVariable Long matchId,
                                              @RequestBody Map<String, List<Long>> body,
                                              Principal principal) {
        matchService.selectPlayers(matchId, body.get("playerIds"), principal.getName());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/matches/{matchId}/selections")
    public ResponseEntity<List<UserDto>> getSelections(@PathVariable Long matchId) {
        return ResponseEntity.ok(matchService.getSelectedPlayers(matchId));
    }
}
