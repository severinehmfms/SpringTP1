package fr.fms.spring_shop_jpa.services;

import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    /**
     * Constructeur avec injection du Repository
     * @param categoryRepository
     */
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    /**
     * Fonction qui retourne une catégorie à partir de son id
     * @param id
     * @return Optional<Category>
     */
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    /**
     * Fonction qui retourne la liste de toutes les catégories
     * @return List<Category>
     */
    public List<Category> getAllCategories() {
        return categoryRepository.findAllByOrderByIdAsc();
    }

    /**
     * Fonction qui va retourner la liste des id des catégories (pour les contrôles)
     * @return List<Long>
     */
    public List<Long> getCategoriesIdList(){
        List<Category> listCategories = getAllCategories();
        List<Long> authorized_ids = new ArrayList<>();
        //On récupère la liste des id autorisés pour la catégorie
        for (Category c : listCategories) {
            authorized_ids.add(c.getId());
        }
        return authorized_ids;
    }

    /**
     * Fonction pour l'ajout d'une nouvelle catégorie
     * @param category
     * @return Category
     */
    public Category addCategory(Category category) {
        categoryRepository.save(category);
        return category;
    }


    /**
     * Fonction pour la modification d'une catégorie
     * @param id
     * @param name
     * @return
     */
    public Category updateCategory(Long id, String name) {
        // On récupère l'article ou on déclenche une exception
        Category categoryFound = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));

        // Traitement de l'article
        categoryFound.setName(name);
        categoryRepository.save(categoryFound);

        return categoryFound;
    }

    /**
     * Fonction pour la suppression d'une catégorie
     * @param id
     */
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

}
