/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repasoparcial2;

import java.util.Scanner;

/**
 *
 * @author juanh
 */
public class Repasoparcial2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int opc;
        Scanner lector=new Scanner (System.in);
        do{
        System.out.println("+++++++++CALCULADORA DE MATRICES+++++");
        System.out.println("1. (2A + 3B)");
        System.out.println("2. A + (B + C)");
        System.out.println("3. (A - B)");
        System.out.println("4. (3C - 5A)");
        System.out.println("5. (A - C) + (3B - 4A)");
        System.out.println("6. Salir");
        opc=lector.nextInt();
        switch (opc){
            case 1: {
                opcion1();
                break;
            }
            case 2: {
                opcion2();
                break;
            }
            case 3: {
                opcion3();
                break;
            }
            case 4: {
                opcion4();
                break;
            }
            case 5: {
                opcion5();
                break;
            }
            case 6: {
                System.out.println("opc 6");
                break;
            }
        }
        }while (opc!=6);
          
    }
 
public static void opcion1(){
    int [][] A = new int [3][1];
    int [][] B = new int [3][1];
    int [][] R = new int [3][1];
    int i,j;
    Scanner lector=new Scanner (System.in);
    System.out.println("Ingrese los valores de A");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            A[i][j]=lector.nextInt();
        }
    }
    System.out.println("Ingrese los valores de B");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            B[i][j]=lector.nextInt();
        }
    }
    System.out.println("El resultado es:");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            R[i][j]=2*A[i][j] + 3*B[i][j];
            System.out.print("|"+R[i][j]+"|");
        }
        System.out.println("");
    }
} 
public static void opcion2(){
    int [][] A = new int [3][1];
    int [][] B = new int [3][1];
    int [][] C = new int [3][1];
    int [][] R = new int [3][1];
    int i,j;
    Scanner lector=new Scanner (System.in);
    System.out.println("Ingrese los valores de A");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            A[i][j]=lector.nextInt();
        }
    }
    System.out.println("Ingrese los valores de B");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            B[i][j]=lector.nextInt();
        }
    }
    System.out.println("Ingrese los valores de C");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            C[i][j]=lector.nextInt();
        }
    }
    System.out.println("El resultado es:");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            R[i][j]=A[i][j]+(B[i][j] + C[i][j]);
            System.out.print("|"+R[i][j]+"|");
        }
        System.out.println("");
    }
}
public static void opcion3(){
    int [][] A = new int [3][1];
    int [][] B = new int [3][1];
    int [][] R = new int [3][1];
    int i,j;
    Scanner lector=new Scanner (System.in);
    System.out.println("Ingrese los valores de A");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            A[i][j]=lector.nextInt();
        }
    }
    System.out.println("Ingrese los valores de B");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            B[i][j]=lector.nextInt();
        }
    }
    System.out.println("El resultado es:");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            R[i][j]=A[i][j] - B[i][j];
            System.out.print("|"+R[i][j]+"|");
        }
        System.out.println("");
    }
}
public static void opcion4(){
    int [][] A = new int [3][1];
    int [][] C = new int [3][1];
    int [][] R = new int [3][1];
    int i,j;
    Scanner lector=new Scanner (System.in);
    System.out.println("Ingrese los valores de A");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            A[i][j]=lector.nextInt();
        }
    }
    System.out.println("Ingrese los valores de C");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            C[i][j]=lector.nextInt();
        }
    }
    System.out.println("El resultado es:");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            R[i][j]=3*C[i][j] - 5*A[i][j];
            System.out.print("|"+R[i][j]+"|");
        }
        System.out.println("");
    }
}
public static void opcion5(){
    int [][] A = new int [3][1];
    int [][] B = new int [3][1];
    int [][] C = new int [3][1];
    int [][] R = new int [3][1];
    int i,j;
    Scanner lector=new Scanner (System.in);
    System.out.println("Ingrese los valores de A");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            A[i][j]=lector.nextInt();
        }
    }
    System.out.println("Ingrese los valores de B");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            B[i][j]=lector.nextInt();
        }
    }
    System.out.println("Ingrese los valores de C");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            C[i][j]=lector.nextInt();
        }
    }
    System.out.println("El resultado es:");
    for (i=0;i<3;i++){
        for (j=0;j<1;j++){
            R[i][j]=(A[i][j] - C[i][j]) + (3*B[i][j] - 4*A[i][j]);
            System.out.print("|"+R[i][j]+"|");
        }
        System.out.println("");
    }
}
}