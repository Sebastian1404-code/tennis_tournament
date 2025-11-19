package sebicu14.tennis_tournament.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sebicu14.tennis_tournament.DTO.UserDTO;
import sebicu14.tennis_tournament.Model.Role;
import sebicu14.tennis_tournament.Model.UserEntity;
import sebicu14.tennis_tournament.Repository.UserRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;


    @Autowired
    public UserDetailsService(UserRepository userRepository,BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder=bCryptPasswordEncoder;
    }

    @Transactional
    public String registerUser(UserDTO request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            return "Username already exists!";
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already registered!";
        }

        UserEntity user = new UserEntity();
        user.setUsername(request.getUsername());
        String pass=passwordEncoder.encode(request.getPassword());

        user.setPassword(pass);
        user.setEmail(request.getEmail());

        // ✅ Set the role
        user.setRole(Role.valueOf(request.getRole()));

        userRepository.save(user);

        UserDetails userDetails= User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles("USER")
                .build();
        return "User registered successfully!";
    }
    public Map<String, Object> login(UserDTO loginRequest) {
        Map<String, Object> response = new HashMap<>();

        Optional<UserEntity> userOpt = userRepository.findByUsername(loginRequest.getUsername());
        if (userOpt.isEmpty()) {
            response.put("error", "User not found");
            return response;
        }

        UserEntity user = userOpt.get();

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            response.put("error", "Invalid password");
            return response;
        }

        // ✅ Success: return id and role
        response.put("id", user.getId());
        response.put("role", user.getRole().name());
        return response;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + user.getRole().name()); // e.g., "REFEREE"
        System.out.println("Authorities: " + authority.getAuthority());

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                List.of(authority)
        );
    }


}
