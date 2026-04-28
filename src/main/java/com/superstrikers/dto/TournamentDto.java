package com.superstrikers.dto;

import com.superstrikers.entity.Tournament;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class TournamentDto {
    private Long id;
    @NotBlank
    private String name;
    private String location;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    private String organizer;
    private String bannerPath;
    private int matchCount;

    public static TournamentDto from(Tournament t) {
        TournamentDto dto = new TournamentDto();
        dto.setId(t.getId());
        dto.setName(t.getName());
        dto.setLocation(t.getLocation());
        dto.setDescription(t.getDescription());
        dto.setStartDate(t.getStartDate());
        dto.setEndDate(t.getEndDate());
        dto.setStatus(t.getStatus().name());
        dto.setOrganizer(t.getOrganizer());
        dto.setBannerPath(t.getBannerPath());
        dto.setMatchCount(t.getMatches() != null ? t.getMatches().size() : 0);
        return dto;
    }
}
