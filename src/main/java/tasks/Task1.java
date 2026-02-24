package tasks;

import common.Person;
import common.PersonService;

import java.util.*;
import java.util.Collections;
import java.util.stream.Collectors;

/*
Задача 1
Метод на входе принимает List<Integer> id людей, ходит за ними в сервис
(он выдает несортированный Set<Person>, внутренняя работа сервиса неизвестна)
нужно их отсортировать в том же порядке, что и переданные id.
Оценить асимптотику работы
 */
public class Task1 {

  private final PersonService personService;

  public Task1(PersonService personService) {
    this.personService = personService;
  }

  public List<Person> findOrderedPersons(List<Integer> personIds) {

    Set<Person> persons = personService.findPersons(personIds);

    // Создание словаря - O(n)
    Map<Integer, Person> map = persons.stream()
            .collect(Collectors.toMap(
                    Person::id,
                    person -> person
            ));

    // Создание List O(n)
    // Итоговая сложность - O(n)
    return personIds.stream()
            .map(map::get)
            .toList();
  }
}
