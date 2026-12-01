package fr.fms.spring_shop_jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    public List<Article> findByBrand(String brand);
    public List<Article> findByBrandContains(String brand);
    public List<Article> findByBrandAndPrice(String brand, double price);
    public List<Article> findByBrandAndPriceGreaterThan(String brand, double price);

    @Query("select A from Article A where A.brand like %:x% and A.price > :y")
    public List<Article> searchArticles(@Param("x") String keyword, @Param("y")double price);

    List<Article> findByCategory_Id(Long id);

    List<Article> findByDescriptionAndBrand(String description, String brand);

    Article findById(double id);

    List<Article> findTop5ByOrderByDescriptionAsc();



}
