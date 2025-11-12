package com.example.cruddemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.cruddemo.entity.Product;
import com.example.cruddemo.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/products")
@Tag(name = "Produits", description = "API pour la gestion des produits")
public class ProductController {
    @Autowired
    private ProductService productService;

    @Operation(summary = "Récupérer tous les produits", description = "Retourne la liste de tous les produits")
    @GetMapping 
    public List<Product> getAll() { 
        return productService.getAll(); 
    }

    @Operation(summary = "Récupérer un produit par ID", description = "Retourne un produit spécifique par son ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Produit trouvé"),
        @ApiResponse(responseCode = "404", description = "Produit non trouvé")
    })
    @GetMapping("/{id}") 
    public Product getById(@PathVariable Long id) { 
        return productService.getById(id); 
    }

    @Operation(summary = "Créer un nouveau produit", description = "Crée un nouveau produit")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Produit créé avec succès")
    })
    @PostMapping 
    public Product create(@RequestBody Product p) { 
        return productService.save(p); 
    }

    @Operation(summary = "Mettre à jour un produit", description = "Met à jour un produit existant")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Produit mis à jour avec succès")
    })
    @PutMapping("/{id}") 
    public Product update(@PathVariable Long id, @RequestBody Product p) { 
        p.setId(id); 
        return productService.save(p); 
    }

    @Operation(summary = "Supprimer un produit", description = "Supprime un produit par son ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Produit supprimé avec succès")
    })
    @DeleteMapping("/{id}") 
    public void delete(@PathVariable Long id) { 
        productService.delete(id); 
    }

    @Operation(summary = "Rechercher des produits par nom", description = "Recherche des produits contenant un mot-clé dans le nom")
    @GetMapping("/search") 
    public List<Product> search(@RequestParam String name) { 
        return productService.searchByName(name); 
    }

    @Operation(summary = "Rechercher des produits par prix minimum", description = "Recherche des produits avec un prix supérieur ou égal au prix minimum")
    @GetMapping("/minPrice") 
    public List<Product> minPrice(@RequestParam Double price) { 
        return productService.searchByMinPrice(price); 
    }
}
