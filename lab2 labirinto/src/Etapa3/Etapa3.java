package Etapa3;

public class Etapa3 {
    public boolean checkBrackets(Stack<Character> s1) {
        int cont = 0;
        int numElements = s1.numElements();

        for (int i = 0; i < numElements; i++) {
            char c = s1.pop();
            if (c == '(') cont++;
            else if (c == ')') cont--;

            if (cont < 0) return false;
        }
        return cont == 0;
    }
}
