package lotto.domain;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class WinningNumber {
    private final List<Integer> numbers;

    public WinningNumber(List<Integer> numbers) {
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

    public boolean contains(int input){
        return numbers.contains(input);
    }
}
