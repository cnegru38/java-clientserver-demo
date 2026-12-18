⚠️ Java 25 required ⚠️

The server can handle multiple clients at the same time. To test, run:
```
java -cp "server/target/classes;common/target/classes" org.example.server.Server
```
(to open the server)

Then, run multiple clients in multiple Git bash terminals:
```
java -cp "client/target/classes;common/target/classes" org.example.client.Client
```

If messages don't show up try running
```
mvn clean install
```

Run these from *root*, not from where the .java files are located.<br>
Ctrl+C in Server to close the server.
