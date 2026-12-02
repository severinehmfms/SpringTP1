package fr.fms.spring_shop_jpa.services;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.rmi.server.LogStream.log;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    private final CategoryService categoryService;

    // Injection du Repository par constructeur
    public ArticleService(ArticleRepository articleRepository, CategoryService categoryService) {
        this.articleRepository = articleRepository;
        this.categoryService = categoryService;
    }

    // Récupérer tous les articles
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    /**
     * Fonction qui va retourner la liste des id des articles (pour les contrôles)
     * @return
     */
    public List<Long> getArticlesIdList(){
        //List<Article> listArticles = getAllArticles();
        List<Long> authorized_ids = new ArrayList<>();
        //On récupère la liste des id autorisés pour la catégorie
        for (Article a : getAllArticles()) {
            authorized_ids.add(a.getId());
        }
        return authorized_ids;
    }

    // Récupérer tous les articles, avec pagination
    public Page<Article> getAllArticlesWithPagination(int numPage, int pageSize) {
        Pageable pageable = PageRequest.of(
                numPage,
                pageSize,
                Sort.by("id")
        );
        return articleRepository.findAll(pageable);
    }

    // Ajouter un article
    public Article addArticle(Article article) {
        articleRepository.save(article);
        return article;
    }

    //Retourne la liste des articles par catégorie
    public List<Article> getListArticlesByCategory(long id_category){
        return articleRepository.findByCategory_Id(id_category);
    }

    // Récupérer un article par son ID
    public Optional<Article> getArticleById(Long id) {
        return articleRepository.findById(id);
    }

    // Modifier un article
    public Article updateArticle(Long id, String name, String description, String brand, double price, Category category) {
        // On récupère l'article ou on déclenche une exception
        Article articleFound = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article introuvable"));

        // On récupère la catégorie ou on déclenche une exception
        /*Category category = categoryService.getCategoryById(idCategory)
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));*/

        // Traitement de l'article
        articleFound.setName(name);
        articleFound.setDescription(description);
        articleFound.setBrand(brand);
        articleFound.setPrice(price);
        articleFound.setCategory(category);
        articleRepository.save(articleFound);

        return articleFound;
    }

    // Supprimer un article par son ID
    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }

    /**
     * Correspond à l'exercice 1
     */
    public void exercice1(){
        System.out.println("Articles de marque Samsung:\n");
        for (Article article : articleRepository.findByBrand("Samsung")){
            System.out.println(article);
        }

        System.out.println("Articles de marque Apple et de prix égal à 1000 :\n");
        for (Article article : articleRepository.findByBrandAndPrice("Apple", 1000)){
            System.out.println(article);
        }

        System.out.println("Articles  :\n");
        for (Article article : articleRepository.findByBrandAndPriceGreaterThan("Samsung", 1000)){
            System.out.println(article);
        }

        System.out.println("Requête personnalisée :\n");
        for (Article article : articleRepository.searchArticles("Samsung", 200)){
            System.out.println(article);
        }

        System.out.println("Articles par catégorie :\n");
        for (Article article : articleRepository.findByCategory_Id(7L)){
            System.out.println(article);
        }

        //1.2 Trouver 2 moyens pour récupérer et afficher sur la console un article en base puis, dans un second temps, afficher tous les articles en base.
        System.out.println("Tous les articles :\n");
        log("Tous les articles");
        for (Article article : articleRepository.findAll()){
            System.out.println(article);
        }

        //1.3 Ajouter une méthode qui permette de renvoyer tous les articles contenants telle description et telle marque.
        System.out.println("Articles de telle marque et telle description :\n");
        for (Article article : articleRepository.findByDescriptionAndBrand("Samsung GalaxyS42", "Samsung")){
            System.out.println(article);
        }

        //1.4 : Ajouter une méthode qui permet de supprimer un article à partir de l’id
        // D'après la doc d'Anaïs il ne faut pas redéclarer cette méthode dans le repository (existe déjà de base)
        //articleRepository.deleteById(29L);

        //1.5 : Ajouter une méthode qui permet de mettre à jour un article à partir de l’id
		/*Article existing = articleRepository.findById(30L);
		if (existing != null) {
			existing.setName("Galaxy S 30");
			articleRepository.update(existing);
			System.out.println("\nAfter Update:");
			System.out.println(existing);
		}*/

        Article articleTestSave = articleRepository.findById(30L);
        if (articleTestSave != null) {
            articleTestSave.setName("Test modif");
            articleRepository.save(articleTestSave);
        }else{
            System.out.println("Cet article n'existe pas");
        }
/*
        Category smartphone = categoryRepository.findById(12);
        Article articleNew = new Article("Iphone 32", "Apple", 1000, "Encore un iphone", smartphone);
        //this.modifierArticle(30L, articleNew); //En fait je me suis compliquée la vie

        //1.6 : Ajouter des moyens pour afficher les noms des catégories classés par ordre croissant puis décroissant
        System.out.println("Toutes les catégories par ordre croissant :\n");
        for (Category category : categoryRepository.findAllByOrderByNameAsc()){
            System.out.println(category.getName());
        }

        System.out.println("Toutes les catégories par ordre décroissant :\n");
        for (Category category : categoryRepository.findAllByOrderByNameDesc()){
            System.out.println(category.getName());
        }*/

        //1.7 : Ajouter une méthode de votre choix
        System.out.println("Les 5 premiers articles triés par description :\n");
        for (Article article : articleRepository.findTop5ByOrderByDescriptionAsc()){
            System.out.println(article.getName());
        }
    }



}
