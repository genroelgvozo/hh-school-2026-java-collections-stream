package tasks;

import common.Person;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/*
Задача 3
Отсортировать коллекцию сначала по фамилии, по имени (при равной фамилии), и по дате создания (при равных фамилии и имени)
 */
public class Task3 {

  public static List<Person> sort(Collection<Person> persons) {

    return persons.stream()
            .sorted(Comparator.comparing(Person::secondName)
                            .thenComparing(Person::firstName)
                            .thenComparing(Person::createdAt))
            .toList();
  }
  public static class PersonComparator implements Comparator<Person>{

    @Override
    public int compare(Person o1, Person o2) {
      int equalsSecondName = o1.secondName().compareTo(o2.secondName());
      if(equalsSecondName != 0){
        return equalsSecondName;
      }
      int equalsFirstName = o1.firstName().compareTo(o2.firstName());
      if(equalsFirstName != 0){
        return equalsFirstName;
      }
      return o1.createdAt().compareTo(o2.createdAt());
    }
  }
}
