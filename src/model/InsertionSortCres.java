package model;

public class InsertionSortCres {

	 public static void sort(int[] arr) {
	        sort(arr, false);
	    }

	    // crescente ou decrescente
	    public static void sort(int[] arr, boolean decrescente) {
	        for (int i = 1; i < arr.length; i++) {
	            int chave = arr[i];
	            int j = i - 1;

	            // condição muda conforme ordem
	            while (j >= 0 && (decrescente ? arr[j] < chave : arr[j] > chave)) {
	                arr[j + 1] = arr[j];
	                j--;
	            }
	            arr[j + 1] = chave;
	        }
	    }

}
