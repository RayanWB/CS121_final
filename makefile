CardTest: CardTest.java
	javac -g -cp gson-2.8.9.jar:. CardTest.java

run: CardTest
	java -cp gson-2.8.9.jar:. CardTest

debug: CardTest
	jdb CardTest
