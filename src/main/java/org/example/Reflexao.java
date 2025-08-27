package org.example;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Reflexao {
    public void reflexao(Object objeto) {
        if(objeto == null){
            System.out.println("Objeto fornecido é nulo");
            return;
        }
        Class <?> classeAtual = objeto.getClass();

        System.out.println("Iniciando análise para o objeto da classe " + classeAtual.getSimpleName());

        while (classeAtual != null && classeAtual != Object.class) {
            System.out.println("\nAnalisando a classe " + classeAtual.getName() + "\n");

            listarAtributosDeclarados(classeAtual);
            System.out.println("\n");
            listarMetodosDeclarados(classeAtual);

            classeAtual = classeAtual.getSuperclass();

            System.out.println("\n");
            System.out.println("Análise concluída");
            System.out.println("----------------------------------------------------------------");

        }

    }

    private void listarAtributosDeclarados(Class<?> classe) {
        System.out.println("Listando atributos da classe " + classe.getSimpleName());
        Field[] atributos = classe.getDeclaredFields();
        if(atributos.length == 0){
            System.out.println("Nenhum atributo declarado nessa classe");
        } else {
            for (Field atributo : atributos) {
                System.out.println("\t" + atributo.getName() + " Tipo: " + atributo.getType().getSimpleName());
            }
        }
    }

    private void listarMetodosDeclarados(Class<?> classe) {
        System.out.println("Listando métodos declarados da classe " + classe.getSimpleName());
        Method[] metodos = classe.getDeclaredMethods();
        if(metodos.length == 0){
            System.out.println("Nenhum método declarado nessa classe");
        } else {
            for (Method metodo : metodos) {
                System.out.println("\t" + metodo.getName() + "()");
            }
        }
    }
}
