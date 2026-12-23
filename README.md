⚠️ Java 25 required ⚠️

To manually copy the library jars in each module, run this first:
```
mvn package dependency:copy-dependencies
```

The server can handle multiple clients at the same time. To test, run:
```
java -cp "server/target/classes;common/target/classes;server/target/dependency/*" org.example.server.Server
```
(to open the server)

Then, run multiple clients in multiple Git bash terminals:
```
java -cp "client/target/classes;common/target/classes;client/target/dependency/*" org.example.client.Client
```

If messages don't show up try running
```
mvn clean install
```

Run these from *root*, not from where the .java files are located.<br>
Ctrl+C in Server to close the server.
