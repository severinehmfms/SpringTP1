package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import fr.fms.spring_shop_jpa.services.ArticleService;
import fr.fms.spring_shop_jpa.services.CategoryService;
import fr.fms.spring_shop_jpa.utils.Functions;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

//@Component : indique à Spring que ConsoleMenu doit être créé et géré par Spring.
@Component
public class ConsoleMenu {

    private final ArticleService articleService;
    private final CategoryService categoryService;

    private final Scanner scanner = new Scanner(System.in);

    /**
     * Constructeur
     * @param articleService
     * @param categoryService
     */
    public ConsoleMenu(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    /**
     * Méthode qui permet d'afficher tous les articles, sans pagination
     */
    public void showAllArticles(){
        System.out.println("Liste des articles : ");
        for (Article article : articleService.getAllArticles()) {
            System.out.println(article);
        }
    }

    /**
     * Méthode qui permet d'afficher tous les articles, avec pagination
     */
    public void showAllArticlesWithPagination(){
        String choice_user = "";
        String prompt = "EXIT pour retourner au menu précédent\n" +
                "PREV pour afficher la page précédente\n" +
                "NEXT pour afficher la page suivante\n" +
                "PAGE puis chiffre x pour afficher x articles par page\n";

        int numPage = 1;    //Numéro de page doit être entre 1 et le nombre d'articles divisé par le nombre d'éléments par page -1
        int pageSize = 5;   //Peut changer suivant le choix de l'utilisateur

        //Tant que l'utilisateur n'a pas choisi EXIT on FAIT
        while (!choice_user.equals("EXIT")) {
            //On affiche les articles correspondant à la pagination
            System.out.println("Liste des articles avec pagination");

            // Récupération de la page
            Page<Article> page = articleService.getAllArticlesWithPagination(numPage - 1, pageSize);

            // Affichage des articles de façon jolie
            System.out.println("\nArticles");
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
            System.out.printf("%-10s %-30s  %-35s  %-10s %-20s %s%n", "Identifiant", "Nom", "Description", "Marque", "Prix", "Catégorie");
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------------");

            for (Article article : page.getContent()) {
                System.out.printf("%-10s %-30s %-35s %-10s %-20s %s%n",
                        article.getId(),
                        article.getName(),
                        article.getDescription(),
                        article.getBrand(),
                        article.getPrice(),
                        article.getCategory().getName()
                );
            }

            // Informations de pagination
            System.out.println("Page " + (page.getNumber() + 1)
                    + " / " + page.getTotalPages());

            System.out.println("Nombre total d'articles : "
                    + page.getTotalElements());

            //On demande à l'utilisateur son choix par rapport au menu proposé
            choice_user = Functions.input_string(scanner, prompt);

            //On récupère la commande
            String commande = "";
            if (choice_user.length() >= 4) {
                commande = choice_user.substring(0, 4);
            }

            //On modifie le numéro de page suivant la commande de l'utilisateur
            switch(commande) {
                case "PREV":
                    if (page.hasPrevious())
                        numPage--;
                    break;
                case "NEXT":
                    if (page.hasNext())
                        numPage++;
                    break;
                //Si le choix de l'utilisateur est PAGE, on récupère le nombre d'articles par page
                case "PAGE":
                    String[] elements = choice_user.split("\\s+");
                    if (elements.length == 2) {
                        try {
                            pageSize = Integer.parseInt(elements[1]);
                        } catch (NumberFormatException e) {
                            System.out.println("ERREUR : Vous devez saisir un nombre d'articles par page valide.");
                        }
                    } else {
                        System.out.println("ERREUR : Syntaxe attendue : PAGE suivi du nombre d'articles par page.");
                    }
                    break;
                //Retour au menu précédent
                case "QUIT":
                    break;
            }
        }
    }


    public List<Category> getArticlesList(){
        return categoryService.getAllCategories();
    }

    public void addArticle(){
        System.out.println("********* Informations sur le nouvel article *********");
        String name = Functions.input_string(scanner, "Entrez le nom de l'article", true);
        String description = Functions.input_string(scanner, "Entrez la description de l'article", true);
        String brand = Functions.input_string(scanner, "Entrez la marque de l'article", true);
        double price = Functions.input_double(scanner, "Entrez le prix de l'article");
        //On propose le choix de la catégorie parmi ceux existants
        List<Category> listCategories = getArticlesList();
        for (Category c : listCategories) {
            System.out.println("Id : " + c.getId() + " - Nom : " + c.getName() + "\n");
        }
        List<Long> authorized_ids = new ArrayList<>();
        //On récupère la liste des id autorisés pour la catégorie
        for (Category c : listCategories) {
            authorized_ids.add(c.getId());
        }
        long numCategory = Functions.input_long(scanner, "Entrez le numéro de catégorie de l'article parmi ceux ci-dessus", authorized_ids);
        //TODO Récupérer d'abord la catégorie correspondant à cet id
        //Optional<Category> category = categoryService.getCategoryById(numCategory);
        Category category = categoryService.getCategoryById(numCategory)
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
        //Ensuite on crée l'article
        Article articleToCreate = new Article(name,brand,price,description,category);
        //Ensuite on ajoute l'article en base
        articleToCreate = articleService.addArticle(articleToCreate);
    }

    public void updateArticle(){

    }

    public void delArticle(){

    }


    public void gestionArticles(){
        System.out.println("Gestion des articles");
        String[] sousmenu = {
                "Ajouter un article",
                "Modifier un article",
                "Supprimer un article",
        };

        int choice_user = -1;
        while (choice_user != 0) {
            //On demande à l'utilisateur son choix par rapport au menu proposé
            choice_user = Functions.ask_user_choice(scanner, sousmenu, "Retour au menu précédent");
            switch(choice_user) {
                case 1:
                    addArticle();
                    break;
                case 2:
                    updateArticle();
                    break;
                case 3:
                    delArticle();
                    break;
                case 0:
                    System.out.println("Au-revoir et à bientôt !");
                    break;
            }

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
                    showAllArticlesWithPagination();
                    break;
                case 3:
                    //Gestion des articles (ajouter, supprimer, modifier)
                    gestionArticles();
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
