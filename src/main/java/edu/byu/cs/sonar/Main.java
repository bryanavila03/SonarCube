
package edu.byu.cs.sonar;

import java.io.FileNotFoundException;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Runs the file-reading example and prints the constructed sentence. */
// Console output is required by this assignment, so suppress Sonar rule squid:S106.
@SuppressWarnings("squid:S106")
class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    /**
     * The program takes four arguments: three text file names and the number
     * of words to construct in the resulting sentence.
     *
     * @param args readMe1.txt, readMe2.txt, readMe3.txt, and the word count
     */
    public static void main(final String[] args) {
        if (args.length != 4) {
            System.err.println("Usage: Main <file1> <file2> <file3> <numberOfWords>");
            return;
        }

        try {
            final CustomFileReader reader1 = new CustomFileReader(args[0]);
            final CustomFileReader reader2 = new CustomFileReader(args[1]);
            final CustomFileReader reader3 = new CustomFileReader(args[2]);
            final int numberOfWords = Integer.parseInt(args[3]);

            for (int i = 0; i < numberOfWords; i++) {
                final int howManyWords = reader1.howManyWordsInFile();
                final String wordFromIndex = reader2.returnThatWord(howManyWords);

                if (!wordFromIndex.isEmpty()) {
                    final CharSequence firstLetter =
                            wordFromIndex.substring(0, 1).toLowerCase();
                    reader3.findNewWord(firstLetter);
                }
            }

            final String sentenceForReader1 = reader3.getNewSentence();
            reader1.setNewSentence(sentenceForReader1);
            System.out.println(reader1.getNewSentence());

        } catch (FileNotFoundException exception) {
            // Log the exception itself so the cause and stack trace are preserved.
            LOGGER.log(Level.SEVERE, "Unable to read one of the input files.", exception);
        }
    }
}
