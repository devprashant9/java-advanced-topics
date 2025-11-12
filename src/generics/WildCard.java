package generics;

import java.util.ArrayList;

public class WildCard {

    public <T> T getFirst(ArrayList<T> list) {
        return list.get(0);
    }
}


// ? Provided Flexibility Can Be Anything
// Helpful When We Want to Perform Read Operation Only
// And Not Returning Anything