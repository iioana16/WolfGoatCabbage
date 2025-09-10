import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.HashMap;

class State {
    int farmer;
    int wolf;
    int goat;
    int cabbage;

    State(int farmer, int wolf, int goat, int cabbage) {
        this.farmer = farmer;
        this.wolf = wolf;
        this.goat = goat;
        this.cabbage = cabbage;
    }

    boolean isValid() {
        if ((goat == cabbage && goat != farmer) || (wolf == goat && wolf != farmer))
            return false;
        return true;
    }

    boolean isGoal() {
        return farmer == 1 && wolf == 1 && goat == 1 && cabbage == 1;
    }


    //pt interfata jocului, sa le afiseze, care pe mal drept si care pe mal stang
    String getLeftBankState() {
        StringBuilder sb = new StringBuilder();
        if (farmer == 0) sb.append("Farmer ");
        if (wolf == 0) sb.append("Wolf ");
        if (goat == 0) sb.append("Goat ");
        if (cabbage == 0) sb.append("Cabbage ");
        if (sb.length() == 0) sb.append("  ");
        return sb.toString();
    }

    String getRightBankState() {
        StringBuilder sb = new StringBuilder();
        if (farmer == 1) sb.append("Farmer ");
        if (wolf == 1) sb.append("Wolf ");
        if (goat == 1) sb.append("Goat ");
        if (cabbage == 1) sb.append("Cabbage ");
        if (sb.length() == 0) sb.append(" ");
        return sb.toString();
    }
}

public class Main {

    static final State[] moves = {new State(1, 0, 0, 0), new State(1, 0, 0, 1), new State(1, 0, 1, 0), new State(1, 1, 0, 0)};

    static boolean isValidState(State state) {
        if (state.farmer < 0 || state.farmer > 1 || state.wolf < 0 || state.goat < 0 || state.cabbage < 0 ||
                state.wolf > 1 || state.goat > 1 || state.cabbage > 1)
            return false;
        return state.isValid();
    }


    static boolean isSafe(State state, State parent) {
        if (!isValidState(state)) return false;
        if (parent != null) {
            if (state.farmer == parent.farmer && state.wolf == parent.wolf && state.goat == parent.goat && state.cabbage == parent.cabbage)
                return false;
        }
        return true;
    }

    static void printSolutionPath(State state, HashMap<State, State> parentMap) {
        Deque<State> path = new ArrayDeque<>();
        State prevState = parentMap.get(state);
        path.push(state);

        while (prevState != null) {
            path.push(prevState);
            prevState = parentMap.get(prevState);
        }

        prevState = null;
        while (!path.isEmpty()) {
            State currentState = path.pop();
            if (prevState != null) {
                System.out.print("[");
                if (currentState.farmer == 0) {
                    System.out.print(" Farmer");
                }
                if (currentState.wolf == 0) {
                    System.out.print(" Wolf");
                }
                if (currentState.goat == 0) {
                    System.out.print(" Goat");
                }
                if (currentState.cabbage == 0) {
                    System.out.print(" Cabbage");
                }
                System.out.print("] | [");
                if (currentState.farmer == 1) {
                    System.out.print(" Farmer");
                }
                if (currentState.wolf == 1) {
                    System.out.print(" Wolf");
                }
                if (currentState.goat == 1) {
                    System.out.print(" Goat");
                }
                if (currentState.cabbage == 1) {
                    System.out.print(" Cabbage");
                }
                System.out.println("]");
            }
            prevState = currentState;
        }
    }

    static void findSolution() throws InterruptedException {
        State initialState = new State(0, 0, 0, 0);

        Deque<State> queue = new ArrayDeque<>();
        HashSet<State> visited = new HashSet<>();
        HashMap<State, State> parentMap = new HashMap<>();
        State solution = new State(0, 0, 0, 0);


        queue.add(initialState); // adaugam stare initiala in coada
        visited.add(initialState); // adaugam si ca a fost vizitata

        while (!queue.isEmpty()) {
            State currentState = queue.poll();

            // verifica daca stare curenta este cea de pe mal drept
            if (currentState.isGoal()) {
                solution = currentState;
                break;
            }

            // generam stari posibile
            for (State move : moves) {
                // se creaza stare noua
                State nextState = new State(
                        currentState.farmer ^ move.farmer,
                        currentState.wolf ^ move.wolf,
                        currentState.goat ^ move.goat,
                        currentState.cabbage ^ move.cabbage
                );
                //verificam daca nu sunt la fel si daca sunt egale cu 0 si 1
                //si daca au mai fost vizitate
                if (isSafe(nextState, currentState) && !visited.contains(nextState)) {
                    // memoram parintele ca sa reconstruim traseu
                    parentMap.put(nextState, currentState);
                    // adaugam noua stare in coada si ca a fost vizitata
                    queue.add(nextState);
                    visited.add(nextState);
                }
            }
        }

        // afisare solutie si drum
        System.out.println("\nAfisare drum: \n[ Farmer Wolf Goat Cabbage] | []");
        printSolutionPath(solution, parentMap);
    }

    public static void main(String[] args) throws InterruptedException {
        findSolution();
    }
}
