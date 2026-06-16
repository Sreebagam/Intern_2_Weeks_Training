package Day_4;

public class PascalsTriangle {

    public void printPascalsTriangle(int rows) {

        int[] row = {1};

        for (int i = 0; i < rows; i++) {

            // Print current row
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();

            // Create next row
            int[] nextRow = new int[row.length + 1];

            nextRow[0] = 1;
            nextRow[nextRow.length - 1] = 1;

            for (int j = 1; j < nextRow.length - 1; j++) {
                nextRow[j] = row[j - 1] + row[j];
            }

            row = nextRow;
        }
    }

    public static void main(String[] args) {

        PascalsTriangle pt = new PascalsTriangle();

        pt.printPascalsTriangle(6);
    }
}