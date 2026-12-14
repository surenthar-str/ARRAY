import java.util.Arrays;

public class Main {
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {
        Object[][] sheet1 = {
                {"Name", "Age"},
                {"Ravi", 20},
                {"Marks", new Object[]{90, 95}}
        };
        Object[][] sheet2 = {
                {"Name", "Age"},
                {"Ravi", 20},
                {"Marks", new Object[]{90, 95}}
        };

        System.out.println("Sheets equal: " + areSheetsEqual(sheet1, sheet2));
        System.out.println("Sheet 1 digest: " + sheetDigest(sheet1));
        System.out.println("Sheet 2 digest: " + sheetDigest(sheet2));
        System.out.println("Digests equal: " +
                (sheetDigest(sheet1) == sheetDigest(sheet2)));
    }
}
