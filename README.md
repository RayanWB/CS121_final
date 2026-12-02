# CS121_final
Gathers data for Magic: the Gathering cards and assembles them into a deck

```mermaid
classDiagram

import java.util.*
import java.net.*
import java.io.*

import com.google.gson.Gson
import com.google.gson.GsonBuilder

public interface HasMenu() {
    public:
        void main()
        void menu()
}


public class Card {
    private:
        String name
        int cost
    public:
        Card()
        Card(String name)
        
}

public Card() {
    set name to "-----"
    set cost to 0
}

public Card(String name) {
    
}
```
