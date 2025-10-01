import models.Category;
import services.ArticleService;
import services.CategoryService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CategoryService categoryService = new CategoryService();

        Category techCategory = categoryService.addCategory("Tech");
        Category businessCategory = categoryService.addCategory("Business");

        ArticleService articleService = new ArticleService();

        articleService.addArticle("Deep understanding of Neural Networks and Reinforcement Learning", "some text", techCategory.getId());
        articleService.addArticle("A Beginner’s Guide to Machine Learning Models", "some text", techCategory.getId());

        System.out.println(articleService.searchArticles("deep learning", techCategory.getId()));
    }
}

/**
 * inverted map<String, Set<Integer>>
 *
 * deep - 1
 * learning - 1, 2
 * and - 1
 * maths - 1, 2
 * science - 2
 * tech - 3
 * ideas - 3
 *
 * // O(n - num articles)
 * // O(s - num of qualifying articles)
 *
 * // O(w - num of words in article name)
 *
 * [("Deep learning and maths", "Tech"), ("Maths & science learning", "Academic"), "Tech Ideas"]
 * search: maths learning, "Tech"
 *
 * category(id, name)
 * article(id, name, text, categoryId)
 *
 * ArticleService - List<Article>
 *     addArticle(categoryId)
 *     searchArticles(String input, Category name)
 *
 * CategoryService - List<Catgeory>
 * - addCategory
 * - getCategory
 */