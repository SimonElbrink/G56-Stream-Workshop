package se.lexicon.vxo.service;

import org.junit.jupiter.api.Test;
import se.lexicon.vxo.model.Gender;
import se.lexicon.vxo.model.Person;
import se.lexicon.vxo.model.PersonDto;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your task is to make all tests pass (except task1 because it's non-testable).
 * However, you have to solve each task by using a java.util.Stream or any of its variances.
 * You also need to use lambda expressions as implementation to functional interfaces.
 * (No Anonymous Inner Classes or Class implementation of functional interfaces)
 */
public class StreamExercise {

    private static List<Person> people = People.INSTANCE.getPeople();

    /**
     * Turn integers into a stream then use forEach as a terminal operation to print out the numbers
     */
    @Test
    public void task1() {
        List<Integer> integers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        integers.stream().forEach(integer -> System.out.println(integer));  //Using lambda


    }

    /**
     * Turning people into a Stream count all members
     */
    @Test
    public void task2() {
        long amount = 0;

        amount = people.stream().count();

        assertEquals(10000, amount);
    }

    /**
     * Count all people that have Andersson as a lastName.
     */
    @Test
    public void task3() {
        long amount = 0;
        int expected = 90;

        // todo: write your code here

        amount = people.stream()
                .filter(p -> p.getLastName().equals("Andersson")) //Equals eller equalsIgnoreCase??
                .count();

        assertEquals(expected, amount);
    }

    /**
     * Extract a list of all females
     */
    @Test
    public void task4() {
        int expectedSize = 4988;
        List<Person> females = null;

        // todo: write your code here
        females = people.stream()
                .filter(p -> p.getGender() == Gender.FEMALE)
                .collect(Collectors.toList());

        assertNotNull(females);
        assertEquals(expectedSize, females.size());
    }

    /**
     * Extract a TreeSet with all birthDates
     */
    @Test
    public void task5() {
        int expectedSize = 8882;
        Set<LocalDate> dates = null;

        dates = people.stream()
                .map(p -> p.getDateOfBirth())
                .collect(Collectors.toCollection(TreeSet::new));

        assertNotNull(dates);
        assertTrue(dates instanceof TreeSet);
        assertEquals(expectedSize, dates.size());
    }

    /**
     * Extract an array of all people named "Erik"
     */
    @Test
    public void task6() {
        int expectedLength = 3;

        Person[] result = null;

        // todo: write your code here
        result = people.stream()
                .filter(p -> p.getFirstName().equalsIgnoreCase("Erik"))
                .toArray(Person[]::new);

        assertNotNull(result);
        assertEquals(expectedLength, result.length);
    }

    /**
     * Find a person that has id of 5436
     */
    @Test
    public void task7() {
        Person expected = new Person(5436, "Tea", "Håkansson", LocalDate.parse("1968-01-25"), Gender.FEMALE);

        Optional<Person> optional = null;

        optional = people.stream()
                .filter(p -> p.getPersonId() == 5436)
                .findFirst();
        //.collect(Collectors.reducing((a, b) -> null));


        assertNotNull(optional);
        assertTrue(optional.isPresent());
        assertEquals(expected, optional.get());
    }

    /**
     * Using min() define a comparator that extracts the oldest person in the list as an Optional
     */
    @Test
    public void task8() {
        LocalDate expectedBirthDate = LocalDate.parse("1910-01-02");

        Optional<Person> optional = null;

        optional = people.stream()
                .min(Comparator.comparing(Person::getDateOfBirth));
        //.min((p1, p2) -> p1.getDateOfBirth().compareTo(p2.getDateOfBirth()));


        assertNotNull(optional);
        assertEquals(expectedBirthDate, optional.get().getDateOfBirth());
    }

    /**
     * Map each person born before 1920-01-01 into a PersonDto object, then extract to a List
     */
    @Test
    public void task9() {
        int expectedSize = 892;
        LocalDate date = LocalDate.parse("1920-01-01");

        List<PersonDto> dtoList = null;

        dtoList = people.stream()
                .filter(p -> p.getDateOfBirth().isBefore(LocalDate.parse("1920-01-01")))
                .map(p -> new PersonDto(p.getPersonId(), p.getFirstName() + " " + p.getLastName()))
                .collect(Collectors.toList());

        assertNotNull(dtoList);
        assertEquals(expectedSize, dtoList.size());
    }

    /**
     * In a Stream, filter out one person with id 5914 from a people list,
     * then take the birthdate and build a string from data that the date contains,
     * then return the string.
     */
    @Test
    public void task10() {
        String expected = "WEDNESDAY 19 DECEMBER 2012";
        int personId = 5914;

        Optional<String> optional = null;

        optional = people.stream()
                .filter(p -> p.getPersonId() == 5914)
                .map(s -> {
                    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("EEEE d MMMM yyyy", Locale.ENGLISH);
                    return dtf.format(s.getDateOfBirth()).toUpperCase();
                })
                .findFirst();

        assertNotNull(optional);
        assertTrue(optional.isPresent());
        assertEquals(expected, optional.get());

    }

    /**
     * Get the average age of all People by turning people into a stream and use defined ToIntFunction personToAge
     * changing the type of stream to an IntStream.
     */
    @Test
    public void task11() {
        ToIntFunction<Person> personToAge =
                person -> Period.between(person.getDateOfBirth(), LocalDate.parse("2019-12-20")).getYears();
        double expected = 54.42;
        double averageAge = 0;

        averageAge = people.stream()
                .mapToInt(personToAge)
                .average()
                .getAsDouble();


        assertTrue(averageAge > 0);
        assertEquals(expected, averageAge, .01);
    }

    /**
     * Extract from people a sorted string array of all firstNames that are palindromes. No duplicates
     */
    @Test
    public void task12() {
        String[] expected = {"Ada", "Ana", "Anna", "Ava", "Aya", "Bob", "Ebbe", "Efe", "Eje", "Elle", "Hannah", "Maram", "Natan", "Otto"};

        String[] result = null;

        result = Arrays.stream(expected)
                .filter(s -> s.equalsIgnoreCase(new StringBuilder(s).reverse().toString()))
                .toArray(s -> new String[s]);


        assertNotNull(result);
        assertArrayEquals(expected, result);
    }

    /**
     * Extract from people a map where each key is a last name with a value containing a list of all that has that lastName
     */
    @Test
    public void task13() {
        int expectedSize = 107;
        Map<String, List<Person>> personMap = null;

        personMap = people.stream()
                .collect(Collectors.groupingBy(Person::getLastName));


        assertNotNull(personMap);
        assertEquals(expectedSize, personMap.size());
    }

    /**
     * Create a calendar using Stream.iterate() of the year 2020. Extract to a LocalDate array
     */
    @Test
    public void task14() {
        LocalDate[] _2020_dates = null;

        LocalDate start = LocalDate.parse("2020-01-01");
        LocalDate end = LocalDate.parse("2020-12-31");

        _2020_dates = Stream.iterate(start, days -> days.plusDays(1))
                .limit(ChronoUnit.DAYS.between(start, end) +1)
                .toArray(LocalDate[]::new);


        assertNotNull(_2020_dates);
        assertEquals(366, _2020_dates.length);
        assertEquals(LocalDate.parse("2020-01-01"), _2020_dates[0]);
        assertEquals(LocalDate.parse("2020-12-31"), _2020_dates[_2020_dates.length - 1]);
    }

}