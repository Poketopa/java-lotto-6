package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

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
        Set<Integer> set = new HashSet<>();
        for(Integer number : numbers){
            if(set.contains(number)){
                throw new IllegalArgumentException();
            }
            set.add(number);
        }
    }

    public List<Integer> getNumbers(){
        return numbers;
    }

    public List<String> getStringList(){
        List<String> list = new ArrayList<>();
        for(Integer num : numbers){
            list.add(String.valueOf(num));
        }
        return list;
    }
}
