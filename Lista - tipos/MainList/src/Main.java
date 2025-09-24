import Records.Carro;

import java.util.*;



public class Main {
    public static void main(String[] args) {

        // Lista padrão
        List<String> list = new ArrayList<>();
            list.add("Carla Souza");
            list.add("Carla Pereira");
            list.add("Elivelto");
            list.add("Vitoria");
            list.add("Lucas");
            list.add("Rebeca Cardoso");
            list.add("Rebeca Rodrigues");
            list.add("Vitor");



        System.out.println("List: " + list);

        //No metodo set os valores duplicados não são demonstrados, ou seja, valores repetidos são simplesmente ignorados;
        Set<String> setStrings = new HashSet<>();
        setStrings.add("Hello");
        setStrings.add("Priscila");
        setStrings.add("Priscila");

        System.out.println("Set: " + setStrings);

        //No método map é necessário configurar a chave e o valor
        Map<String,String> mapString = new HashMap();
        mapString.put("user: " , " Elivelto");
        mapString.put("root: ", " Teste");

        // Ao imprimir um valor, ele sempre trará o próximo valor daquele que você quer visualizar (user -> Elivelto)
        // Caso queira pegar um valor depois de "Elivelto" retornará NULL pois não há valor existente;
        System.out.println("Map: " + mapString.get("user: "));

        Queue<String> queue = new LinkedList<>();
        queue.add("Hello");
        queue.add("Elivelto");

        //O método poll demonstra o valor da primeira lista e depois apaga
        /*
        System.out.println("Queue: " + queue);
        System.out.println("Queue: " + queue.poll());
        System.out.println("Queue: " + queue);
        System.out.println("-------------------- ");*/

        //O método peek demonstra o valor da primeira lista sem apaga-lo
        System.out.println("Queue: " + queue);
        System.out.println("Queue: " + queue.peek());
        System.out.println("Queue: " + queue);


        //Criamos a classe Carro que é records e instanciamos ela na classe principal;
        //Como é records, não precisamos declarar método getAno,getModelo... ele já vem como default

        Carro sandero = new Carro("Sandero", "Preto",  2025, "ABC-123");
        System.out.println(sandero.modelo());

        //Essa variavel abaixo já não é permitida, pois não pode alterar o atributo de uma classe records
        /*sandero.ano = 2021*/

        //Stream API
        // REALIZAR OPERAÇÕES NAS NOSSAS COLLECTIONS (estrutura de dados)
        // filter, map, reduce , agregações
        //filter - filtra os elementos de uma coleção
        //map - transforma os elementos de uma coleção
        //reduce - reduz os elementos de uma coleção a um único elemento
        // agregações - soma, média, contagem etc


        List<String> carlas = list
                .stream()
                .filter(nome -> nome.startsWith("Carla"))
                .map(String::toUpperCase)
                .toList();
        System.out.println("Carlas: " + carlas);

        //Se incluirmos esse metodo abaixo ele irá reduzir os nomes iguais em uma unica string
        /*.reduce("",(a,b) -> a + b)*/

        // Para incluímos o código devera ser alterado para String conforme abaixo
        //String carlas = list
        //                .stream()
        //                .filter(nome -> nome.startsWith("Carla"))
        //                .map(String::toUpperCase)
        //                .reduce("",(a,b) -> a + b);
        //        System.out.println("Carlas: " + carlas);


    }
}