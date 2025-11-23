package com.omnisphere.search.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.search.client.CatalogworkerClient;
@RestController
@RequestMapping("/search")
public class SearchController {
    private final CatalogworkerClient catalogworkerClient;
    public SearchController(CatalogworkerClient catalogworkerClient) {
        this.catalogworkerClient = catalogworkerClient;
    }

    @GetMapping("/{id}")
    public String getSearch(@PathVariable String id) {
        String catalogworkerData = catalogworkerClient.fetchCatalogworker(id);        return "search-service data for ID: " + id;
    }
}
