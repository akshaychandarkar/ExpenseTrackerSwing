import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStore {
    // username - User object
    public static Map<String, User> users = new HashMap<>();

    // list of expenses
    public static List<Expense> expenses = new ArrayList<>();
}