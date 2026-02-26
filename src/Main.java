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
        System.out.println("Task 4");
        findCharDublicate("programming");

        System.out.println("Task 5");
        List<Integer> list3 = Arrays.asList(1, 2, 2, 2, 2, 5, 5, 5, 5, 6, 6);
        findTopThree(list3);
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
            arraylist.get((int) (Math.random() * num));
        }
        long end = System.currentTimeMillis();
        System.out.println("Время ArrayList: " + (end - start) + " милисекунд");

        start = System.currentTimeMillis();
        for (int i = 0; i < randomNum; i++){
            linkedlist.get((int) (Math.random() * num));
        }
        end = System.currentTimeMillis();
        System.out.println("Время LinkedList: " + (end - start) + " милисекунд");
        System.out.println("ArrayList хранит элементы в массиве и может найти любой элемент по индексу");
        System.out.println("LinkedList хранит элементы цепочкой, так чтобы достать до нужного элемента, " +
                "нужно пройтись по всей цепи");
    }

    public static void comparisonLists(List<Integer> list1, List<Integer> list2){
        Set<Integer> set1 = new HashSet<>(list1);
        Set<Integer> result = new HashSet<>();

        for(Integer num : list2){
            if(set1.contains(num)){
                result.add(num);
            }
        }

        System.out.println(result);
    }

    public static void findCharDublicate(String word){
        String lower = word.toLowerCase();

        Set<Character> set = new HashSet<>();

        Character firstDublicate = null;
        for(int i = 0; i < lower.length(); i++){
            char currentChar = lower.charAt(i);

            if (set.contains(currentChar)){
                firstDublicate = currentChar;
                break;
            }

            set.add(currentChar);
        }

        if(firstDublicate == null){
            System.out.println("Все символы уникальны");
        } else{
            int firstPosition = -1;
            for(int i = 0; i < lower.length(); i++){
                if(lower.charAt(i) == firstDublicate){
                    firstPosition = i;
                    break;
                }
            }
            System.out.println("Первый повторяющийся символ: " + firstDublicate + " с индексом: " + firstPosition );
        }
    }

    public static void findTopThree(List<Integer> list) {
        ArrayList<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            int num = list.get(i);

            boolean found = false;
            for (int j = 0; j < numbers.size(); j++) {
                if (numbers.get(j) == num) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                numbers.add(num);
            }
        }

        ArrayList<Integer> howMany = new ArrayList<>();

        for (int i = 0; i < numbers.size(); i++) {
            int number = numbers.get(i);
            int count = 0;

            for (int j = 0; j < list.size(); j++) {
                if (list.get(j) == number) {
                    count++;
                }
            }

            howMany.add(count);
        }

        ArrayList<Integer> nums = new ArrayList<>();
        ArrayList<Integer> counts = new ArrayList<>();

        for (int i = 0; i < numbers.size(); i++) {
            nums.add(numbers.get(i));
            counts.add(howMany.get(i));
        }

        int maxCount = -1;
        int maxNumber = -1;
        int maxIndex = -1;

        for (int i = 0; i < counts.size(); i++) {
            if (counts.get(i) > maxCount) {
                maxCount = counts.get(i);
                maxNumber = nums.get(i);
                maxIndex = i;
            }
        }

        System.out.println(list.toString());
        if (maxIndex != -1) {
            System.out.print(maxNumber +
                    " (" + maxCount + " раз ), ");

            nums.remove(maxIndex);
            counts.remove(maxIndex);
        }

        maxCount = -1;
        maxNumber = -1;
        maxIndex = -1;

        for (int i = 0; i < counts.size(); i++) {
            if (counts.get(i) > maxCount) {
                maxCount = counts.get(i);
                maxNumber = nums.get(i);
                maxIndex = i;
            }
        }

        if (maxIndex != -1) {
            System.out.print(maxNumber +
                    " (" + maxCount + " раз ), ");

            nums.remove(maxIndex);
            counts.remove(maxIndex);
        }

        maxCount = -1;
        maxNumber = -1;
        maxIndex = -1;

        for (int i = 0; i < counts.size(); i++) {
            if (counts.get(i) > maxCount) {
                maxCount = counts.get(i);
                maxNumber = nums.get(i);
                maxIndex = i;
            }
        }

        if (maxIndex != -1) {
            System.out.print(maxNumber +
                    " (" + maxCount + " раз)");
        }
    }
}

