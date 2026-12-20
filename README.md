# OOP Assignment 1 - Gym lockers

Khassenov Daniyar, IT2612

A console program that gives gym lockers to students.

## Classes
- `Student` - a student with a bag
- `Locker` - one locker
- `LockerRoom` - all lockers of the gym
- `Main` - reads commands and prints results
- `LockerRoomTest` - tests

## How to run
```
javac -d out src/*.java
java -cp out Main
```

First line: number of lockers. Second line: their sizes. Then commands:
```
put <name> <bag size>
take <name>
where <name>
status
report
day <barcode>
exit
```

Example input files are in the `input` folder.

## Tests
```
java -cp out LockerRoomTest
```
