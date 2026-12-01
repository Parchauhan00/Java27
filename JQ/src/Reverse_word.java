public class Reverse_word {
    static void main() {
        String s = "System previously re-tested";
        String word[] = s.split(" ");
        StringBuilder sb = new StringBuilder();

        for (int i = 0;i< word.length;i++) {

           // sb.append(revString(word[i]));

            sb.append(revString(word[i]));
            sb.append(" ");

        }

        System.out.println(sb);

    }

    public static String revString(String s) {
        StringBuilder sb2 = new StringBuilder();
        for (int i = s.length()-1; i>=0;i--) {
            sb2.append(s.charAt(i));
        }

        return sb2.toString();

    }
}
