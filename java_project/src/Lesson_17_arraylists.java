import java.util.ArrayList;

public class Lesson_17_arraylists {
    public static void main(String[] args) {
        // The type of data held by the ArrayList should be typed in the <>
        ArrayList<String> stringsList = new ArrayList<>();
        // Data can be added to the end of the list with .add()
        stringsList.add("Hello");
        stringsList.add("World");
        stringsList.add("!!!");
        for (int i = 0; i < stringsList.size(); i++) {
            // Data from location i in the list can be retrieved with .get(i)
            System.out.println(stringsList.get(i));
        }

    }
}
