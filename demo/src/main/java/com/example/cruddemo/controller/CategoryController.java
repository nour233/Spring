package com.example.cruddemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.cruddemo.entity.Category;
import com.example.cruddemo.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/categories")
@Tag(name = "Catégories", description = "API pour la gestion des catégories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @Operation(summary = "Récupérer toutes les catégories", description = "Retourne la liste de toutes les catégories")
    @GetMapping 
    public List<Category> getAll() { 
        return categoryService.getAll(); 
    }

    @Operation(summary = "Récupérer une catégorie par ID", description = "Retourne une catégorie spécifique par son ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Catégorie trouvée"),
        @ApiResponse(responseCode = "404", description = "Catégorie non trouvée")
    })
    @GetMapping("/{id}") 
    public Category getById(@PathVariable Long id) { 
        return categoryService.getById(id); 
    }

    @Operation(summary = "Créer une nouvelle catégorie", description = "Crée une nouvelle catégorie")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Catégorie créée avec succès")
    })
    @PostMapping 
    public Category create(@RequestBody Category c) { 
        return categoryService.save(c); 
    }

    @Operation(summary = "Mettre à jour une catégorie", description = "Met à jour une catégorie existante")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Catégorie mise à jour avec succès")
    })
    @PutMapping("/{id}") 
    public Category update(@PathVariable Long id, @RequestBody Category c) { 
        c.setId(id); 
        return categoryService.save(c); 
    }

    @Operation(summary = "Supprimer une catégorie", description = "Supprime une catégorie par son ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Catégorie supprimée avec succès")
    })
    @DeleteMapping("/{id}") 
    public void delete(@PathVariable Long id) { 
        categoryService.delete(id); 
    }

    @Operation(summary = "Rechercher des catégories par nom exact", description = "Recherche des catégories avec un nom exact")
    @GetMapping("/search") 
    public List<Category> search(@RequestParam String name) { 
        return categoryService.searchByName(name); 
    }

    @Operation(summary = "Rechercher des catégories par mot-clé", description = "Recherche des catégories contenant un mot-clé dans le nom")
    @GetMapping("/searchKeyword") 
    public List<Category> searchKeyword(@RequestParam String keyword) { 
        return categoryService.searchByKeyword(keyword); 
    }
}
