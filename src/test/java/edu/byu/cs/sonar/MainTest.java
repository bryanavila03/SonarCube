
package edu.byu.cs.sonar;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class MainTest {

    @Test
    void testMain() {
        final String[] args = {
                "readMe1.txt",
                "readMe2.txt",
                "readMe3.txt",
                "5"
        };

        assertDoesNotThrow(() -> Main.main(args));
    }

    @Test
    void testMainWithIncorrectNumberOfArguments() {
        final String[] args = {"readMe1.txt"};

        assertDoesNotThrow(() -> Main.main(args));
    }

    @Test
    void testMainWithMissingFile() {
        final String[] args = {
                "missing-file.txt",
                "readMe2.txt",
                "readMe3.txt",
                "5"
        };

        assertDoesNotThrow(() -> Main.main(args));
    }

    @Test
    void testMainWithZeroWords() {
        final String[] args = {
                "readMe1.txt",
                "readMe2.txt",
                "readMe3.txt",
                "0"
        };

        assertDoesNotThrow(() -> Main.main(args));
    }

    @Test
    void testMainWithInvalidNumber() {
        final String[] args = {
                "readMe1.txt",
                "readMe2.txt",
                "readMe3.txt",
                "five"
        };

        assertDoesNotThrow(() -> Main.main(args));
    }

    @Test
    void testMainWithNegativeNumber() {
        final String[] args = {
                "readMe1.txt",
                "readMe2.txt",
                "readMe3.txt",
                "-1"
        };

        assertDoesNotThrow(() -> Main.main(args));
    }
}
