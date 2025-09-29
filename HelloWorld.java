import java.util.ArrayList;
import java.util.List;

public class HelloWorld {

    /**
     * This is the main method which serves as the entry point for the Java
     * application.
     * It prints "Hello, World!" to the console.
     *
     * @param args Command line arguments (not used in this example).
     */
    public static void main(String[] args) {

        // // Print a greeting message to the con
        // boolean result = isPalindrome( "racecakkkkr");
        // if (result) {
        // System.out.println("The string is a palindrome.");
        // } else {
        // System.out.println("The string is not a palindrome.");
        // }

        // int f = fibonacci(10); // Example usage of the fibonacci method
        // System.out.println("Fibonacci of 10: " + f);

        //BinarySearch(new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9 }, 5); // Example usage of BinarySearch
       // System.out.println(BinarySearch(new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9 }, 9));    

        // Example usage of reverseString
        // String original = "Hello, World!";
        // String reversed = reverseString(original);
        // System.out.println("Original: " + original);
        // System.out.println("Reversed: " + reversed);
        // // Example usage of reverseStringUsingStringBuilder
        // String reversedUsingBuilder = reverseStringUsingStringBuilder(original);
        // System.out.println("Reversed using StringBuilder: " + reversedUsingBuilder);

        isPalindrome(null); // Example usage of isPalindrome with null input
        isPalindrome(""); // Example usage of isPalindrome with empty string input  
        isPalindrome("racecar"); // Example usage of isPalindrome with a palindrome input
        isPalindrome("hello"); // Example usage of isPalindrome with a non-palindrome input
    }

    // Metode ini memeriksa apakah sebuah string merupakan palindrom.
    // Palindrom adalah string yang dibaca sama dari depan maupun belakang.
    // Mengembalikan true jika string adalah palindrom, false jika tidak.
    // Metode ini menggunakan dua pointer, satu dari awal dan satu dari akhir string,
    // lalu membandingkan karakter pada posisi tersebut.
    // Jika semua karakter cocok, string adalah palindrom.
    // Jika ada karakter yang tidak cocok, mengembalikan false.
    // Metode ini menangani string null dan kosong dengan mengembalikan false.
    // Kompleksitas waktu metode ini adalah O(n), di mana n adalah panjang string,
    // dan kompleksitas ruang O(1) karena hanya menggunakan beberapa variabel pointer.
    // Metode ini sensitif terhadap huruf besar/kecil dan tidak mengabaikan spasi atau tanda baca.
    // Untuk membuatnya tidak sensitif huruf besar/kecil atau mengabaikan spasi/tanda baca,
    // diperlukan pra-pemrosesan tambahan, misalnya mengubah ke huruf kecil dan menghapus karakter non-alfanumerik sebelum pengecekan.

