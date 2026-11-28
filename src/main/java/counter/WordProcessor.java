
package counter;

public class WordProcessor implements Counter {

    private String text = "";

    // Getter
    public String getText() {
        return this.text;
    }

    // Setter
    public void setText(String text) {
        this.text = text;
    }

    // Count words
    @Override
    public int countWords(String sentence) {

        if (sentence == null) {
            sentence = this.text;
        }

        if (sentence.trim().isEmpty()) {
            return 0;
        }

        return sentence.trim().split("\\s+").length;
    }

    // Count letters
    @Override
    public int countLetters(String sentence) {

        if (sentence == null) {
            sentence = this.text;
        }

        int count = 0;

        for (int i = 0; i < sentence.length(); i++) {
            if (Character.isLetter(sentence.charAt(i))) {
                count++;
            }
        }

        return count;
    }

    // Get string length
    @Override
    public int getLength(String sentence) {

        if (sentence == null) {
            sentence = this.text;
        }

        return sentence.length();
    }
}
