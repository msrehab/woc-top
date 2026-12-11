package it.unibo.msrehab.util;

import java.util.*;
import java.util.function.Function;

/**
 * A comparator implementation that provides randomized ordering .
 *
 *
 * @param <T> the type of objects
 */
public class RandomComparator<T> implements Comparator<T>
{

    private final Random random = new Random();

    private final Map<Object, Double> values = new IdentityHashMap<>();




    @Override
    public int compare(T t0, T t1)
    {
        values.putIfAbsent(t0, random.nextDouble());
        values.putIfAbsent(t1, random.nextDouble());
        return (int) Math.signum(values.get(t0) - values.get(t1));
    }

}
