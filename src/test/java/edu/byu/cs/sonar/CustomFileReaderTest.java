
package edu.byu.cs.sonar;

import java.io.FileNotFoundException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomFileReaderTest {

    private CustomFileReader sut;

    @BeforeEach
    void setUp() {
        sut = new CustomFileReader("readMe1.txt");
    }

    @Test
    void testHowManyWordsInFile() throws FileNotFoundException {
        assertEquals(4, sut.howManyWordsInFile());
    }

    @Test
    void testHowManyWordsDoesNotAccumulate() throws FileNotFoundException {
        assertEquals(4, sut.howManyWordsInFile());
        assertEquals(4, sut.howManyWordsInFile());
    }

    @Test
    void testReturnThatWord() throws FileNotFoundException {
        assertEquals("I", sut.returnThatWord(1));
    }

    @Test
    void testReturnThatWordContinuesFromPreviousCall()
            throws FileNotFoundException {
        assertEquals("I", sut.returnThatWord(1));
        assertEquals("love", sut.returnThatWord(1));
    }

    @Test
    void testReturnThatWordWithInvalidIndex()
            throws FileNotFoundException {
        assertEquals("", sut.returnThatWord(0));
        assertEquals("", sut.returnThatWord(100));
    }

    @Test
    void testFindNewWord() throws FileNotFoundException {
        sut.findNewWord("C");
        assertEquals("Computer ", sut.getNewSentence());
    }

    @Test
    void testFindNewWordContinuesSearching()
            throws FileNotFoundException {
        sut.findNewWord("C");
        sut.findNewWord("S");

        assertEquals("Computer Science! ", sut.getNewSentence());
    }

    @Test
    void testFindNewWordWhenNoMatchExists()
            throws FileNotFoundException {
        sut.findNewWord("z");
        assertEquals("", sut.getNewSentence());
    }

    @Test
    void testFindNewWordWithNullLetter()
            throws FileNotFoundException {
        sut.findNewWord(null);
        assertEquals("", sut.getNewSentence());
    }

    @Test
    void testGetNewSentence() {
        assertEquals("", sut.getNewSentence());
    }

    @Test
    void testSetNewSentence() {
        final String betterSentence = "New Sentence.";

        sut.setNewSentence(betterSentence);

        assertEquals(betterSentence, sut.getNewSentence());
    }

    @Test
    void testToString() {
        sut.setNewSentence("Computer");

        assertEquals("Computer 0", sut.toString());
    }

    @Test
    void testEqualsAndHashCode() throws FileNotFoundException {
        final CustomFileReader other =
                new CustomFileReader("readMe1.txt");

        sut.howManyWordsInFile();
        other.howManyWordsInFile();

        assertEquals(sut, other);
        assertEquals(sut.hashCode(), other.hashCode());
    }

    @Test
    void testEqualsWithDifferentState() {
        final CustomFileReader other =
                new CustomFileReader("readMe1.txt");

        other.setNewSentence("Different sentence");

        assertNotEquals(sut, other);
    }

    @Test
    void testEqualsWithDifferentFile() {
        final CustomFileReader other =
                new CustomFileReader("readMe2.txt");

        assertNotEquals(sut, other);
    }

    @Test
    void testEqualsWithDifferentWordCount()
            throws FileNotFoundException {
        final CustomFileReader other =
                new CustomFileReader("readMe1.txt");

        sut.howManyWordsInFile();

        assertNotEquals(sut, other);
    }

    @Test
    void testEqualsWithDifferentTypeAndNull() {
        final Object differentType = "not a reader";

        assertNotEquals(null, sut);
        assertNotEquals(differentType, sut);
    }

    @Test
    void testMissingFileThrowsException() {
        final CustomFileReader missingFile =
                new CustomFileReader("missing-file.txt");

        assertThrows(
                FileNotFoundException.class,
                missingFile::howManyWordsInFile
        );
    }

    @Test
    void testDirectTextFilesPath() throws FileNotFoundException {
        final CustomFileReader directPathReader =
                new CustomFileReader("textFiles/readMe1.txt");

        assertEquals(4, directPathReader.howManyWordsInFile());
    }
}
