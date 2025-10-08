import java.util.* ; 

public class jroughwork{
    public static Scanner scanner = new Scanner(System.in) ; 
    public static void main(String[] args) {
        arrayPrinter(insertionSort(arrayInput()));
        scanner.close() ; 
    }

    public static int[] arrayInput() {
        System.out.println("Enter the size of the array:");
        int size = scanner.nextInt() ; 
        int[] arr = new int[size] ; 
        System.out.println("Enter the elements: ");
        for (int i = 0 ; i < size ; i++) {
            arr[i] = scanner.nextInt() ; 
        }
        return arr ; 
    }

    public static void arrayPrinter(int [] arr) {
        for (int i = 0 ; i < arr.length ; i++) {
            System.out.printf("%d " , arr[i]) ; 
        }
    }

    public static int[] bubbleSort( int [] arr) {
        for (int i = 0 ; i < arr.length - 1 ; i++) {
            boolean swapped = false ; 
            for (int j = 0 ; j < arr.length - i - 1 ; j++) {
                if (arr[j] > arr[j+1]) {
                    swapped = true ; 
                    int temp = arr[j] ; 
                    arr[j] = arr[j+1] ; 
                    arr[j+1] = temp ; 
                }
            }
            if (swapped == false) {
                break ; 
            }
        }
        return arr ; 
    }

    public static int[] selectionSort( int [] arr) {
        for (int i = 0 ; i < arr.length - 1 ; i++) {
            int minInd = i ; 
            for (int j = i+1 ; j < arr.length ; j++ ) {
                if (arr[minInd] > arr[j]) {
                    minInd = j ; 
                }
            }
            if (minInd != i) {
                int temp = arr[i] ; 
                arr[i] = arr[minInd] ; 
                arr[minInd] = temp ; 
            }
        }
        return arr ; 
    }

    public static int[] insertionSort(int [] arr) {
        for (int i = 1 ; i < arr.length ; i++) {
            int key = arr[i] ; 
            int j = i - 1 ; 
            
            while (j >= 0 && arr[j] > key) {
                arr[j+1] = arr[j] ; 
                j-- ; 
            } 

            arr[j+1] = key ; 
        }
        return arr ; 
    }
}