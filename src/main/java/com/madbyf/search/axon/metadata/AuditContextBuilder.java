package com.madbyf.search.axon.metadata;

import com.madbyf.search.shared.audit.AuditContext;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;

/** Builds the immutable audit context for an HTTP request. */
public interface AuditContextBuilder {
    AuditContext build(HttpServletRequest request, Authentication authentication);
}
