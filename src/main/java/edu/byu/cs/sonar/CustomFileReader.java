
package edu.byu.cs.sonar;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

/** Reads words from a text file and builds a sentence from matching words. */
class CustomFileReader {

    private final String path;
    private String newSentence;
    private List<String> words;
    private int count;
    private int nextWordIndex;
    private int findWordIndex;

    /**
     * Creates a reader for the supplied file.
     *
     * @param fileName the file to read
     */
    CustomFileReader(final String fileName) {
        path = resolvePath(fileName);
        newSentence = "";
        words = null;
        count = 0;
        nextWordIndex = 0;
        findWordIndex = 0;
    }

    private static String resolvePath(final String fileName) {
        final Path suppliedPath = Paths.get(fileName);

        if (Files.isRegularFile(suppliedPath)) {
            return suppliedPath.normalize().toString();
        }

        final Path textFilesPath = Paths.get("textFiles").resolve(fileName);

        if (Files.isRegularFile(textFilesPath)) {
            return textFilesPath.normalize().toString();
        }

        return suppliedPath.normalize().toString();
    }

    /**
     * Creates a scanner for the configured file.
     *
     * @return scanner for the file
     * @throws FileNotFoundException if the file cannot be opened
     */
    private Scanner getScanner() throws FileNotFoundException {
        return new Scanner(
                new InputStreamReader(
                        new FileInputStream(path),
                        StandardCharsets.UTF_8
                )
        );
    }

    /**
     * Loads the file's words once and stores them for later operations.
     *
     * @throws FileNotFoundException if the file cannot be opened
     */
    private void loadWords() throws FileNotFoundException {
        if (words != null) {
            return;
        }

        final List<String> loadedWords = new ArrayList<>();

        try (Scanner scanner = getScanner()) {
            while (scanner.hasNext()) {
                loadedWords.add(scanner.next());
            }
        }

        words = loadedWords;
        count = words.size();
    }

    /**
     * Counts the words in the configured file.
     *
     * @return the number of words in the file
     * @throws FileNotFoundException if the file cannot be opened
     */
    int howManyWordsInFile() throws FileNotFoundException {
        loadWords();
        return count;
    }

    /**
     * Returns the word at the requested position, continuing from the
     * previous call.
     *
     * @param index number of words to advance
     * @return the word at that position, or an empty string if unavailable
     * @throws FileNotFoundException if the file cannot be opened
     */
    String returnThatWord(final int index) throws FileNotFoundException {
        loadWords();

        if (index < 1) {
            return "";
        }

        final int targetIndex = nextWordIndex + index - 1;

        if (targetIndex >= words.size()) {
            nextWordIndex = words.size();
            return "";
        }

        nextWordIndex = targetIndex + 1;
        return words.get(targetIndex);
    }

    /**
     * Finds the next word containing the requested characters.
     *
     * @param letter characters to search for
     * @throws FileNotFoundException if the file cannot be opened
     */
    void findNewWord(final CharSequence letter) throws FileNotFoundException {
        if (letter == null) {
            return;
        }

        loadWords();

        while (findWordIndex < words.size()) {
            final String word = words.get(findWordIndex);
            findWordIndex++;

            if (word.contains(letter)) {
                newSentence = (newSentence == null ? "" : newSentence)
                        + word + " ";
                return;
            }
        }
    }

    /** @return the sentence constructed by this reader */
    String getNewSentence() {
        return newSentence;
    }

    /** @param betterSentence the replacement sentence */
    void setNewSentence(final String betterSentence) {
        newSentence = betterSentence;
    }

    private int getCount() {
        return count;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                path,
                newSentence,
                count,
                nextWordIndex,
                findWordIndex
        );
    }

    @Override
    public String toString() {
        return newSentence + " " + count;
    }

    @Override
    public boolean equals(final Object object) {
        if (this == object) {
            return true;
        }

        if (object == null || object.getClass() != getClass()) {
            return false;
        }

        final CustomFileReader comparedReader = (CustomFileReader) object;

        return path.equals(comparedReader.path)
                && Objects.equals(newSentence, comparedReader.newSentence)
                && count == comparedReader.getCount()
                && nextWordIndex == comparedReader.nextWordIndex
                && findWordIndex == comparedReader.findWordIndex;
    }
}
