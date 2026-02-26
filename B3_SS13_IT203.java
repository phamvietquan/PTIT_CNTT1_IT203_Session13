import java.util.ArrayList;
import java.util.List;

public class B3_SS13_IT203 {
    public static <T> List<T> findCommonPatients(List<T> listA, List<T> listB) {

        List<T> result = new ArrayList<>();

        for (T item : listA) {
            if (listB.contains(item) && !result.contains(item)) {
                result.add(item);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        List<Integer> khoaNoi_ID = new ArrayList<>();
        khoaNoi_ID.add(101);
        khoaNoi_ID.add(102);
        khoaNoi_ID.add(105);

        List<Integer> khoaNgoai_ID = new ArrayList<>();
        khoaNgoai_ID.add(102);
        khoaNgoai_ID.add(105);
        khoaNgoai_ID.add(108);

        System.out.println("Test Case 1 Output: " +
                findCommonPatients(khoaNoi_ID, khoaNgoai_ID));


        List<String> khoaNoi_BHYT = new ArrayList<>();
        khoaNoi_BHYT.add("DN01");
        khoaNoi_BHYT.add("DN02");
        khoaNoi_BHYT.add("DN03");

        List<String> khoaNgoai_BHYT = new ArrayList<>();
        khoaNgoai_BHYT.add("DN02");
        khoaNgoai_BHYT.add("DN04");

        System.out.println("Test Case 2 Output: " +
                findCommonPatients(khoaNoi_BHYT, khoaNgoai_BHYT));
    }
}
