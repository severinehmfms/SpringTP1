package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Category;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.services.ArticleService;
import fr.fms.spring_shop_jpa.services.CategoryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Optional;

import static java.rmi.server.LogStream.log;

@SpringBootApplication
public class Application implements CommandLineRunner {

	private final ArticleRepository articleRepository;
	private final CategoryRepository categoryRepository;

	private final ArticleService articleService;
	private final CategoryService categoryService;

	private final ConsoleMenu consoleMenu;

	public Application(ArticleRepository articleRepository, CategoryRepository categoryRepository, ArticleService articleService, CategoryService categoryService, ConsoleMenu consoleMenu){
		this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
        this.articleService = articleService;
        this.categoryService = categoryService;
        this.consoleMenu = consoleMenu;
    }

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	/**
	 * Initialisation des données dans la base
	 */
	public void initialisationData(){
		Category smartphone = categoryRepository.save(new Category("Smartphone"));
		Category tablette = categoryRepository.save(new Category("Tablette"));
		Category pc = categoryRepository.save(new Category("PC"));

		articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, "Samsung GalaxyS42", smartphone));
		articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 1000, "iPhone 28,5 Perfect Pro Max Super", smartphone));
		articleRepository.save(new Article("SpaceTab","Samsung", 100, "Samsung SpaceTab",smartphone));
		articleRepository.save(new Article("ePad","Apple", 99.99, "Apple ePad",tablette));
		articleRepository.save(new Article("R510","Asus", 2000, "Asus PC R510",pc));
		articleRepository.save(new Article("F2200X","MSI", 1000, "MSI F2200X",pc));

		articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, "Samsung GalaxyS42", smartphone));
		articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 1000, "iPhone 28,5 Perfect Pro Max Super", smartphone));
		articleRepository.save(new Article("SpaceTab","Samsung", 100, "Samsung SpaceTab",smartphone));
		articleRepository.save(new Article("ePad","Apple", 99.99, "Apple ePad",tablette));
		articleRepository.save(new Article("R510","Asus", 2000, "Asus PC R510",pc));
		articleRepository.save(new Article("F2200X","MSI", 1000, "MSI F2200X",pc));

		articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, "Samsung GalaxyS42", smartphone));
		articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 1000, "iPhone 28,5 Perfect Pro Max Super", smartphone));
		articleRepository.save(new Article("SpaceTab","Samsung", 100, "Samsung SpaceTab",smartphone));
		articleRepository.save(new Article("ePad","Apple", 99.99, "Apple ePad",tablette));
		articleRepository.save(new Article("R510","Asus", 2000, "Asus PC R510",pc));
		articleRepository.save(new Article("F2200X","MSI", 1000, "MSI F2200X",pc));

		articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, "Samsung GalaxyS42", smartphone));
		articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 1000, "iPhone 28,5 Perfect Pro Max Super", smartphone));
		articleRepository.save(new Article("SpaceTab","Samsung", 100, "Samsung SpaceTab",smartphone));
		articleRepository.save(new Article("ePad","Apple", 99.99, "Apple ePad",tablette));

	}

	@Override
	public void run(String... args){
		//Initilisation des données dans la base
		initialisationData();

		//Exercice 1
		//articleService.exercice1();

		//On affiche le menu
		consoleMenu.afficherMenu();
	}
}
