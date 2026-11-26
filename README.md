# RecordGate

**Student Result Lookup System Using Client-Server Socket Programming**

Computer Networks (24CSE153) activity, Dept. of CSE, BNMIT.

A client sends a student's USN to a server over a TCP socket. The server searches `marks.txt` and replies with that student's record, or `USN not found`.

## Files

| File | What it is |
| --- | --- |
| `Server.java` | Listens on port 6789, finds the USN in `marks.txt`, sends the record back |
| `Client.java` | Connects to the server, sends a USN typed by the user, prints the reply |
| `marks.txt` | Student records, one per line: `USN Name CN:xx DBMS:xx OS:xx` |

Java standard library only (`java.net`, `java.io`, `java.nio.file`). Works on JDK 8 or later.

## Run it

```
javac Server.java Client.java
java Server        # terminal 1 (keep marks.txt in the same folder)
java Client        # terminal 2
```

Start the server first. It answers one request and then exits, so run `java Server` again before each lookup.

## Sample output

```
Enter USN: 1BG24CS102
1BG24CS102 Priya CN:72 DBMS:88 OS:81
```

```
Enter USN: 1BG24CS199
USN not found
```

## How it works

1. `ServerSocket(6789)` listens, and `accept()` waits for the client's TCP connection.
2. The client sends the USN with `writeUTF()`; the server reads it with `readUTF()`.
3. The server splits each line of `marks.txt` into words and looks for an exact match, so the USN can be anywhere in the line and partial USNs never match.
4. The server sends the result with `writeUTF()`, and both sides close the connection.
