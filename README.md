# CS121_final

This program is intended to allow a user to request Magic: the Gathering trading cards by name and then display that card's information. It is very common for players of Magic to look to digital tools to catalog cards in their collection or in decks they've built, and this program aims to fulfill that want.

# UML
```mermaid
classDiagram

public interface HasMenu{
    + main()
    + menu()
}

public class Card implements HasMenu{
    - String name
    - String cost
    - String types
    - String power
    - String toughness
    - String loyalty
    + Card()
    + Card(String name)
    + String showCard()
    + String readStringFromURL(String query)
    + void parseJSON(String jsonString)
}
```

```
public Card() {
    set cardFormatted to "-----"
    set name to "-----"
    set cost to 0
}

public Card(String name) {
    use the scryfall API to retrieve the information in the chosen card's JSON
    create a CardJSON instance for the card with the chosen name
    give this Card the CardJSON's value for name
    ... and cost
    ... and type
    ... and oracle text
    ... and power/toughness
    ... and loyalty
    ... and defense
}

public String showCard() {
    a method to overwrite toString()
    
    create empty String display
    add Card's name and mana cost and a line break to display
    add line breaks
    add card types
    add line break
    add text box
    if able:
        add power/toughness
    if able:
        add loyalty
    if able:
        add defense
    return display
}


public String readStringFromURL(String query) {}

public void parseJson(String jsonString) {}

public () {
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
