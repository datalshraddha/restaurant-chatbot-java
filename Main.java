
import java.util.*;

public class Main {
    static Map<String,String> qa = new HashMap<>();

    static {
        qa.put("hello", "Hello! Welcome to our restaurant. How can I help you today?");
        qa.put("hi", "Hi! Welcome to our restaurant.");
        qa.put("menu", "Our menu includes pizza, burger, pasta, sandwiches, and beverages.");
        qa.put("timing", "Our restaurant is open from 10 AM to 11 PM.");
        qa.put("open", "We open at 10 AM every day.");
        qa.put("close", "We close at 11 PM.");
        qa.put("location", "We are located in Pune city center.");
        qa.put("address", "Our address is Main Road, Pune.");
        qa.put("order", "You can place an order at the counter or online.");
        qa.put("online order", "You can order from our website or food delivery apps.");
        qa.put("delivery", "Yes, we provide home delivery.");
        qa.put("takeaway", "Yes, takeaway is available.");
        qa.put("reservation", "Yes, you can reserve a table by calling us.");
        qa.put("table booking", "Table booking is available for groups.");
        qa.put("contact", "You can contact us at 9876543210.");
        qa.put("phone", "Call us at 9876543210.");
        qa.put("email", "Our email is restaurant@email.com");
        qa.put("wifi", "Yes, free WiFi is available.");
        qa.put("parking", "Parking is available near the restaurant.");
        qa.put("payment", "We accept cash, card, and online payments.");
        qa.put("upi", "Yes, UPI payment is accepted.");
        qa.put("card", "Debit and credit cards are accepted.");
        qa.put("cash", "Yes, cash payment is accepted.");
        qa.put("veg", "We serve vegetarian dishes.");
        qa.put("non veg", "We also serve non‑vegetarian dishes.");
        qa.put("pizza", "Pizza is one of our most popular dishes.");
        qa.put("burger", "Our burgers are freshly prepared.");
        qa.put("pasta", "We serve white sauce and red sauce pasta.");
        qa.put("sandwich", "Veg and grilled sandwiches are available.");
        qa.put("coffee", "We serve hot coffee.");
        qa.put("tea", "Tea is also available.");
        qa.put("cold drink", "We have a variety of cold drinks.");
        qa.put("dessert", "We serve ice cream and cake.");
        qa.put("ice cream", "Different flavors of ice cream are available.");
        qa.put("cake", "Chocolate and vanilla cakes are available.");
        qa.put("spicy food", "Yes, we serve spicy food on request.");
        qa.put("kids menu", "We have special dishes for kids.");
        qa.put("family seating", "Yes, family seating is available.");
        qa.put("group booking", "Group bookings are allowed.");
        qa.put("birthday", "We arrange birthday celebrations.");
        qa.put("anniversary", "Anniversary celebrations can be arranged.");
        qa.put("music", "Light background music is available.");
        qa.put("ac", "Yes, the restaurant is air‑conditioned.");
        qa.put("cleanliness", "We maintain high cleanliness standards.");
        qa.put("chef", "Our chef has many years of experience.");
        qa.put("popular dish", "Pizza and pasta are our most popular dishes.");
        qa.put("special", "Today's special is paneer butter masala.");
        qa.put("discount", "We offer discounts on weekends.");
        qa.put("offer", "Special offers are available on festivals.");
        qa.put("student discount", "Students may get special discounts.");
        qa.put("waiting time", "Average waiting time is 10‑15 minutes.");
        qa.put("food quality", "We use fresh ingredients.");
        qa.put("ingredients", "Fresh and quality ingredients are used.");
        qa.put("healthy food", "We offer healthy food options.");
        qa.put("diet", "Low‑oil dishes are available.");
        qa.put("spoon", "Cutlery is provided with every meal.");
        qa.put("fork", "Forks and knives are available.");
        qa.put("water", "Free drinking water is available.");
        qa.put("bottle water", "Packaged water is also available.");
        qa.put("seat", "Please wait while we arrange a seat.");
        qa.put("busy", "The restaurant may be busy during dinner time.");
        qa.put("lunch", "Lunch is served from 12 PM.");
        qa.put("dinner", "Dinner service starts from 7 PM.");
        qa.put("breakfast", "Breakfast is available from 9 AM.");
        qa.put("chef special", "Chef special dish changes daily.");
        qa.put("rating", "Customers rate our restaurant highly.");
        qa.put("review", "You can leave a review online.");
        qa.put("feedback", "Your feedback is welcome.");
        qa.put("complaint", "Please contact the manager for complaints.");
        qa.put("manager", "The manager will assist you.");
        qa.put("job", "Please check our website for job openings.");
        qa.put("career", "Career opportunities are posted online.");
        qa.put("internship", "Internships may be available.");
        qa.put("training", "Staff training programs are conducted.");
        qa.put("event", "We host small events and parties.");
        qa.put("party", "Party arrangements are available.");
        qa.put("decorations", "Decorations can be arranged for events.");
        qa.put("photography", "Photography is allowed.");
        qa.put("pet", "Pets are not allowed inside.");
        qa.put("smoking", "Smoking is not allowed inside.");
        qa.put("rules", "Please follow restaurant rules.");
        qa.put("safety", "Customer safety is our priority.");
        qa.put("security", "Security cameras are installed.");
        qa.put("lost item", "Please contact staff for lost items.");
        qa.put("toilet", "Restrooms are available.");
        qa.put("washroom", "Clean washrooms are available.");
        qa.put("hand wash", "Hand wash area is available.");
        qa.put("sanitizer", "Sanitizer is provided.");
        qa.put("covid", "Safety precautions are followed.");
        qa.put("service", "Our staff provides friendly service.");
        qa.put("staff", "Our staff is well trained.");
        qa.put("thanks", "Thank you for visiting our restaurant.");
        qa.put("thank you", "You are welcome!");
        qa.put("bye", "Goodbye! Have a great day.");
        qa.put("question1", "This is an example response for question 1.");
        qa.put("question2", "This is an example response for question 2.");
        qa.put("question3", "This is an example response for question 3.");
        qa.put("question4", "This is an example response for question 4.");
        qa.put("question5", "This is an example response for question 5.");
        qa.put("question6", "This is an example response for question 6.");
        qa.put("question7", "This is an example response for question 7.");
    }

    public static String getResponse(String input){
        input = input.toLowerCase();
        for(String key: qa.keySet()){
            if(input.contains(key)){
                return qa.get(key);
            }
        }
        return "Sorry, I did not understand your question. Please ask about menu, timing, location, or order.";
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Restaurant Chatbot Started. Type 'bye' to exit.");

        while(true){
            System.out.print("You: ");
            String userInput = scanner.nextLine();

            String response = getResponse(userInput);
            System.out.println("Bot: " + response);

            if(userInput.toLowerCase().contains("bye")){
                break;
            }
        }

        scanner.close();
    }
}
