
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
    void testHowManyWordsInFile() {
        assertEquals(4,
                assertDoesNotThrow(sut::howManyWordsInFile),
                "There should be 4 words in readMe1.txt");
    }

    @Test
    void testHowManyWordsAccumulatesAcrossCalls() {
        assertEquals(4, assertDoesNotThrow(sut::howManyWordsInFile));
        assertEquals(8, assertDoesNotThrow(sut::howManyWordsInFile));
    }

    @Test
    void testReturnThatWord() {
        assertEquals("I",
                assertDoesNotThrow(() -> sut.returnThatWord(1)),
                "The first word should be I in readMe1.txt");
    }

    @Test
    void testReturnThatWordWithInvalidIndex() {
        assertEquals("", assertDoesNotThrow(() -> sut.returnThatWord(0)));
        assertEquals("", assertDoesNotThrow(() -> sut.returnThatWord(100)));
    }

    @Test
    void testFindNewWord() {
        assertDoesNotThrow(() -> sut.findNewWord("C"));
        assertEquals("Computer ", sut.getNewSentence(),
                "Computer should be found when C queried");
    }

    @Test
    void testFindNewWordWhenNoMatchExists() {
        assertDoesNotThrow(() -> sut.findNewWord("z"));
        assertEquals("", sut.getNewSentence());
    }

    @Test
    void testFindNewWordWithNullLetter() {
        assertDoesNotThrow(() -> sut.findNewWord(null));
        assertEquals("", sut.getNewSentence());
    }

    @Test
    void testGetNewSentence() {
        assertEquals("", sut.getNewSentence(),
                "New sentence should be empty initially");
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
    void testEqualsAndHashCode() {
        final CustomFileReader other = new CustomFileReader("readMe1.txt");

        assertDoesNotThrow(sut::howManyWordsInFile);
        assertDoesNotThrow(other::howManyWordsInFile);

        assertEquals(sut, other);
        assertEquals(sut.hashCode(), other.hashCode());
        assertEquals(sut, sut);
    }

    @Test
    void testEqualsWithDifferentState() {
        final CustomFileReader other = new CustomFileReader("readMe1.txt");
        other.setNewSentence("Different sentence");

        assertNotEquals(sut, other);
    }

    @Test
    void testEqualsWithDifferentFile() {
        final CustomFileReader other = new CustomFileReader("readMe2.txt");
        assertNotEquals(sut, other);
    }

    @Test
    void testEqualsWithDifferentWordCount() {
        final CustomFileReader other = new CustomFileReader("readMe1.txt");

        assertDoesNotThrow(sut::howManyWordsInFile);
        assertDoesNotThrow(other::howManyWordsInFile);
        assertDoesNotThrow(other::howManyWordsInFile);

        assertNotEquals(sut, other);
    }

    @Test
    void testEqualsWithNullAndDifferentType() {
        assertNotEquals(null, sut);
        assertNotEquals("not a reader", sut);
    }

    @Test
    void testMissingFileThrowsException() {
        final CustomFileReader missingFile =
                new CustomFileReader("missing-file.txt");

        assertThrows(FileNotFoundException.class,
                missingFile::howManyWordsInFile);
    }

    @Test
    void testDirectTextFilesPath() {
        final CustomFileReader directPathReader =
                new CustomFileReader("textFiles/readMe1.txt");

        assertEquals(4,
                assertDoesNotThrow(directPathReader::howManyWordsInFile));
    }
}
