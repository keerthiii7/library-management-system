# library-management-system

Small console-based Library Management System (Python).

Run:

```bash
python3 run.py
```

Data is persisted to `data/library_data.json` in the repository.

Java version

Build and run the Java console app:

```bash
javac -d out $(find java/src -name "*.java")
java -cp out com.example.library.Main
```

The Java app persists data to `data/library_data.txt`.
