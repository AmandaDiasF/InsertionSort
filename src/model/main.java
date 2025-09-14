package model;

import java.util.Arrays;
import model.InsertionSortCres;
public class main {

	 public static void main(String[] args) {
	        int[] numeros1 = {5, 2, 9, 1, 7};
	        InsertionSortCres.sort(numeros1); // crescente
	        System.out.println("Crescente: " + Arrays.toString(numeros1));

	        int[] numeros2 = {5, 2, 9, 1, 7};
	        InsertionSortCres.sort(numeros2, true); // decrescente
	        System.out.println("Decrescente: " + Arrays.toString(numeros2));
	    }

}
