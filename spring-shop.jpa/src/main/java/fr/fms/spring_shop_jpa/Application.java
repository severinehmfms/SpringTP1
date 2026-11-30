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


		Category smartphone = categoryRepository.save(new Category("Smartphone"));
		Category tablette = categoryRepository.save(new Category("Tablette"));
		Category pc = categoryRepository.save(new Category("PC"));

		articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, "Samsung GalaxyS42", smartphone));
		articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 1000, "iPhone 28,5 Perfect Pro Max Super", smartphone));
		articleRepository.save(new Article("SpaceTab","Samsung", 100, "Samsung SpaceTab",smartphone));
		articleRepository.save(new Article("ePad","Apple", 99.99, "Apple ePad",tablette));
		articleRepository.save(new Article("R510","Asus", 2000, "Asus PC R510",pc));
		articleRepository.save(new Article("F2200X","MSI", 1000, "MSI F2200X",pc));
		*/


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

		//1.2
		System.out.println("Tous les articles :\n");
		for (Article article : articleRepository.findAll()){
			System.out.println(article);
		}

		//1.3
		System.out.println("Articles de telle marque et telle description :\n");
		for (Article article : articleRepository.findByDescriptionAndBrand("samsung", "samsung")){
			System.out.println(article);
		}

	}
}
