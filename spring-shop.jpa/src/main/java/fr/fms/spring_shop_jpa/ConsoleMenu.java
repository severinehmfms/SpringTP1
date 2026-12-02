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
     * Fonction qui permet d'afficher tous les articles, sans pagination
     */
    public void showAllArticles(){
        showTabArticles(articleService.getAllArticles(),"Liste des articles");
        /*for (Article article : articleService.getAllArticles()) {
            System.out.println(article);
        }*/
    }

    /**
     * Fonction qui affiche la liste des catégories
     */
    public void showAllCategories(){
        for (Category c : categoryService.getAllCategories()) {
            System.out.println("Id : " + c.getId() + " - Nom : " + c.getName() + "\n");
        }
    }

    /**
     * Fonction qui permet d'afficher tous les articles d'une catégorie
     */
    public void showArticlesByCategory(){
        System.out.println("********* Affichage des articles par catégorie *********");
        //On affiche la liste des catégories
        showAllCategories();
        //On propose le choix de la catégorie parmi ceux existants
        List<Long> authorized_ids = categoryService.getCategoriesIdList();
        long numCategory = Functions.input_long(scanner, "Entrez le numéro de la catégorie parmi ceux cités ci-dessus :", authorized_ids);
        //On affiche le tableau de ces articles
        showTabArticles(articleService.getListArticlesByCategory(numCategory),"Articles de la catégorie n°"+numCategory);
        /*for (Article article : articleService.getListArticlesByCategory(numCategory)) {
            System.out.println(article);
        }*/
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

            //Affichage des articles
            showTabArticles(page.getContent(),"Articles ");

            // Informations de pagination
            System.out.println("Page " + (page.getNumber() + 1)
                    + " / " + page.getTotalPages());

            System.out.println("Nombre total d'articles : "
                    + page.getTotalElements());

            //On demande à l'utilisateur son choix par rapport au menu proposé
            String[] authorizedCommands = { "PAGE", "PREV", "NEXT", "EXIT", "MENU"};;
            choice_user = Functions.input_string(scanner, prompt, authorizedCommands);
            //choice_user = Functions.input_string(scanner, prompt);

            //On récupère la commande
            String commande = "";
            if (choice_user.length() >= 4) {
                commande = choice_user.substring(0, 4);
            }

            //On modifie le numéro de page suivant la commande de l'utilisateur
            switch(commande) {
                case "MENU":
                    System.out.println(prompt);
                    break;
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

    /**
     * Méthode pour la création d'un nouvel article
     */
    public void addArticle(){
        System.out.println("********* Informations sur le nouvel article *********");
        String name = Functions.input_string(scanner, "Entrez le nom de l'article", true);
        String description = Functions.input_string(scanner, "Entrez la description de l'article", true);
        String brand = Functions.input_string(scanner, "Entrez la marque de l'article", true);
        double price = Functions.input_double(scanner, "Entrez le prix de l'article");
        //On affiche la liste des catégories
        showAllCategories();
        //On propose le choix de la catégorie parmi ceux existants
        List<Long> authorized_ids = categoryService.getCategoriesIdList();
        long numCategory = Functions.input_long(scanner, "Entrez le numéro de catégorie de l'article parmi ceux ci-dessus", authorized_ids);
        //On récupère la catégorie correspondant à l'id rentré par l'utilisateur
        //Optional<Category> category = categoryService.getCategoryById(numCategory);
        Category category = categoryService.getCategoryById(numCategory)
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
        //On crée l'article
        Article articleToCreate = new Article(name,brand,price,description,category);
        //On ajoute l'article en base
        articleToCreate = articleService.addArticle(articleToCreate);
    }

    /**
     * Méthode pour la modification d'un article existant
     */
    public void updateArticle(){
        System.out.println("********* Modification d'un article *********");
        //On affiche la liste des articles
        showAllArticles();
        //On demande à l'utilisateur quel article il souhaite modifier (id)
        List<Long> authorizedIds = articleService.getArticlesIdList();
        long numArticle = Functions.input_long(scanner, "Entrez le numéro de l'article parmi ceux cités ci-dessus :", authorizedIds);

        //On demande ensuite à l'utilisateur la valeur de chaque champ et la catégorie de l'article modifié
        String name = Functions.input_string(scanner, "Entrez le nom de l'article", true);
        String description = Functions.input_string(scanner, "Entrez la description de l'article", true);
        String brand = Functions.input_string(scanner, "Entrez la marque de l'article", true);
        double price = Functions.input_double(scanner, "Entrez le prix de l'article");
        //On affiche la liste des catégories
        showAllCategories();
        //On propose le choix de la catégorie parmi ceux existants
        List<Long> authorized_ids = categoryService.getCategoriesIdList();
        long numCategory = Functions.input_long(scanner, "Entrez le numéro de catégorie de l'article parmi ceux ci-dessus", authorized_ids);
        //On récupère la catégorie correspondant à l'id rentré par l'utilisateur
        //Optional<Category> category = categoryService.getCategoryById(numCategory);
        Category category = categoryService.getCategoryById(numCategory)
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
        //On enregistre en base
        articleService.updateArticle(numArticle, name, description, brand,price,category);
    }

    /**
     * Supprimer un article
     */
    public void delArticle(){
        System.out.println("********* Suppression d'un article *********");
        //On affiche la liste des articles
        showAllArticles();
        //On demande à l'utilisateur quel article il souhaite modifier (id)
        List<Long> authorizedIds = articleService.getArticlesIdList();
        long idArticle = Functions.input_long(scanner, "Entrez le numéro de l'article parmi ceux cités ci-dessus :", authorizedIds);
        //On récupère l'article associé à ce numéro
        Article articleToDel = articleService.getArticleById(idArticle)
                .orElseThrow(() -> new RuntimeException("Article introuvable"));

        //Demande de confirmation
        //idArticle
        if (Functions.input_yes_no(scanner, "Êtes-vous sûr de vouloir supprimer cet article ? ")){
            articleService.deleteArticle(idArticle);
        }else{
            System.out.println("L'article n'a pas été supprimé.");
        }
    }

    /**
     * Fonction qui affiche la liste des articles en paramètres dans un joli tableau
     * @param listArticles
     */
    public void showTabArticles(List<Article> listArticles,String titre){
        // Affichage des articles de façon jolie
        System.out.println("\n" + titre);
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-10s %-30s  %-35s  %-10s %-20s %s%n", "Identifiant", "Nom", "Description", "Marque", "Prix", "Catégorie");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------");

        for (Article article : listArticles) {
            System.out.printf("%-10s %-30s %-35s %-10s %-20s %s%n",
                    article.getId(),
                    article.getName(),
                    article.getDescription(),
                    article.getBrand(),
                    article.getPrice(),
                    article.getCategory().getName()
            );
        }
    }

    /**
     * Fonction qui permet de gérer le sous menu de la gestion des articles
     */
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
                    break;
            }
        }
    }

    /**
     * Méthode création d'une nouvelle catégorie
     */
    public void addCategory(){
        System.out.println("********* Nouvelle catégorie *********");
        String name = Functions.input_string(scanner, "Entrez le nom de la catégorie", false);
        Category categoryToCreate = new Category(name);
        //On ajoute l'article en base
        categoryToCreate = categoryService.addCategory(categoryToCreate);
    }

    /**
     * Méthode modification d'une catégorie
     */
    public void updateCategory(){
        //On affiche la liste des catégories
        showAllCategories();
        //On propose le choix de la catégorie parmi ceux existants
        List<Long> authorized_ids = categoryService.getCategoriesIdList();
        long numCategory = Functions.input_long(scanner, "Entrez le numéro de catégorie de l'article que vous souhaitez modifier", authorized_ids);
        //On récupère la catégorie correspondant à l'id rentré par l'utilisateur
        Category category = categoryService.getCategoryById(numCategory)
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
        //On demande à l'utilisateur le nouveau nom de la catégorie
        String name = Functions.input_string(scanner, "Entrez le nouveau nom de la catégorie", false);
        //On modifie la catégorie en base
        //categoryToCreate = categoryService.addCategory(categoryToCreate);
    }

    /**
     * Méthode supression d'une catégorie
     */
    public void delCategory(){
        System.out.println("********* Suppression d'une catégorie *********");
        //On affiche la liste des catégories
        showAllCategories();
        //On demande à l'utilisateur quel article il souhaite modifier (id)
        List<Long> authorizedIds = categoryService.getCategoriesIdList();
        long idCategory = Functions.input_long(scanner, "Entrez le numéro de la catégorie parmi celles citées ci-dessus :", authorizedIds);
        //On récupère la catégorie associée à ce numéro
        Category categoryToDel = categoryService.getCategoryById(idCategory)
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));

        //Demande de confirmation
        if (Functions.input_yes_no(scanner, "Êtes-vous sûr de vouloir supprimer cette catégorie ? ")){
            categoryService.deleteCategory(idCategory);
        }else{
            System.out.println("La catégorie n'a pas été supprimée.");
        }
    }

    /**
     * Fonction qui permet de gérer le sous menu de la gestion des catégories
     */
    public void gestionCategories(){
        System.out.println("Gestion des catégories");
        String[] sousmenu = {
                "Ajouter une catégorie",
                "Modifier une catégorie",
                "Supprimer une catégorie",
        };

        int choice_user = -1;
        while (choice_user != 0) {
            //On demande à l'utilisateur son choix par rapport au menu proposé
            choice_user = Functions.ask_user_choice(scanner, sousmenu, "Retour au menu précédent");
            switch(choice_user) {
                case 1:
                    addCategory();
                    break;
                case 2:
                    updateCategory();
                    break;
                case 3:
                    delCategory();
                    break;
                case 0:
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
                    //Afficher tous les articles
                    showAllArticles();
                    break;
                case 2:
                    //Afficher tous les articles avec pagination
                    showAllArticlesWithPagination();
                    break;
                case 3:
                    //Gestion des articles (ajouter, supprimer, modifier)
                    gestionArticles();
                    break;
                case 4:
                    //Gestion des catégories (ajouter, supprimer, modifier)
                    gestionCategories();
                    break;
                case 5:
                    //Afficher tous les articles d'une catégorie
                    showArticlesByCategory();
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
