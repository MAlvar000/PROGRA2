public class AnalizadorCaracteres {
    public static void main (String[] args){
        String frase = "Progamación en Java en 2026"; 

        int mayusculas = 0;
        int minusculas = 0;
        int digitos = 0;

        System.out.println("Analizando: " + frase);

        for(int i = 0; i < frase.length(); i++){
            char actual = frase.charAt(i);

            if(actual>='A' && actual <= 'Z'){
                mayusculas ++;
            }
            if(actual>='a' && actual <='z'){
                minusculas ++;
            }
            if(actual >='0' && actual <='9'){
                digitos ++;
            }
        }

        System.out.println("------------------------");
        System.out.println("Mayusculas encontradas: " + mayusculas);
        System.out.println("Minusculas encontradas: " + minusculas);
        System.out.println("Digitos encontrados: " + digitos);
    }
}
