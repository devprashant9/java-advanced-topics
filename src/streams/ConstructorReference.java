package streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class ConstructorReference {
    public static void main(String[] args) {
        List<String> phoneNames = Arrays.asList("Nokia", "Samsung", "Apple");
        List<MobilePhones> mobilePhoneList = phoneNames.stream().map(MobilePhones::new).toList();
        mobilePhoneList.forEach(x -> System.out.println(x.name));
    }
}

class MobilePhones {
    String name;

    public MobilePhones(String name) {
        this.name = name;
    }
}
