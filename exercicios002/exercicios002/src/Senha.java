import java.util.Random;
import java.util.Vector;

public class Senha {

    Vector<Character> ListaCaracteres = new Vector<Character>();
    Random random = new Random();

    public String GeraSenha() {
        String senha = "";
        for (int i = 0; i < 8; i++) {
            char letra = (char) (33 + random.nextInt(94));
            ListaCaracteres.add(letra);
        }
        for (Character caracter : ListaCaracteres){
            senha += caracter;
        }
        return senha;
    }

    public void ImprimeSenha(){
        System.out.println("Senha gerada: " + GeraSenha());
    }
}