package tasks;

import common.Person;

import java.util.*;

/*
Задача 3
Отсортировать коллекцию сначала по фамилии, по имени (при равной фамилии),
и по дате создания (при равных фамилии и имени).
 */
public class Task3 {

  public static List<Person> sort(Collection<Person> persons) {
      return persons.stream()
              .filter(Objects::nonNull)
              .sorted(Comparator
                      .comparing(Person::secondName)
                      .thenComparing(Person::firstName)
                      .thenComparing(Person::createdAt)
              )
              .toList();
  }
}
