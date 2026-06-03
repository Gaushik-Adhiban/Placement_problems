import java.util.Scanner;
public class RightTriangleBottomRightContinuousNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

            System.out.print("Enter size: ");
            int rows = scanner.nextInt();
            int cols = rows;

        printPattern(rows, cols);
        scanner.close();
    }

    static void printPattern(int rows, int cols) {
        int count = 1;
        int totalRows = "rightBottomRight".equals("diamondTop") || "rightBottomRight".equals("hourglass") ? 2 * rows - 1 : rows;
        for (int i = 1; i <= totalRows; i++) {
            int leadingSpaces = leadingSpaces("rightBottomRight", rows, i);
            int items = itemCount("rightBottomRight", rows, cols, i);
            for (int s = 1; s <= leadingSpaces; s++) System.out.print("  ");
            for (int j = 1; j <= items; j++) {
                boolean border = isBorder("rightBottomRight", rows, cols, i, j, items);
                if (isHollow("RightTriangleBottomRightContinuousNumbers") && !border) {
                    System.out.print("  ");
                } else {
                    System.out.print(value("continuous", i, j, count) + " ");
                }
                if ("continuous".equals("continuous")) count++;
            }
            System.out.println();
        }
    }

    static int leadingSpaces(String shape, int rows, int i) {
        if (shape.equals("rightTopRight") || shape.equals("rightBottomRight")) return rows - itemCount(shape, rows, rows, i);
        if (shape.equals("pyramid")) return rows - i;
        if (shape.equals("invertedPyramid")) return i - 1;
        if (shape.equals("diamondTop")) return Math.abs(rows - i);
        if (shape.equals("hourglass")) return i <= rows ? i - 1 : 2 * rows - i - 1;
        return 0;
    }

    static int itemCount(String shape, int rows, int cols, int i) {
        if (shape.equals("rectangle")) return cols;
        if (shape.equals("rightTopLeft") || shape.equals("rightTopRight")) return i;
        if (shape.equals("rightBottomLeft") || shape.equals("rightBottomRight")) return rows - i + 1;
        if (shape.equals("pyramid")) return 2 * i - 1;
        if (shape.equals("invertedPyramid")) return 2 * (rows - i + 1) - 1;
        if (shape.equals("diamondTop")) return i <= rows ? 2 * i - 1 : 2 * (2 * rows - i) - 1;
        if (shape.equals("hourglass")) return i <= rows ? 2 * (rows - i + 1) - 1 : 2 * (i - rows) + 1;
        return rows;
    }

    static boolean isBorder(String shape, int rows, int cols, int i, int j, int items) {
        if (shape.equals("rectangle")) return i == 1 || i == rows || j == 1 || j == cols;
        if (shape.startsWith("right")) return j == 1 || j == items || i == 1 || i == rows;
        return j == 1 || j == items || i == 1 || i == rows || i == 2 * rows - 1;
    }

    static boolean isHollow(String title) {
        return title.toLowerCase().contains("hollow");
    }

    static String value(String content, int i, int j, int count) {
        if (content.equals("star")) return "*";
        if (content.equals("increasing")) return String.valueOf(j);
        if (content.equals("decreasing")) return String.valueOf(i + j - 1);
        if (content.equals("odd")) return String.valueOf(2 * j - 1);
        if (content.equals("even")) return String.valueOf(2 * j);
        if (content.equals("binary")) return String.valueOf((i + j) % 2);
        if (content.equals("alphabet")) return String.valueOf((char) ('A' + (j - 1) % 26));
        if (content.equals("row")) return String.valueOf(i);
        if (content.equals("continuous")) return String.valueOf(count);
        if (content.equals("symbols")) return j % 2 == 1 ? "*" : "#";
        if (content.equals("starsNumbers")) return j % 2 == 1 ? "*" : String.valueOf(j);
        return "*";
    }
}
