package com.company.ldapex1.security;

import io.jmix.ldap.userdetails.LdapAuthorityToJmixRoleCodesMapper;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

// tag::bean[]
@Component
public class CustomAuthorityMapperBean implements LdapAuthorityToJmixRoleCodesMapper {

    @Override
    public Collection<String> mapAuthorityToJmixRoleCodes(String authority) { // <1>
        return switch (authority) {
            case "Mathematicians" -> List.of("system-full-access"); // <2>
            case "Scientists" -> List.of("scientists-resource-role", "scientists-row-level-role"); // <3>
            default -> List.of(authority); // <4>
        };
    }
}
// end::bean[]