    private static boolean isPalindrome(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Metode ini memeriksa apakah dua string merupakan anagram satu sama lain.
    // Mengembalikan true jika keduanya adalah anagram, false jika tidak.
    // Anagram adalah kata atau frasa yang dibentuk dengan mengacak huruf dari kata atau frasa lain,
    // biasanya menggunakan semua huruf aslinya tepat satu kali.
    // Metode ini pertama-tama memeriksa apakah string bernilai null atau memiliki panjang yang berbeda.
    // Jika ya, langsung mengembalikan false.
    // Kemudian metode ini menghitung kemunculan setiap karakter pada kedua string menggunakan array berukuran 256 (untuk karakter ASCII).
    // Menginkrementasi jumlah karakter untuk setiap karakter pada string pertama dan mendekrementasi untuk setiap
    // karakter pada string kedua.
    // Jika ada jumlah karakter yang menjadi kurang dari nol, berarti string kedua memiliki lebih banyak karakter tersebut
    // dibandingkan string pertama, sehingga mengembalikan false.
    // Jika semua jumlah karakter nol setelah memproses kedua string, maka keduanya adalah anagram dan
    // metode mengembalikan true.
    private static boolean isAnagram(String str1, String str2) {
        if (str1 == null || str2 == null || str1.length() != str2.length()) {
            return false;
        }
        int[] charCount = new int[256]; // Assuming ASCII characters
        for (char c : str1.toCharArray()) {
            charCount[c]++;
        }
        for (char c : str2.toCharArray()) {
            charCount[c]--;
            if (charCount[c] < 0) {
                return false;
            }
        }
        return true;
    }

    // Metode ini membalikkan string yang diberikan dan mengembalikan string yang sudah dibalik.
    // Jika string input bernilai null, metode ini akan mengembalikan null.
    // Metode ini melakukan iterasi pada string dari akhir ke awal,
    // menambahkan setiap karakter ke string baru.
    // Pendekatan ini memiliki kompleksitas waktu O(n) dan kompleksitas ruang O(n),
    // di mana n adalah panjang string input.
    // Ini adalah cara sederhana dan efisien untuk membalikkan string di Java.
    // Catatan: Metode ini menggunakan konkatenasi string, yang bisa kurang efisien untuk
    // string berukuran besar. Untuk performa yang lebih baik, pertimbangkan menggunakan StringBuilder.
    // Namun, untuk tujuan edukasi, implementasi ini menunjukkan konsep dasar pembalikan string.

    // Metode ini membalikkan string yang diberikan menggunakan StringBuilder.
    // StringBuilder adalah kelas yang memungkinkan manipulasi string yang lebih efisien.
    private static String reverseStringUsingStringBuilder(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder reversed = new StringBuilder(str);
        return reversed.reverse().toString();
    }
    // Metode ini membalikkan string yang diberikan dengan cara iteratif.
    private static String reverseString(String str) {
        if (str == null) {
            return null;
        }
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        return reversed;
    }

    // Metode ini melakukan pencarian biner pada array yang sudah diurutkan untuk menemukan indeks elemen target.
    // Metode ini mengembalikan indeks target jika ditemukan, atau pesan yang menunjukkan bahwa elemen
    // tidak ditemukan dalam array.
    // Metode ini mengasumsikan bahwa array input diurutkan secara menaik.
    // Pencarian biner memiliki kompleksitas waktu O(log n) dan kompleksitas ruang O(1).
    // Algoritma ini bekerja dengan membagi interval pencarian menjadi dua secara berulang.
    // Jika elemen target lebih kecil dari elemen tengah, pencarian dipersempit ke bagian kiri.
    // Jika elemen target lebih besar dari elemen tengah, pencarian dipersempit ke bagian kanan.
    // Proses ini berlanjut hingga elemen target ditemukan atau interval pencarian habis.

    private static String BinarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        // Perform binary search to find the target element in the sorted array
        
        while (left <= right) {
            // Calculate the middle index to avoid overflow
            // and check if the target is at that index
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return "Element found at index: " + mid;
            } else if (arr[mid] < target) { // If target is greater, ignore left half
                left = mid + 1;
            } else {
                right = mid - 1; // If target is smaller, ignore right half
            }
        }
        return "Element not found";
    }

    // Metode ini mencari jalur terpendek dalam sebuah graf yang direpresentasikan oleh matriks ketetanggaan.
    // Metode ini mengembalikan panjang jalur terpendek dari titik awal ke titik akhir.
    // Graf direpresentasikan sebagai array 2D di mana graph[i][j] adalah bobot dari sisi dari simpul i ke simpul j.
    // Metode ini menggunakan algoritma Dijkstra untuk menemukan jalur terpendek.
    // Jika tidak ada jalur yang tersedia, metode ini mengembalikan -1.
    // Graf diasumsikan berarah dan berbobot.
    // Parameter start dan end adalah indeks dari simpul awal dan simpul akhir.
    // Metode ini menginisialisasi jarak ke semua simpul sebagai tak hingga, kecuali simpul awal yang di-set ke 0.
    // Menggunakan array boolean untuk melacak simpul yang sudah dikunjungi.
    private static int shortestPath(int[][] graph, int start, int end) {
        // Implement Dijkstra's algorithm or any other shortest path algorithm
        // This is a placeholder for the actual implementation
        int n = graph.length;
        boolean[] visited = new boolean[n];
        int[] distance = new int[n];
        // Inisialisasi jarak ke semua simpul sebagai tak hingga dan array visited
        for (int i = 0; i < n; i++) {
            distance[i] = Integer.MAX_VALUE; // Initialize distances to infinity
        }
        distance[start] = 0; // Distance from start to itself is 0
        for (int i = 0; i < n - 1; i++) {
            int minIndex = -1;
            int minDistance = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                if (!visited[j] && distance[j] < minDistance) {
                    minDistance = distance[j];
                    minIndex = j;
                }
            }
            if (minIndex == -1) {
                break; // No more reachable nodes
            }
            visited[minIndex] = true; // Mark the node as visited
            for (int j = 0; j < n; j++) {
                if (graph[minIndex][j] != 0 && !visited[j]) { // Check for edges
                    int newDist = distance[minIndex] + graph[minIndex][j];
                    if (newDist < distance[j]) {
                        distance[j] = newDist; // Update distance if found a shorter path
                    }
                }
            }
        }
        return -1; // Return -1 if no path found
    }

    // Metode ini menghitung faktorial dari sebuah bilangan bulat non-negatif n.
    // Mengembalikan nilai faktorial sebagai integer.
    // Jika n negatif, akan melempar IllegalArgumentException.
    // Faktorial dari sebuah angka n adalah hasil perkalian semua bilangan bulat positif dari 1 hingga n.
    // Contohnya, faktorial(5) = 5 * 4 * 3 * 2 * 1 = 120.
    // Metode ini menggunakan pendekatan iteratif untuk menghitung faktorial.
    private static int factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative numbers do not have a factorial.");
        }
        if (n == 0 || n == 1) {
            return 1; // Base case: factorial of 0 or 1 is 1
        }
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i; // Multiply result by each number from 2 to n
        }
        return result; // Return the computed factorial
    }

    // Metode ini mengembalikan deret Fibonacci sebagai string.
    // Deret Fibonacci adalah deret angka di mana setiap angka adalah jumlah dari dua angka sebelumnya.
    // Deret dimulai dari 0 dan 1, sehingga deretnya adalah:    
    // 0, 1, 1, 2, 3, 5, 8, 13, ...
    // Metode ini menerima parameter n yang menentukan jumlah angka Fibonacci yang akan dikembalikan
    // dalam bentuk string.
    // Jika n negatif, melempar IllegalArgumentException.

    private String fibonaciToString(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative numbers are not allowed.");
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(fibonacciRecursive(i)).append(" "); // Append Fibonacci numbers to the string
        }
        return sb.toString().trim(); // Return the string of Fibonacci numbers
    }
    // Metode ini menghitung angka Fibonacci ke-n menggunakan pendekatan rekursif.
    // Angka Fibonacci didefinisikan sebagai berikut:
    private static int fibonacciRecursive(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative numbers are not allowed.");
        }
        if (n == 0) {
            return 0; // Base case: Fibonacci of 0 is 0
        }
        if (n == 1 || n == 2) {
            return 1; // Base case: Fibonacci of 1 and 2 is 1
        }
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2); // Recursive call
    }

    // Loop untuk menghitung angka Fibonacci dari 3 hingga n
    // Loop ini secara iteratif menghitung angka-angka Fibonacci sampai n.
    // Menggunakan dua variabel untuk menyimpan dua angka Fibonacci terakhir dan
    // memperbaruinya di setiap iterasi
    // Loop berjalan dari 3 hingga n, menghitung angka Fibonacci berikutnya sebagai
    // jumlah dari dua angka sebelumnya.
    // Pendekatan ini memiliki kompleksitas waktu O(n) dan kompleksitas ruang O(1).
    // Ini menghindari kompleksitas waktu eksponensial dari pendekatan rekursif
    // dengan menggunakan metode iteratif.
    // Deret Fibonacci didefinisikan sebagai berikut:
    // F(0) = 0, F(1) = 1, F(2) = 1, F(3) = 2, F(4) = 3, F(5) = 5, ...
    // Angka Fibonacci ke-n adalah jumlah dari angka Fibonacci ke-(n-1) dan
    // ke-(n-2).
    // Deret Fibonacci dimulai dari 0 dan 1, dan setiap angka berikutnya adalah
    // jumlah dari dua angka sebelumnya.
    // Deret Fibonacci tumbuh secara eksponensial, dan angka Fibonacci ke-n dapat
    // dihitung dalam kompleksitas waktu O(n).
    // Metode ini menggunakan pendekatan iteratif untuk menghitung angka Fibonacci
    // ke-n.

    private static int fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative numbers are not allowed.");
        }
        if (n == 0) {
            return 0; // Base case: Fibonacci of 0 is 0
        }
        if (n == 1 || n == 2) {
            return 1; // Base case: Fibonacci of 1 and 2 is 1
        }
        int a = 1, b = 1; // Initialize the first two Fibonacci numbers

        for (int i = 3; i <= n; i++) {
            int temp = a + b; // Calculate the next Fibonacci number
            a = b; // Move to the next pair
            b = temp;
        }
        return b; // Return the nth Fibonacci number
    }

    // Greatest Common Divisor (GCD) menggunakan algoritma Euclidean
    // Metode ini menghitung GCD dari dua bilangan bulat a dan b.
    // GCD adalah bilangan bulat positif terbesar yang membagi habis a dan b tanpa sisa.
    // Metode ini menggunakan rekursi untuk menemukan GCD.
    // Jika b adalah 0, maka GCD adalah a; jika tidak, metode ini memanggil dirinya sendiri secara rekursif dengan b dan sisa bagi a dibagi b.
    // Metode ini menangani bilangan negatif dengan menggunakan nilai absolutnya.
    // Jika kedua a dan b adalah 0, maka mengembalikan 0 sebagai GCD.
    // Kompleksitas waktu metode ini adalah O(log(min(a, b))), sehingga efisien untuk bilangan besar.
    // Algoritma Euclidean didasarkan pada prinsip bahwa GCD dari dua bilangan juga membagi selisih keduanya. Algoritma ini berulang kali menggantikan bilangan yang lebih besar dengan sisa bagi dari pembagian kedua bilangan hingga salah satunya menjadi nol.
    private static int gcd(int a, int b) {
        if (b == 0) {
            return a; // Base case: GCD of a and 0 is a
        }
        return gcd(b, a % b); // Recursive call with b and remainder of a divided by b
    }

    // Least Common Multiple (LCM) using GCD
    // This method calculates the LCM of two integers a and b.
    private static int lcm(int a, int b) {
        if (a == 0 || b == 0) {
            return 0; // LCM of 0 with any number is 0
        }
        return Math.abs(a * b) / gcd(a, b); // LCM formula: |a * b| / GCD(a, b)
    }


    // Metode ini mengurutkan array menggunakan algoritma Bubble Sort.
    // Bubble Sort adalah algoritma pengurutan sederhana yang bekerja dengan membandingkan setiap pasangan
    // elemen bersebelahan dan menukarnya jika mereka dalam urutan yang salah.
    // Proses ini diulang hingga tidak ada lagi elemen yang perlu ditukar, yang
    // berarti array sudah terurut.
    // Algoritma ini memiliki kompleksitas waktu O(n^2) pada kasus terburuk dan O(n) pada kasus terbaik (jika array sudah terurut).
    // Bubble Sort tidak efisien untuk array besar, tetapi mudah dipahami dan diimplementasikan.
    // Metode ini menerima array integer sebagai parameter dan mengembalikan array yang sudah diurutkan.
    // Algoritma ini menggunakan dua loop bersarang:
    // 1. Loop luar untuk setiap pass, yang berjalan dari 0 hingga n-1.
    // 2. Loop dalam untuk membandingkan elemen bersebelahan, yang
    //    berjalan dari 0 hingga n-i-1, di mana i adalah indeks dari loop luar.
    // Jika pada suatu pass tidak ada elemen yang ditukar, maka array sudah terurut
    // dan loop luar dapat dihentikan lebih awal.
    // Metode ini mengembalikan array yang sudah diurutkan.
    private static int[] bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        // Outer loop for each pass
        for (int i = 0; i < n - 1; i++) {
            swapped = false; // Flag to check if any swapping occurred
            // Inner loop for comparing adjacent elements
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) { // If current element is greater than next
                    // Swap the elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true; // Set flag to true indicating a swap occurred
                }
            }
            if (!swapped) { // If no swaps occurred, array is sorted
                break;
            }
        }
        return arr; // Return the sorted array
    }

    // This method finds all unique combinations of numbers that sum up to a target
    // value.
    // It uses backtracking to explore all possible combinations.
    private static List<List<Integer>> findCombinations(int[] arr, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtracking(arr, target, new ArrayList<>(), result, 0);
        return result; // Return the list of all unique combinations
    }

    private static void backtracking(int[] arr, int target, List<Integer> currentCombination,
            List<List<Integer>> result, int start) {
        if (target == 0) {
            result.add(new ArrayList<>(currentCombination)); // Found a valid combination
            return;
        }
        for (int i = start; i < arr.length; i++) {
            if (arr[i] > target) {
                continue; // Skip if the current element exceeds the target
            }
            currentCombination.add(arr[i]); // Include the current element
            backtracking(arr, target - arr[i], currentCombination, result, i); // Recur with reduced target
            currentCombination.remove(currentCombination.size() - 1); // Backtrack by removing the last element
        }
    }

    

}
