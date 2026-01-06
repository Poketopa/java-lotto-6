package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException();
        }
    }

    public List<Integer> getNumbers(){
        return Collections.unmodifiableList(numbers);
    }

    public List<String> getStringList(){
        List<String> list = new ArrayList<>();
        for(Integer num : numbers){
            list.add(String.valueOf(num));
        }
        return list;
    }
}
