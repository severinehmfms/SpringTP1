package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Category;
import fr.fms.spring_shop_jpa.entities.Article;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Optional;

import static java.rmi.server.LogStream.log;

@SpringBootApplication
public class Application implements CommandLineRunner {

	private final ArticleRepository articleRepository;
	private final CategoryRepository categoryRepository;

	private final ConsoleMenu consoleMenu;


	public Application(ArticleRepository articleRepository, CategoryRepository categoryRepository, ConsoleMenu consoleMenu){
		this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
        this.consoleMenu = consoleMenu;
    }

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	/*public Article modifierArticle(Long id, Article articleModifie) {

		Article article = this.articleRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Article introuvable"));

		article.setName(articleModifie.getName());
		article.setDescription(articleModifie.getDescription());
		article.setPrice(articleModifie.getPrice());
		article.setBrand(articleModifie.getBrand());
		article.setCategory(articleModifie.getCategory());

		return articleRepository.save(article);
	}*/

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
		articleTestSave.setName("Test modif");
		articleRepository.save(articleTestSave);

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
		}

		//1.7 : Ajouter une méthode de votre choix
		System.out.println("Les 5 premiers articles triés par description :\n");
		for (Article article : articleRepository.findTop5ByOrderByDescriptionAsc()){
			System.out.println(article.getName());
		}

		consoleMenu.afficherMenu();

	}
}
