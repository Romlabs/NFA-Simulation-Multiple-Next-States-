package Acts;
import java.util.*;

public class LabAct2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("=== NFA Simulation (Substring 'ab') ===");
        System.out.println("This NFA accepts any string that contains 'ab'.");
        System.out.println("Type 'exit' or 'close' to quit.\n");

        // Define NFA transitions
        Map<String, Map<Character, Set<String>>> nfa = new HashMap<>();

        // Initialize transitions for each state
        nfa.put("q0", new HashMap<>());
        nfa.put("q1", new HashMap<>());
        nfa.put("q2", new HashMap<>()); // accept state

        // q0 transitions
        nfa.get("q0").put('a', new HashSet<>(Arrays.asList("q0", "q1")));
        nfa.get("q0").put('b', new HashSet<>(Collections.singletonList("q0")));

        // q1 transitions
        nfa.get("q1").put('b', new HashSet<>(Collections.singletonList("q2")));

        // q2 transitions (accept state loops to itself)
        nfa.get("q2").put('a', new HashSet<>(Collections.singletonList("q2")));
        nfa.get("q2").put('b', new HashSet<>(Collections.singletonList("q2")));

        String input;

        while (true) {
            System.out.print("Enter a string: ");
            input = sc.nextLine();

            if (input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("close")) {
                System.out.println("\nProgram terminated by user.");
                break;
            }

            if (isAccepted(nfa, input)) {
                System.out.println("Output: Accepted ✅\n");
            } else {
                System.out.println("Output: Rejected ❌\n");
            }
        }

        sc.close();
    }

    // NFA simulation using a queue (BFS approach)
    public static boolean isAccepted(Map<String, Map<Character, Set<String>>> nfa, String input) {
        Set<String> currentStates = new HashSet<>();
        currentStates.add("q0"); // start state

        for (char symbol : input.toCharArray()) {
            Set<String> nextStates = new HashSet<>();

            for (String state : currentStates) {
                if (nfa.get(state).containsKey(symbol)) {
                    nextStates.addAll(nfa.get(state).get(symbol));
                }
            }

            currentStates = nextStates;
        }

        return currentStates.contains("q2"); // accept if q2 is in final states
    }
}
