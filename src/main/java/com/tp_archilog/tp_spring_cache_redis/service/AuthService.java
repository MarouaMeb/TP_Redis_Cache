package com.tp_archilog.tp_spring_cache_redis.service;



import com.tp_archilog.tp_spring_cache_redis.model.UserModel;
import com.tp_archilog.tp_spring_cache_redis.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        if ("admin@example.com".equals(email)) {
            return User.builder()
                    .username(email)
                    .password(passwordEncoder.encode("admin"))
                    .roles("ADMIN")
                    .build();
        }


        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));

        String password = user.getPassword();
        String role = user.getRole() != null ? user.getRole() : "USER";

        return User.builder()
                .username(user.getEmail())
                .password(password)
                .roles(role)
                .build();
    }
}
