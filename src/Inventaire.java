import java.util.Map;

public class Inventaire {

  static final Map<String, String> ARTICLES = Map.of("A1", "Clavier", "B2", "Souris");

  static String chercher(String code) {
    return ARTICLES.getOrDefault(code, "Article inconnu");
  }

  public static void main(String[] args) {
    System.out.println("Inventaire : " + ARTICLES.size() + " articles");
  }
}
