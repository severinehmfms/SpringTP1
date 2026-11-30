package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Category;
import fr.fms.spring_shop_jpa.entities.Article;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application implements CommandLineRunner {

	private final ArticleRepository articleRepository;
	private final CategoryRepository categoryRepository;

	public Application(ArticleRepository articleRepository, CategoryRepository categoryRepository){
		this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args){
		/*
		//En commentaire sinon ça les crée à chaque fois
		//Voir le paramètre dans le cours pour supprimer à chaque fois la base
		categoryRepository.save(new Category("Smartphone"));
		articleRepository.save(new Article("GalaxyS42", "Samsung", 1000));
		articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 1000));
		*/
		articleRepository.save(new Article("GalaxyS38", "Samsung", 500));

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


	}
}
