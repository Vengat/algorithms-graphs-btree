import org.testng.annotations.Test;
import static org.testng.Assert.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KSumTest {
    @Test
    public void testGenerateAllCombinations() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        Integer target = 5;
        ArrayList<ArrayList<Integer>> expected = new ArrayList<>();
        expected.add(new ArrayList<>(Arrays.asList(1, 4)));
        expected.add(new ArrayList<>(Arrays.asList(2, 3)));
        expected.add(new ArrayList<>(Arrays.asList(5)));

        ArrayList<ArrayList<Integer>> result = KSum.generate_all_combinations(arr, target);

        assertEquals(result, expected);
    }

    @Test
    public void testThreeSum() {
        int[] nums = { 1, 0, -1, 2, -2 };
        int target = 0;
        List<List<Integer>> expected = new ArrayList<>();
        expected.add(Arrays.asList(-2, 0, 2));
        expected.add(Arrays.asList(-1, 0, 1));

        List<List<Integer>> result = KSum.threeSum(nums, target);

        assertEquals(result, expected);
    }

    @Test
    public void testKSum() {
        int[] nums = { 1, 2, 3, 4, 5 };
        int target = 7;
        int k = 3;
        List<List<Integer>> expected = new ArrayList<>();
        expected.add(Arrays.asList(1, 2, 4));
        expected.add(Arrays.asList(1, 3, 3));
        expected.add(Arrays.asList(2, 2, 3));

        List<List<Integer>> result = KSum.kSum(nums, target, k);

        assertEquals(result, expected);
    }
}