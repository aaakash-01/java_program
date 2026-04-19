public class conversion {
    public static void main(String[] args) {

        char grade = 'e';
        grade = (char) (grade + 8);
        System.out.println(grade);
        // Decrypting the grade
        grade = (char) (grade - 8 + 1);
        System.out.println(grade);
    }
}


