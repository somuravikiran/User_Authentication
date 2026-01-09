package com.project.User_Authentication.Service;

import com.project.User_Authentication.Entity.RegisterRequest;
import com.project.User_Authentication.Entity.User;
import com.project.User_Authentication.JWT_Utility.Utility;
import com.project.User_Authentication.Repo.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final Utility jwtUtil;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder,Utility jwtUtil){
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtUtil=jwtUtil;
    }

    public User register(RegisterRequest request){
        if(userRepository.findByEmail(request.getEmail()).isPresent());{
            throw new RuntimeException("User exists");
        }

        User user=new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        return userRepository.save(user);
    }

    public String generateToken(String username){
        UserDetails userDetails=loadUserByUserrname(username);
        return jwtUtil.generateToken(userDetails);
    }

    @Override
    private UserDetails loadUserByUserrname(String email) throws UsernameNotFoundException{
        return userRepository.findByEmail(email)
                .orElseThrow(()->new UsernameNotFoundException("User not found"));
    }
}
