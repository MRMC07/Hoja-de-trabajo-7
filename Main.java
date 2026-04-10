import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        BinaryTree<Association<String, String>> tree = new BinaryTree<>();

        Scanner sc = new Scanner(new File("diccionario.txt"));

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            line = line.replace("(", "").replace(")", "");
            String[] p = line.split(",");

            String fr = p[0].trim().toLowerCase();
            String es = p[1].trim().toLowerCase();

            Association<String, String> a = new Association<>(fr, es);
            tree.insert(a);
        }

        sc.close();

        // inorder (lo pide el enunciado)
        tree.inorder();

        System.out.println("---- Traduccion ----");

        Scanner sc2 = new Scanner(new File("texto.txt"));

        while (sc2.hasNext()) {
            String word = sc2.next();
            String clean = word.toLowerCase().replaceAll("[^a-z]", "");

            String res = tree.search(clean);

            if (res == null) {
                System.out.print("*" + word + "* ");
            } else {
                System.out.print(res + " ");
            }
        }

        sc2.close();
    }
}