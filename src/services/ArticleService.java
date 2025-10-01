package services;

import models.Article;
import java.util.*;
import java.util.stream.Collectors;

public class ArticleService {
    private int id;
    private final Map<Integer, Article> articles;

    private final Map<String, Set<Integer>> invertedIndex;

    public ArticleService() {
        this.articles = new HashMap<>();
        this.id = 1;
        this.invertedIndex = new HashMap<>();
    }

    public Article addArticle(String name, String text, int categoryId) {
        Article article = new Article(id++, name, text, categoryId);

        articles.put(article.getId(), article);

        addToIndex(article);

        return article;
    }

    public List<Article> searchArticles(String name, int categoryId) {
        System.out.println("invertedIndex:" + invertedIndex);

        String[] words = name.split("\\s+");

        System.out.println(Arrays.toString(words));

        List<Set<Integer>> wordMatches = new ArrayList<>();

        for(String word : words) {
            String parsedWord = word.toLowerCase();

            if (invertedIndex.get(parsedWord) == null)
                    continue;

            wordMatches.add(invertedIndex.get(parsedWord));
        }

        // intersection of all word matches
        Set<Integer> intersection = wordMatches.get(0);

        for(int i = 1; i < wordMatches.size(); i++) {
            Set<Integer> currIds = wordMatches.get(i);

            for (Integer id : intersection) {
                if (currIds.contains(id))
                    continue;

                intersection.remove(id);
            }
        }

        List<Article> matchedArticles = new ArrayList<>();

        for(Integer id : intersection) {
            Article article = articles.get(id);

            if (article.getCatgeoryId() == categoryId)
                matchedArticles.add(articles.get(id));
        }

        return matchedArticles;
    }

    private void addToIndex(Article article) {
        String[] words = article.getName().split("\\s+");

        for(String word : words) {
            String parsedWord = word.toLowerCase();

            if (invertedIndex.get(parsedWord) == null) {
                invertedIndex.put(parsedWord, new HashSet<>());
            }

            invertedIndex.get(parsedWord).add(article.getId());
        }
    }
}
