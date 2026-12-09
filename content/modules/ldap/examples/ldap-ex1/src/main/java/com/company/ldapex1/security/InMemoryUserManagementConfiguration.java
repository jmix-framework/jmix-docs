package com.company.ldapex1.security;

import io.jmix.core.security.CompositeUserRepository;
import io.jmix.core.security.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

/**
 * Users are managed only in LDAP. The composite repository provides users from LDAP
 * and the system and anonymous users from the database.
 */
@Configuration
@Profile("in-memory-users")
public class InMemoryUserManagementConfiguration {

    // tag::user-repository[]
    @Bean
    @Primary
    UserRepository userRepository() {
        return new CompositeUserRepository();
    }
    // end::user-repository[]

    /**
     * The database user repository without {@code @Primary}.
     */
    @Bean
    DatabaseUserRepository databaseUserRepository() {
        return new DatabaseUserRepository();
    }
}
