import java.util.*;

public class Main {
    public static void main(String[] args){
        System.out.println("Task 1");
        List<String> list = Arrays.asList("Яблоко", "Апельсин", "Яблоко");
        System.out.println(remoteDublicate(list));

        System.out.println("Task 2");
        countingTime();
        System.out.println("Task 3");
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list2 = Arrays.asList(3, 4, 5, 6, 7);
        comparisonLists(list1, list2);

    }

    public static List<String> remoteDublicate(List<String> list){
        ArrayList<String> result = new ArrayList<>();

        for(int i = 0; i < list.size(); i++){
            String element = list.get(i);

            boolean isDuplicate = false;
            for(int j = 0; j < result.size(); j++){
                if(result.get(j).equals(element)){
                    isDuplicate = true;
                    break;
                }
            }
            if(!isDuplicate){
                result.add(element);
            }

        }
        return result;

    }

    public static void countingTime(){
        List<Double> arraylist = new ArrayList<>();
        List<Double> linkedlist = new LinkedList<>();
        final int num = 1000000;
        final int randomNum = 100000;
        for(int i = 0; i < num; i++){
            arraylist.add(Math.random());
            linkedlist.add(Math.random());
        }

        long start = System.currentTimeMillis();

        for (int i = 0; i < randomNum; i++){
            arraylist.get((int) (Math.random() * (num - 1)));
        }
        long end = System.currentTimeMillis();
        System.out.println("Время ArrayList: " + (end - start) + " милисекунд");

        start = System.currentTimeMillis();
        for (int i = 0; i < randomNum; i++){
            linkedlist.get((int) (Math.random() * (num - 1)));
        }
        end = System.currentTimeMillis();
        System.out.println("Время LinkedList: " + (end - start) + " милисекунд");
        System.out.println("ArrayList хранит элементы в массиве и может найти любой элемент по индексу");
        System.out.println("LinkedList хранит элементы цепочкой, так чтобы достать до нужного элемента, " +
                "нужно пройтись по всей цепи");
    }

    public static void comparisonLists(List<Integer> list1, List<Integer> list2){
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < list1.size(); i++){
            Integer element = list1.get(i);

            boolean foundInList2 = false;
            for (int j = 0; j < list2.size(); j++) {
                if (element.equals(list2.get(j))) {
                    foundInList2 = true;
                    break;
                }
            }

            if (foundInList2) {
                boolean alreadyInResult = false;
                for (int k = 0; k < result.size(); k++) {
                    if (result.get(k).equals(element)) {
                        alreadyInResult = true;
                        break;
                    }
                }

                if (!alreadyInResult) {
                    result.add(element);
                }
            }
        }
        System.out.println(result);
    }
}

