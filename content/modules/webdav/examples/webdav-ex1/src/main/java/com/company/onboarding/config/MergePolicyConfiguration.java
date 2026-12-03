package com.company.onboarding.config;

import io.jmix.webdav.merge.DefaultMergePolicy;
import io.jmix.webdav.merge.RebaseMergePolicy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Example of overriding the default conflict resolution policy.
 * Active only with the "rebase-merge-policy" profile, so the demo keeps the add-on's default behavior.
 */
@Configuration
@Profile("rebase-merge-policy")
public class MergePolicyConfiguration {

    // tag::default-merge-policy[]
    @Bean
    public DefaultMergePolicy defaultMergePolicy() {
        return RebaseMergePolicy::new;
    }
    // end::default-merge-policy[]
}
