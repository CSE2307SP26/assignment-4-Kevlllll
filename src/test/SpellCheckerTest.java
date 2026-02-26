package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	private SpellChecker checker;

	@BeforeEach 
	void SetUp() {
		 checker = new SpellChecker();
	}


	//test1
	@Test
	void test() {
		//1. Create object
		
		//2. call the method being tested
		int words = checker.getNumberOfWords();

		//3. Use assertions to validate
		assertEquals(0, words);
	}
	//test2
	@Test
	void test(){
		int words = checker.getNumberOfWords();

		checker.addWords("cat");
		assertEquals(1, words);
		
		
		checker.addWords("dog");
		assertEquals(2, words);
	}

	//test3
	@Test
	void test(){
		int words = checker.getNumberOfWords();
		
		checker.addWords("cat");
		assertEquals (1, words);

		checker.addWords("cat");
		assertEquals (1, words);
	}

	//test4
	@Test
	void test(){

		checker.addWords("welcome");
		assertTrue(checker.isSpellingCorrectly("welcome"));

	}

	//test5
	@Test
	void test(){
		checker.addWords("welcome");
		assertFalse(checker.isSpellingCorrectly("welcome"));

	}

	//test6
	@Test
	void test(){
		checker.addWords("caT");
		assertTrue(checker.isSpellingCorrectly("cat"));
		assertTrue(checker.isSpellingCorrectly("CaT"));
		assertTrue(checker.isSpellingCorrectly("cAT"));
	}


	//test7
	@Test
	void test(){
		checker.addWords("boston");
		checker.addWords("bank");
		checker.addWords("bar");

		assertEquals("bank", checker.getSuggestedWords("bamk"));
	}

	//test8
	@Test
	void test(){
		checker.addWords("bank");
		assertEquals("bank", checker.getSuggestedWords("bank"));
	}

	//myOwnTest1
	//Testing if input words does not mean the same with existing words
	@Test
	void test(){
		checker.addWords("cat");
		assertNotEquals("cat", checker.definitionCheck("cat"));
	}

	//myOwnTest2
	//when words cannot be identified, return null
	@Testvoid test(){
		checker.addWords("ctt");
		assertEquals ("Null", checker.identifiedWords("ctt"));
	}





}
