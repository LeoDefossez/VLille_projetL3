SRC_DIR := src
DOC_DIR := docs
CLASS_DIR := classes
TEST_DIR := test
TEST_CLASS_DIR := testclasses
JAR_FILE := Vlille.jar
MAIN_CLASS := Zombicide.Livrable4 -----------------------à changer------------------
JUNIT_JAR := ./lib/junit-console.jar

JAVAC := javac
JAVA := java
JAR := jar
JAVADOC := javadoc
RM := rm -r
FIND := find

all: 	
	make clean
	make doc
	make vlille.jar
	make tests
	make run

doc:
	@echo "\nCreating doc\n"
	$(JAVADOC) -sourcepath $(SRC_DIR) $(shell $(FIND) $(SRC_DIR) -name "*.java") -d $(DOC_DIR)
	@echo "\nDoc created\n"

vlille.jar:
	@echo "\nCompiling and creating jar file\n"
	$(JAVAC) -sourcepath $(SRC_DIR) $(shell $(FIND) $(SRC_DIR)/Vlille -name "*.java") -d $(CLASS_DIR)
	$(JAR) cvfe $(JAR_FILE) $(MAIN_CLASS) -C $(CLASS_DIR) .
	@echo "\nJar file created\n"

cls:
	@echo "\nCompiling classes\n"
	$(JAVAC) -sourcepath $(SRC_DIR) $(shell $(FIND) $(SRC_DIR) -name "*.java") -d $(CLASS_DIR)
	@echo "\nClasses compiled\n"

tests:
	@echo "\nCompiling and running tests\n"
	$(JAVAC) -classpath $(JUNIT_JAR):$(CLASS_DIR) $(shell $(FIND) $(TEST_DIR)/Vlille -name "*.java") -d $(TEST_CLASS_DIR)
	$(JAVA) -jar $(JUNIT_JAR) -classpath $(TEST_CLASS_DIR):$(CLASS_DIR) -scan-classpath
	@echo "\nTests runned and compiled\n"

run:
	@echo "\nExecuting main\n"
	$(JAVA) -jar $(JAR_FILE) 

clean:
	@echo "\nCleaning directory\n"
	$(RM) -f $(DOC_DIR) $(CLASS_DIR) $(TEST_CLASS_DIR) $(JAR_FILE)
