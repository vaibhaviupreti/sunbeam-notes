package com.backend.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.entities.Customer;
import com.backend.entities.Staff;
import com.backend.entities.User;
import com.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class CustomUserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String phone) throws UsernameNotFoundException {
        log.info("Loading user by phone {}", phone);

        User user = userRepository.findByPhone(phone)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // STAFF
        if (user instanceof Staff staff) {
            return new UserPrincipal(
                    staff.getId(),
                    staff.getPhone(),
                    staff.getPassword(),
                    List.of(new SimpleGrantedAuthority("ROLE_" + staff.getRole().name())),
                    staff.getRole().name()
            );
        }

        // CUSTOMER
        if (user instanceof Customer customer) {
            return new UserPrincipal(
                    customer.getId(),
                    customer.getPhone(),
                    customer.getPassword(),
                    List.of(new SimpleGrantedAuthority("ROLE_CUSTOMER")), // MUST be ROLE_CUSTOMER
                    "CUSTOMER"
            );
        }

        throw new UsernameNotFoundException("Unsupported user type");
    }
}
