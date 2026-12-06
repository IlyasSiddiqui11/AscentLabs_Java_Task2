# Sentence Tools

A Java console program that reads a sentence and offers a menu of word and
sentence tools. Choose from word, character, and vowel counts; reversing the
sentence; checking whether an entered word is a palindrome; and finding the
longest word. The menu stays open until you choose to quit.

Character counts include spaces. Vowel counts include the English vowels
`a`, `e`, `i`, `o`, and `u`. Palindrome checks ignore letter case and
non-letter/non-number characters. If multiple words tie for longest, the first
one is reported.

## How to run

Install a Java Development Kit (JDK), then run these commands from the project
directory:

```text
javac Task2Java.java
java Task2Java
```

## Sample output

Repeated menu listings are abbreviated for readability.

```text
Enter a sentence: Hello world

Sentence Tools
1. Count words
2. Count characters
3. Count vowels
4. Reverse the sentence
5. Check whether a word is a palindrome
6. Find the longest word
0. Quit
Choose an option: 1
Word count: 2

...

Choose an option: 5
Enter a word: Level
That is a palindrome.

...

Choose an option: 0
Goodbye!
```
