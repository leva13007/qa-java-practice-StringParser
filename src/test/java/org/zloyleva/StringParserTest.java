package org.zloyleva;

import org.junit.Assert;
import org.junit.Test;

public class StringParserTest {
    StringParser s = new StringParser();

    @Test
    public void testCountWords(){
        Assert.assertEquals(3, s.countWords("aaa sss fff"));
        Assert.assertEquals(3, s.countWords("aaa     sss     fff"));
        Assert.assertEquals(4, s.countWords("aaa\sss\ttt\nnn"));
        Assert.assertEquals(5, s.countWords("111 aaa\sss\ttt\nnn"));
        Assert.assertEquals(0, s.countWords(null));
        Assert.assertEquals(0, s.countWords(""));
    }

    @Test
    public void testSanitizeString(){
        Assert.assertEquals("aaasssfff", s.sanitizeString("aaa sss fff", null));
        Assert.assertEquals("aaa sss fff", s.sanitizeString("aaa sss fff", " "));
        Assert.assertEquals("aaa-sss-fff", s.sanitizeString("aaa sss fff", "-"));

        Assert.assertEquals("aaasssfff", s.sanitizeString("aaa     sss     fff", null));
        Assert.assertEquals("aaa sss fff", s.sanitizeString("aaa     sss     fff", " "));
        Assert.assertEquals("aaa-sss-fff", s.sanitizeString("aaa     sss     fff", "-"));

        Assert.assertEquals("aaassttnn", s.sanitizeString("aaa\sss\ttt\nnn", null));
        Assert.assertEquals("aaa ss tt nn", s.sanitizeString("aaa\sss\ttt\nnn", " "));
        Assert.assertEquals("aaa-ss-tt-nn", s.sanitizeString("aaa\sss\ttt\nnn", "-"));

        Assert.assertEquals("", s.sanitizeString(null, null));
        Assert.assertEquals("", s.sanitizeString(null, " "));

        Assert.assertEquals("", s.sanitizeString("", null));
        Assert.assertEquals("", s.sanitizeString("", " "));
    }

    @Test
    public void testCountChars(){
        Assert.assertEquals(9, s.countChars("aaa sss fff"));
        Assert.assertEquals(9, s.countChars("aaa     sss     fff"));
        Assert.assertEquals(9, s.countChars("aaa\sss\ttt\nnn"));
        Assert.assertEquals(12, s.countChars("111 aaa\sss\ttt\nnn"));
        Assert.assertEquals(0, s.countChars(null));
        Assert.assertEquals(0, s.countChars(""));
    }
}
