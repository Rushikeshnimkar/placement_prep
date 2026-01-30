public class duplicates {
    public static void rremoveDuplicates(int[] a, int n) {
        int index = 0;


        int[] duplicates = new int[n];
        int ind = 0;


        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;


            for (int j = 0; j < index; j++) {
                if (a[i] == a[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                a[index] = a[i];
                index++;
            } else {
                duplicates[ind++] = a[i];
            }
        }


        for (int i = 0; i < ind; i++) {
            a[index++] = duplicates[i];
        }
    }

    public static void main(String[] args) {
        int[] a = {58,26,91,26,70,70,91,58,58,58,66};
        int n = a.length;

        rremoveDuplicates(a, n);


        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }

}
