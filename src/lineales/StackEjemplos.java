package lineales;

import java.util.Stack;

import models.Persona;

public class StackEjemplos {
    public StackEjemplos() {
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEJemplo4();
        
    }

    private void runEJemplo4() {
    System.out.println("\nE4 -> validador");

    String c = "(()[]";
    Stack<Character> s = new Stack<Character>();
    boolean valido = true;

    for (char I : c.toCharArray()) {
        if (I == '(' || I == '[' || I == '{') {
            s.push(I);
        } else if (I == ')' || I == ']' || I == '}') {
            if (s.isEmpty()) {
                valido = false;
                break;
            }
            
            char u = s.pop();
            if ((I == ')' && u != '(') || (I == ']' && u != '[') || (I == '}' && u != '{')) {
                valido = false;
                break;
            }
        }
    }

    if (!s.isEmpty()) {
        valido = false;
    }

    System.out.println("¿Es válido?: " + valido);
}

    private void runEjemplo3() {
        System.out.println("\nE3 -> Stack de objetos");
        Stack<Persona> stack = new Stack<>();
        stack.push(new Persona(1,"Juan",20));
        stack.push(new Persona(2,"Maria",22));
        stack.push(new Persona(3,"Ana",24));
        stack.push(new Persona(4,"Pedro",25));
        stack.push(new Persona(5,"Luis",30));

        System.out.println("Pila\t " + stack);
        Persona p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Persona p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamaño\\\\t"+ stack.size());
        }

    private void runEjemplo2() {
        Stack<Integer> stack = new Stack <>();
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamanio\t" + stack.size());
        System.out.println("TOpe\t" +  stack.peek());
        System.out.println("Tamaño\t" +  stack.size());
        System.out.println("Tope\t" +  stack.pop());
        System.out.println("Tamaño\t" +  stack.size());
        System.out.println("Pila\t" +  stack);

        
        
    }

    private void runEjemplo1() {
        System.out.println("E1 - Stack con arreglo");
        int [] stack = new int [5];
        int size = 0;
        stack[size ++] = 10;
        stack[size ++] = 20;
        stack[size ++] = 30;

        //peek
        System.out.println("top;" + stack[size -1]);
        
        //pop
        int value = stack[--size];
        System.out.println("Saque " + value );
        System.out.println("New Top -> " + stack[size -1] );
        System.out.println("Tamanio-> " + size);
        System.out.println("Tamanio ->" + stack.length);
        
    }
}
