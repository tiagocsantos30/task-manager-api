package br.com.taskmanager.service;

import br.com.taskmanager.domain.Profile;
import br.com.taskmanager.dto.ProfileCreateDTO;
import br.com.taskmanager.dto.ProfileResponseDTO;
import br.com.taskmanager.dto.ProfileUpdateDTO;
import br.com.taskmanager.exception.DuplicateResourceException;
import br.com.taskmanager.exception.ResourceNotFoundException;
import br.com.taskmanager.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public ProfileResponseDTO createProfile(ProfileCreateDTO dto) {
        if (profileRepository.existsByName(dto.getName())) {
            throw new DuplicateResourceException("Já existe um perfil com este nome");
        }

        Profile profile = modelMapper.map(dto, Profile.class);
        Profile savedProfile = profileRepository.save(profile);
        return modelMapper.map(savedProfile, ProfileResponseDTO.class);
    }

    @Transactional(readOnly = true)
    public ProfileResponseDTO getProfileById(Long id) {
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Perfil não encontrado"));
        return modelMapper.map(profile, ProfileResponseDTO.class);
    }

    @Transactional(readOnly = true)
    public List<ProfileResponseDTO> getAllProfiles() {
        return profileRepository.findAll().stream()
                .map(profile -> modelMapper.map(profile, ProfileResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Transactional
    public ProfileResponseDTO updateProfile(Long id, ProfileUpdateDTO dto) {
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Perfil não encontrado"));

        if (dto.getName() != null) {
            if (profileRepository.existsByNameAndIdNot(dto.getName(), id)) {
                throw new DuplicateResourceException("Já existe outro perfil com este nome");
            }
            profile.setName(dto.getName());
        }

        if (dto.getDescription() != null) {
            profile.setDescription(dto.getDescription());
        }

        Profile updatedProfile = profileRepository.save(profile);
        return modelMapper.map(updatedProfile, ProfileResponseDTO.class);
    }

    @Transactional
    public void deleteProfile(Long id) {
        if (!profileRepository.existsById(id)) {
            throw new ResourceNotFoundException("Perfil não encontrado");
        }
        profileRepository.deleteById(id);
    }
}