// CardTest.java

import java.util.*;
import java.net.*;
import java.io.*;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class CardTest{
//	private:
	Card card;
//		String cardFormatted;
//		String name;
//		String cost;
//	public:
//		CardTest();
//		CardTest(String name);
//		static void main();
//		String cardSearch(String name);
//		String makeURL(String card);
//}

	public static void main(String[] args){
		new CardTest();
	} // end main


	public CardTest(){
/*		String cardFormatted = "----";
		String name = "-----";
		String cost = "0";
*/
		String searchName = "ledger shredder";
		String query = "https://api.scryfall.com/cards/named?fuzzy=" + searchName + "&format=json";
		query = query.replace(' ', '+');
		String result = readStringFromURL(query);
		System.out.println(result);

		// call the JSON parser
		parseJSON(result);
		System.out.println(card);
	} // end constructor


//	public String makeURL(String card){
//	
//	}

  public String readStringFromURL(String query){
    // adapted from https://alvinalexander.com/blog/post/java/how-open-read-url-java-url-class-example-code/

    // start with a blank String we will build up line by line
    String result = "";

    // networking is dangerous... An IOException handler is necessary
    try {
      // create a url object based on the query
      URL url = new URL(query);

      // create readers to simplify input
      InputStreamReader iReader = new InputStreamReader(url.openStream());
      BufferedReader reader = new BufferedReader(iReader);

      // step through input one line at a time
      String line;
      while ((line = reader.readLine()) != null){
        result += line + "\n";
      } // end while

      // close the readers
      reader.close();
      iReader.close();
    } catch (IOException e){
      // warn on exception
      System.out.println("something went wrong");
      System.out.println(e.getMessage());
    } // end try
    return result;
  } // end readString

  public void parseJSON(String jsonString){
    GsonBuilder builder = new GsonBuilder();

    Gson gson = builder.create();

    // you will need to build a custom class in the
    // 'shape' of the data
    card = gson.fromJson(jsonString, Card.class);
  } // end parseJson

} // end CardTest def

class Card { // 111 data fields per card...
	String object;
	String id;
	String oracle_id;
	String component; // for meld cards
	ArrayList<Integer> multiverse_ids = new ArrayList<Integer>();
	int mtgo_id;
	int tcgplayer_id;
	int cardmarket_id;
	String name; // to be displayed
	String lang;
	String released_at;
	String uri;
	String scryfall_uri;
	String layout;
	boolean highres_image;
	String image_status;
	String image_updated_at;
	ImageURIs image_uris; // demands its own class
	String mana_cost; // to be displayed
	float cmc; // to be stored, not always displayed
	String type_line; // to be displayed
	String oracle_text; // to be displayed
	String power; // power and toughness don't always appear?? problem
	String toughness;
	String loyalty; // for planeswalkers... am I forgetting anything?
	ArrayList<String> colors = new ArrayList<String>();
	String defense; // for battles
	ArrayList<String> color_identity = new ArrayList<String>();
	ArrayList<String> keywords = new ArrayList<String>();
	ArrayList<String> produced_mana = new ArrayList<String>();
	ArrayList<Card> all_parts = new ArrayList<Card>(); // for related cards
	ArrayList<Card> card_faces = new ArrayList<Card>(); // for double-faced cards
	Legalities legalities; // demands its own class
	ArrayList<String> games = new ArrayList<String>();
	boolean reserved;
	boolean game_changer;
	boolean foil;
	boolean nonfoil;
	ArrayList<String> finishes = new ArrayList<String>();
	boolean oversized;
	boolean promo;
	boolean reprint;
	boolean variation;
	String set_id;
	String set;
	String set_name;
	String set_type;
	String set_uri;
	String set_search_uri;
	String scryfall_set_uri;
	String rulings_uri;
	String prints_search_uri;
	String collector_number;
	boolean digital;
	String rarity;
	String flavor_text;
	String card_back_id;
	String artist;
	ArrayList<String> artist_ids = new ArrayList<String>();
	String illustration_id;
	String border_color;
	String frame;
	boolean full_art;
	boolean textless;
	boolean booster;
	boolean story_spotlight;
	int edhrec_rank;
	int penny_rank;
	Prices prices;
	RelatedURIs related_uris;
	PurchaseURIs purchase_uris;
	

	public String toString(){
		String display = "";
		display += this.name + "           " + this.mana_cost + "\n";
		display += "\n";
		display += this.type_line + "\n";
		display += "\n";
		display += this.oracle_text + "\n";
		if(this.power != null){
		display += "                  " + this.power + " / " + this.toughness + "\n";
		} if(this.loyalty != null){
		display += "                  " + this.loyalty;
		} // end if
		return display;
	} // end toString def
		
/*		CardTest();
		CardTest(String name);
		static void main();
		String cardSearch(String name);
		String makeURL(String card);
*/
} // end Card def

class ImageURIs{
	String small;
	String normal;
	String large;
	String png;
	String art_crop;
	String border_crop;
	String thumb;
	String grid;
	String display;
	String art;
	String crop;
	String jpeg;
} // end ImageURIs def

class Legalities{
	String standard;
	String future;
	String historic;
	String timeless;
	String gladiator;
	String pioneer;
	String modern;
	String legacy;
	String pauper;
	String vintage;
	String penny;
	String commander;
	String oathbreaker;
	String standardbrawl;
	String brawl;
	String competitivebrawl;
	String alchemy;
	String paupercommander;
	String duel;
	String oldschool;
	String premodern;
	String predh;
	String tlr;
} // end Legalities def

class Prices{
	String usd;
	String usd_foil;
	String usd_etched;
	String eur;
	String eur_foil;
	String tix;
} // end Prices def

class RelatedURIs{
	String gatherer;
	String tcgplayer_infinite_articles;
	String tcgplayer_infinite_decks;
	String edhrec;
} // end RelatedURIs def

class PurchaseURIs{
	String tcgplayer;
	String cardmarket;
	String cardhoarder;
} // end PurchaseURIs def

// } // end main class def

// make a class containing top-level field names from JSON
// must be EXACT matches to JSON field names - choose appropriate data type
// data members can be protected (default)

/*
class Response {
  String operation;
  String expression;
  String result;

  // consider overwriting toString to get better output
  public String toString(){
    String output = "";
    output += "Operation:  " + operation + "\n";
    output += "Expression: " + expression + "\n";
    output += "Result:     " + result;

    return output;
  } // end toString

  // you can then add any other class methods you want
  // for more functionality

} // end class def
*/
