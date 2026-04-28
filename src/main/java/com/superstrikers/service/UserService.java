package com.superstrikers.service;

import com.superstrikers.config.FileUploadConfig;
import com.superstrikers.dto.UserDto;
import com.superstrikers.entity.User;
import com.superstrikers.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final FileUploadConfig fileUploadConfig;

    public UserDto getByEmail(String email) {
        return UserDto.from(userRepository.findByEmail(email).orElseThrow());
    }

    public UserDto getById(Long id) {
        return UserDto.from(userRepository.findById(id).orElseThrow());
    }

    public List<UserDto> getAllPlayers() {
        return userRepository.findByActiveTrue().stream().map(UserDto::from).collect(Collectors.toList());
    }

    public UserDto updateProfile(String email, UserDto dto) {
        User user = userRepository.findByEmail(email).orElseThrow();
        if (dto.getName() != null) user.setName(dto.getName());
        if (dto.getPhone() != null) user.setPhone(dto.getPhone());
        if (dto.getBio() != null) user.setBio(dto.getBio());
        if (dto.getJerseyNumber() != null) user.setJerseyNumber(dto.getJerseyNumber());
        if (dto.getCricketRole() != null) {
            user.setCricketRole(User.CricketRole.valueOf(dto.getCricketRole()));
        }
        return UserDto.from(userRepository.save(user));
    }

    public String uploadPhoto(String email, MultipartFile file) throws IOException {
        String ext = getExtension(file.getOriginalFilename());
        String filename = "player_" + UUID.randomUUID() + "." + ext;
        String dir = fileUploadConfig.getUploadDir();
        new File(dir).mkdirs();
        file.transferTo(new File(dir + File.separator + filename));
        User user = userRepository.findByEmail(email).orElseThrow();
        user.setPhotoPath(filename);
        userRepository.save(user);
        return filename;
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setActive(false);
        userRepository.save(user);
    }

    private String getExtension(String filename) {
        if (filename == null) return "jpg";
        int dot = filename.lastIndexOf('.');
        return dot >= 0 ? filename.substring(dot + 1).toLowerCase() : "jpg";
    }
}
