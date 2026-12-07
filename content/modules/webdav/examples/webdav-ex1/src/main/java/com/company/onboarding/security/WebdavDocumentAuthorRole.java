package com.company.onboarding.security;

import io.jmix.core.security.CurrentAuthentication;
import io.jmix.security.model.RowLevelBiPredicate;
import io.jmix.security.model.RowLevelPolicyAction;
import io.jmix.security.role.annotation.PredicateRowLevelPolicy;
import io.jmix.security.role.annotation.RowLevelRole;
import io.jmix.webdav.entity.WebdavDocument;
import org.springframework.context.ApplicationContext;

// tag::role[]
@RowLevelRole(name = "WebDAV documents: edit own documents only", code = WebdavDocumentAuthorRole.CODE)
public interface WebdavDocumentAuthorRole {
    String CODE = "webdav-document-author";

    @PredicateRowLevelPolicy(
            entityClass = WebdavDocument.class,
            actions = {RowLevelPolicyAction.UPDATE})
    default RowLevelBiPredicate<WebdavDocument, ApplicationContext> ownDocuments() {
        return (document, applicationContext) -> {
            CurrentAuthentication currentAuthentication = applicationContext.getBean(CurrentAuthentication.class);
            return currentAuthentication.getUser().getUsername().equals(document.getCreatedBy());
        };
    }
}
// end::role[]
