package com.ss.mobile.billing.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ss.mobile.billing.model.Role;
import com.ss.mobile.billing.model.User;
import com.ss.mobile.billing.repository.UserRepository;

/**
 * @author Satyanarayana.N
 * @date 2020-04-11
 * @time 13:06
 */
@Service
public class UserDetailServiceImpl implements UserDetailsService
{
    @Autowired
    private UserRepository userRepository;

    //Authorization request will be handled by filters then current user will be checked by here before rest controller.
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
    {
        User user = userRepository.getDataByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }
        //Granted roles.
        Set<GrantedAuthority> grantedAuthorities = new HashSet<>();
         Role  roles = user.getRole();
         System.out.println("###### Role Name : "+roles.name());
         
        System.out.println("###### Role : "+user.getRole().name());
        grantedAuthorities.add(new SimpleGrantedAuthority(user.getRole().name()));

        return new org.springframework.security.core.userdetails.User(username, user.getPassword(), grantedAuthorities);
    }
}
