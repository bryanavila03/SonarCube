
package edu.byu.cs.sonar;

import java.io.FileNotFoundException;
import java.util.logging.Level;
import java.util.logging.Logger;

@SuppressWarnings("squid:S106")
public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        if (args.length != 4) {
            System.out.println("Usage: Main <file1> <file2> <file3> <numberOfWords>");
            return;
        }

        int numberOfWords;

        try {
            numberOfWords = Integer.parseInt(args[3]);
        } catch (NumberFormatException e) {
            System.err.println("The number of words must be a valid integer.");
            return;
        }

        try {
            CustomFileReader reader1 = new CustomFileReader(args[0]);
            CustomFileReader reader2 = new CustomFileReader(args[1]);
            CustomFileReader reader3 = new CustomFileReader(args[2]);

            for (int i = 0; i < numberOfWords; i++) {
                int howManyWords = reader1.howManyWordsInFile();
                String wordFromIndex = reader2.returnThatWord(howManyWords);

                if (!wordFromIndex.isEmpty()) {
                    String firstLetter = wordFromIndex.substring(0, 1).toLowerCase();
                    reader3.findNewWord(firstLetter);
                }
            }

            reader1.setNewSentence(reader3.getNewSentence());
            System.out.println(reader1.getNewSentence());

        } catch (FileNotFoundException e) {
            LOGGER.log(Level.SEVERE, "Unable to find one of the input files.", e);
        }
    }
}
