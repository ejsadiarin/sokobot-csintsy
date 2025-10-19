@echo off
cls
cd ./sokobot2024
SET /P level="[FREEPLAY] level: "
javac src/gui/*.java src/main/*.java src/reader/*.java src/solver/*.java -d out/ -cp out
java -classpath out main.Driver %level% fp
cd ..