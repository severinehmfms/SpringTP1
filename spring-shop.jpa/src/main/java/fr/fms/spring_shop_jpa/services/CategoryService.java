package fr.fms.spring_shop_jpa.services;

import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAllByOrderByNameAsc();
    }

    // Récupérer un article par son ID
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    /**
     * Fonction qui va retourner la liste des id des catégories (pour les contrôles)
     * @return
     */
    public List<Long> getCategoriesIdList(){
        List<Category> listCategories = getAllCategories();
        for (Category c : listCategories) {
            System.out.println("Id : " + c.getId() + " - Nom : " + c.getName() + "\n");
        }
        List<Long> authorized_ids = new ArrayList<>();
        //On récupère la liste des id autorisés pour la catégorie
        for (Category c : listCategories) {
            authorized_ids.add(c.getId());
        }
        return authorized_ids;
    }

}
