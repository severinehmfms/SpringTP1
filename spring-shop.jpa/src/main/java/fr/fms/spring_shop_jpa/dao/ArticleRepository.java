package fr.fms.spring_shop_jpa.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * DAO : on hérite de PagingAndSortingRepository pour pouvoir ajouter la pagination pour les résultats
 * Source : https://www.baeldung.com/spring-data-jpa-pagination-sorting
 */
public interface ArticleRepository extends JpaRepository<Article, Long>, PagingAndSortingRepository<Article, Long> {

    //Recherches
    public List<Article> findByBrand(String brand);
    public List<Article> findByBrandContains(String brand);
    public List<Article> findByBrandAndPrice(String brand, double price);
    public List<Article> findByBrandAndPriceGreaterThan(String brand, double price);

    @Query("select A from Article A where A.brand like %:x% and A.price > :y")
    public List<Article> searchArticles(@Param("x") String keyword, @Param("y")double price);

    public List<Article> findByCategory_Id(Long id);

    public List<Article> findByDescriptionAndBrand(String description, String brand);

    public Article findById(double id);

    public List<Article> findTop5ByOrderByDescriptionAsc();

    // On crée une méthode spéciale pour gérer la pagination
    Page<Article> findAll(Pageable pageable);

}
