# CS121_final
Gathers data for Magic: the Gathering cards and assembles them into a deck

# UML
```mermaid
classDiagram

public interface HasMenu {
    + main()
    + menu()
}

public class Card {
    - String name
    - int cost
}
```

```
// import java.util.*
public interface HasMenu() {
    public:
        void main()
        void menu()
}


public class Card {
    private:
        String cardFormatted
        String name
        String cost // can convert to int later
    public:
        Card()
        Card(String name)
        
}

public Card() {
    set cardFormatted to "-----"
    set name to "-----"
    set cost to 0
}

public Card(String name) {
    
}

public void scryTest() {
    set up API
    String cardString = ""
    String searchName = "ledger shredder"
    String searchQuery = "https://api.scryfall.com/cards/named?fuzzy=" + searchName + "&format=json&pretty=true"
}
import java.net.*
import java.io.*

import com.google.gson.Gson
import com.google.gson.GsonBuilder

```
