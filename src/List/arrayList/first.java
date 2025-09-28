package List.arrayList;

import java.util.ArrayList;

public class first {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>(7);
        arrayList.add(44);
        arrayList.add(50);
        arrayList.add(99);
        for (int i = 0; i < arrayList.size(); i++) {
            System.out.println(arrayList.get(i));

        }
        for (int x :arrayList ){
            System.out.println(x);
        }
    }
}
