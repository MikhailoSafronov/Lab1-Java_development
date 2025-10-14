public class Main {
    public static void main(String[] args) {

        final int SIZE = 9;
        final int a = 3;

        float[][] B = new float[SIZE][SIZE];
        float[][] C = new float[SIZE][SIZE];

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                B[i][j] = (float) (Math.random() * 10);
            }
        }

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                C[i][j] = B[i][j] * a;
            }
        }

        System.out.println("Матриця B:");
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.printf("%6.3f ", B[i][j]);
            }
            System.out.println();
        }

        System.out.println("\nМатриця C = B * " + a + ":");
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.printf("%6.3f ", C[i][j]);
            }
            System.out.println();
        }

        System.out.println("\nСуми та середні значення по стовпцях:");
        for (int col = 0; col < SIZE; col++) {
            double suma = 0;
            for (int row = 0; row < SIZE; row++) {
                suma += C[row][col];
            }
            double average = suma / SIZE;
            System.out.printf("Стовпець %d: сума = %.3f, середнє = %.3f%n", col + 1, suma, average);
        }
    }
}
