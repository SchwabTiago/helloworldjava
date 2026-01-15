public class Main {
    public static void main(String[] args) {

        char[] alfabeto = {
                'a','b','c','d','e','f','g','h','i','j','k','l','m',
                'n','o','p','q','r','s','t','u','v','w','x','y','z',' '
        };

        char[] palavra = {'h','e','l','l','o',' ','w','o','r','l','d'};

        int indicePalavra = 0;

        while (indicePalavra < palavra.length) {
            for (char c : alfabeto) {
                if (c == palavra[indicePalavra]) {
                    System.out.print(c);
                    indicePalavra++;
                    break;
                }
            }
        }
    }
}
