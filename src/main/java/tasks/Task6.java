package tasks;

import common.Area;
import common.Person;

import java.util.*;
import java.util.stream.Collectors;

/*
Имеются
- коллекция персон Collection<Person>
- словарь Map<Integer, Set<Integer>>, сопоставляющий каждой персоне множество id регионов
- коллекция всех регионов Collection<Area>
На выходе хочется получить множество строк вида "Имя - регион". Если у персон регионов несколько, таких строк так же будет несколько
 */
public class Task6 {

  public static Set<String> getPersonDescriptions(Collection<Person> persons,
                                                  Map<Integer, Set<Integer>> personAreaIds,
                                                  Collection<Area> areas) {
      // Создание карты регионов - O(n) | Линейно перебираем все регионы в исходной коллекции
      Map<Integer, String> areasMap = areas.stream()
              .collect(Collectors.toMap(
                      Area::getId,
                      Area::getName
              ));
      // Создание множества - O(n) | Для каждой персоны получаем множество id регионов, которое приводим к имени региона за O(1) благодаря Map.
      // Итого конечная сложность алгоритма - O(n) по времени (да и по памяти тоже, за счёт создания карты, насколько я могу судить).
      return persons.stream()
              .flatMap(person -> personAreaIds.get(person.id()).stream()
                      .map(area_id -> person.firstName() + " - " + areasMap.get(area_id)))
              .collect(Collectors.toSet());
  }
}
