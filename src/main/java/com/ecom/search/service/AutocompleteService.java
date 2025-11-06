package com.ecom.search.service;

import com.ecom.search.model.response.AutocompleteResponse;

import java.util.UUID;

/**
 * Autocomplete Service Interface
 */
public interface AutocompleteService {
    
    /**
     * Get autocomplete suggestions
     */
    AutocompleteResponse getSuggestions(UUID tenantId, String query);
}

