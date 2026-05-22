#.SILENT: #voir si je laisse en silent ou pas
.PHONY: all uml
SRC_DIR=src
SRC_TEST_DIR=srctest
SRC_INTERPRETEUR_DIR=src/pi_doo/interpreteur
BIN_DIR=classes
BIN_TEST_DIR=classestest
DOC_DIR=doc

JUNIT_JAR=/usr/share/java/junit4.jar
HAMCREST_JAR=/usr/share/java/hamcrest-all.jar

MAIN=pi_doo.interpreteur.Interpreter
TEST_FILE=pi_doo.sgbd.AllTestsSGBD

SOURCES=$(shell find $(SRC_DIR) -name "*.java")
SOURCES_TESTS=$(shell find $(SRC_TEST_DIR) -name "*.java")

FILE_JJ=$(SRC_INTERPRETEUR_DIR)/Interpreter.jj

all: doc interpreteur uml

interpreteur: compile
	javacc -OUTPUT_DIRECTORY=$(SRC_INTERPRETEUR_DIR) $(FILE_JJ)
	javac -d $(BIN_DIR) -classpath $(BIN_DIR) -sourcepath $(SRC_DIR) $$(find $(SRC_INTERPRETEUR_DIR) -name "*.java")

compile: clean
	mkdir -p $(BIN_DIR)
	javac -d $(BIN_DIR) -classpath $(BIN_DIR) -sourcepath $(SRC_DIR) $(SOURCES)

print: compile
	javap -classpath $(BIN_DIR) $(shell find $(CLASSES_DIR) -name "*.class")

run:
	java -classpath $(BIN_DIR) $(MAIN) < $(FILE)

test: compile
	mkdir -p $(BIN_TEST_DIR)
	javac -d $(BIN_TEST_DIR) -classpath $(BIN_TEST_DIR):$(BIN_DIR):$(JUNIT_JAR):$(HAMCREST_JAR) -sourcepath $(SRC_TEST_DIR) $(SOURCES_TESTS)
	echo ""
	java -classpath $(BIN_TEST_DIR):$(JUNIT_JAR):$(BIN_DIR):$(HAMCREST_JAR) org.junit.runner.JUnitCore $(TEST_FILE)

doc: compile
	mkdir -p $(DOC_DIR)
	javadoc -d $(DOC_DIR) -sourcepath $(SRC_DIR) -subpackages pi_doo

uml: clean
	java -jar uml/plantuml-1.2026.3.jar --svg uml/*.puml

clean:
	rm -rf $(BIN_DIR) $(DOC_DIR) $(BIN_TEST_DIR)
	rm -f $(SRC_INTERPRETEUR_DIR)/*.java
	rm -rf uml/*.svg
