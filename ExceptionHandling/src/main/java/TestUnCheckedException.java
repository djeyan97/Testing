public class TestUnCheckedException {
    public static void main(String[] args) {
        try {
            int[] arr = {1, 2, 3, 4, 5};
            System.out.println(arr[10]); // Invalid index, will throw exception
        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds");
        }finally {
            System.out.println("This is a test");
        }

    }

}
