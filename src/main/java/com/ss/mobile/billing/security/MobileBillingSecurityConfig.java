package com.ss.mobile.billing.security;

import com.ss.mobile.billing.service.UserDetailServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.BeanIds;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.header.writers.StaticHeadersWriter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class MobileBillingSecurityConfig  extends WebSecurityConfigurerAdapter {


    private final UserDetailServiceImpl userDetailService;

    private final JwtFilter jwtFilter;

    private final PasswordEncoder passwordEncoder;


    public static final String[] PUBLIC_URLS = {
            "/api/v1/meterReader/**",
            "/api/v1/attachment/**",
            "/api/v1/LoginProcess/**",
            "/api/v1/meter/observations/**",
            "/api/v1/meterdata/**",
            "/api/v1/ScreenAccessFlag/**",
            "/api/v1/dashboard/**",
            "/api/v1/billReports/**",
            "/api/v1/billingAgency/**",
            "/api/v1/excelReport/**",
            "/api/v1/billingReport/**",
            "/api/v1/officeData/**",
            "/api/v1/meterReaderData/**",
            "/api/v1/register/**",
            "/api/v1/QRCode/**",
            "/apiSetu/v1/**",
            "/api/v1/readerWise/**",
            "/api/v1/vendor/**",
            "/api/v1/role/**",
            "/api/v1/TDSImagesToDMSServer/**",
            "/api/v1/dms-sftp/**",
            "/api/v1/common/captcha/**",
    };

    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailService);
        authProvider.setPasswordEncoder(passwordEncoder);
        return authProvider;
    }

    @Bean(name = BeanIds.AUTHENTICATION_MANAGER)
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .headers()
                .addHeaderWriter(new StaticHeadersWriter(
                        "Permissions-Policy", "camera=(), microphone=(), geolocation=()",
                        "Referrer-Policy", "strict-origin-when-cross-origin",
                        "X-Permitted-Cross-Domain-Policies", "none",
                        "Cross-Origin-Embedder-Policy", "require-corp",
                        "Cross-Origin-Opener-Policy", "same-origin",
                        "Cross-Origin-Resource-Policy", "same-origin"))
                .and()
                .cors()
                .and()
                .csrf().disable().authorizeHttpRequests()
                .antMatchers(PUBLIC_URLS).permitAll()
                .anyRequest().authenticated()
                .and().sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and().addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    }

  /*  @Bean
    public WebMvcConfigurer corsConfigurer()
    {
        return new WebMvcConfigurer()
        {
            @Override
            public void addCorsMappings(CorsRegistry registry)
            {
                registry.addMapping("/**").allowedOrigins("*").allowedMethods("*");
            }
        };
    }*/

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(Arrays.asList(
                "https://appservices.upcl.org:8443",
                "https://mobapp.upcl.org:8443",
                "https://mis.upcl.org:8443",
                "http://localhost:4200"

        ));

        config.setAllowedMethods(Arrays.asList(
                "GET", "POST", "PUT", "DELETE", "OPTIONS"
        ));

        config.setAllowedHeaders(Arrays.asList(
                "Authorization", "Content-Type", "Accept"
        ));

        config.setAllowCredentials(false);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", config);

        return source;
    }

}
