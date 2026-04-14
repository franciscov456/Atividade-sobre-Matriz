/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matriz;
import java.util.Scanner;
/**
 *
 * @author 326136853
 */
public class Matriz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número de linhas (n): ");
        int n = sc.nextInt();

        System.out.print("Digite o número de colunas (m): ");
        int m = sc.nextInt();

        int[][] matriz = new int[n][m];

        // Leitura da matriz
        System.out.println("Digite os elementos da matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }

        // Criando a matriz transposta
        int[][] transposta = new int[m][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transposta[j][i] = matriz[i][j];
            }
        }

        // Exibindo a matriz original
        System.out.println("\nMatriz original:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        // Exibindo a matriz transposta
        System.out.println("\nMatriz transposta:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(transposta[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
    
}
