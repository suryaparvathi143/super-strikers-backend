package com.superstrikers.service;

import com.superstrikers.dto.TournamentDto;
import com.superstrikers.entity.Tournament;
import com.superstrikers.repository.TournamentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TournamentService {

    private final TournamentRepository tournamentRepository;

    public List<TournamentDto> getAll() {
        return tournamentRepository.findAllByOrderByStartDateDesc()
                .stream().map(TournamentDto::from).collect(Collectors.toList());
    }

    public TournamentDto getById(Long id) {
        return TournamentDto.from(tournamentRepository.findById(id).orElseThrow());
    }

    public TournamentDto create(TournamentDto dto) {
        Tournament t = Tournament.builder()
                .name(dto.getName())
                .location(dto.getLocation())
                .description(dto.getDescription())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .organizer(dto.getOrganizer())
                .status(dto.getStatus() != null ?
                        Tournament.TournamentStatus.valueOf(dto.getStatus()) :
                        Tournament.TournamentStatus.UPCOMING)
                .build();
        return TournamentDto.from(tournamentRepository.save(t));
    }

    public TournamentDto update(Long id, TournamentDto dto) {
        Tournament t = tournamentRepository.findById(id).orElseThrow();
        if (dto.getName() != null) t.setName(dto.getName());
        if (dto.getLocation() != null) t.setLocation(dto.getLocation());
        if (dto.getDescription() != null) t.setDescription(dto.getDescription());
        if (dto.getStartDate() != null) t.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) t.setEndDate(dto.getEndDate());
        if (dto.getOrganizer() != null) t.setOrganizer(dto.getOrganizer());
        if (dto.getStatus() != null) t.setStatus(Tournament.TournamentStatus.valueOf(dto.getStatus()));
        return TournamentDto.from(tournamentRepository.save(t));
    }

    public void delete(Long id) {
        tournamentRepository.deleteById(id);
    }
}
