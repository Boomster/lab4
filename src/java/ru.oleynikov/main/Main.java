package main;

import box.Box;
import box.PointStart;
import storage.Storage;
import points.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        //1.1
        System.out.println("1.1");
        Box<Integer> boxint = new Box<>();
        boxint.setValue(3);
        System.out.println(boxint.getValue());
        System.out.println(boxint.getValue());
        System.out.println();


        //1.2
        System.out.println("1.2");
        Storage<Integer> sint = new Storage<>(null);
        System.out.println(sint.getValue().orElse(0));
        Storage<Integer> sint2 = new Storage<>(99);
        System.out.println(sint2.getValue().orElse(-1));
        Storage<String> sstring1 = new Storage<>(null);
        System.out.println(sstring1.getValue().orElse("default"));
        Storage<String> sstring2 = new Storage<>("hello");
        System.out.println(sstring2.getValue().orElse("hello world"));
        System.out.println();

        //2.3
        System.out.println("2.3");
        Box<Dot3> box3 = new Box<>();
        PointStart.pointStarter(box3, new Dot3(1, 2, 3));
        System.out.println(box3.getValue().toString());
        Box<Dot2> box2 = new Box<>();
        PointStart.pointStarter(box2, new Dot3(2,4,6));
        System.out.println(box2.getValue().toString());
        System.out.println();

        //3.1
        System.out.println("3.1");
        List<String> stringList1 = List.of("qwerty", "asdfg", "zx");
        List<Integer> lenList = CollectionManager.MyFunction(stringList1, s -> s.length());
        System.out.println(lenList);
        List<Integer> intList = List.of(1, -3, 7);
        List<Integer> posList = CollectionManager.MyFunction(intList, r -> {if (r < 0) return -r; else return r;});
        System.out.println(posList);
        List<List<Integer>> manyIntLists = List.of(List.of(-7, 13, 99), List.of(1000, 12, 76), List.of(69, 67, 14, 77, -1), List.of(-1, -9, -66));
        List<Integer> minList = CollectionManager.MyFunction(manyIntLists, l -> l.stream().min(Integer::compareTo).orElse(0));
        System.out.println(minList);
        System.out.println();
        //3.2
        System.out.println("3.2");
        System.out.println(CollectionManager.MyFilter(stringList1, s -> s.length() >= 3));
        List<Integer> resList2 = CollectionManager.MyFilter(intList, r -> r < 0);
        System.out.println(resList2);
        System.out.println(CollectionManager.MyFilter(manyIntLists, l -> l.stream().max(Integer::compareTo).orElse(0) <= 0));
        System.out.println();
        //3.3
        System.out.println("3.3");

        String resString1 = CollectionManager.MyReducer(stringList1,"", (tmp, t) -> tmp + t);
        System.out.println(resString1);
        System.out.println(CollectionManager.MyReducer(intList, 0, (tmp, i) -> tmp + i));
        System.out.println(CollectionManager.MyReducer(manyIntLists, new ArrayList<>(), (tmp, l) -> {tmp.add(l.size()); return tmp;}));
        List<String> tmp2 = null;
        String restmp2 = CollectionManager.MyReducer(tmp2, "none",(tmp, t) -> tmp + t);
        System.out.println(restmp2);
        System.out.println();
        //3.4
        System.out.println("3.4");
        List<List<Integer>> splitList = CollectionManager.MyCollector(intList,
                () -> List.of(new ArrayList<>(), new ArrayList<>()),
                (plist, number) -> {
                    if (number >= 0) plist.get(0).add(number);
                    else plist.get(1).add(number);
                });
        System.out.println(splitList);
        List<String> stringList2 = List.of("qwerty", "asdfg", "zx", "qw");
        Collection<List<String>> spllitbylength = CollectionManager.MyCollector(stringList2,
                () -> new HashMap<Integer, List<String>>(),
                (lenLists, word) ->
                        lenLists.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word)
        ).values();
        System.out.println(spllitbylength);
        List<String> stringList3 = List.of("qwerty", "asdfg", "qwerty", "zx");
        System.out.println(CollectionManager.MyCollector(stringList3,
                () -> new HashSet<String>(),
                (uniqueList, word) ->
                        uniqueList.add(word)
        ));
        System.out.println();
    }
}
