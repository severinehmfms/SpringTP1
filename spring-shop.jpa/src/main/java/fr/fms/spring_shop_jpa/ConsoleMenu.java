package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.services.ArticleService;
import fr.fms.spring_shop_jpa.services.CategoryService;
import fr.fms.spring_shop_jpa.utils.Functions;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

//@Component : indique à Spring que ConsoleMenu doit être créé et géré par Spring.
@Component
public class ConsoleMenu {

    private final ArticleService articleService;
    private final CategoryService categoryService;

    private final Scanner scanner = new Scanner(System.in);


    public ConsoleMenu(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    public void showAllArticles(){
        //Afficher tous les articles en base
        System.out.println("Liste des articles : ");
        for (Article article : articleService.getAllArticles()){
            System.out.println(article);
        }
    }

    public void afficherMenu() {
        String[] menu = {
                "Afficher la liste des articles",
                "Afficher la liste des articles avec pagination",
                "Gestion des articles (ajout, modifier, supprimer)",
                "Gestion des catégories (ajout, modifier, supprimer)",
                "Afficher tous les articles d'une catégorie"
        };

        String numAccount;
        double amount;

        int choice_user = -1;
        while (choice_user != 0) {
            //On demande à l'utilisateur son choix par rapport au menu proposé
            choice_user = Functions.ask_user_choice(scanner, menu);
            switch(choice_user) {
                case 1:
                    showAllArticles();
                    break;
                case 2:
                    //Afficher tous les articles en base sous forme de page (si nb d’articles par page = 5 et que j’ai 14 articles,
                    // les pages 1 et 2 affichent 5 articles chacune et la page 3 affiche 4 articles),
                    // on doit pouvoir naviguer d’une page à l’autre …
                    System.out.println("Liste des articles avec pagination");
                    break;
                case 3:
                    //Gestion des articles (ajouter, supprimer, modifier)
                    System.out.println("Gestion des articles");


                    break;
                case 4:
                    //Gestion des catégories (ajouter, supprimer, modifier)
                    System.out.println("Gestion des catégories");


                    break;
                case 5:
                    //Afficher tous les articles d'une catégorie
                    System.out.println("Afficher tous les articles d'une catégorie");


                    break;
                case 0:
                    System.out.println("Au-revoir et à bientôt !");
                    break;
            }
        }
        //On referme le scanner
        scanner.close();
    }
}
