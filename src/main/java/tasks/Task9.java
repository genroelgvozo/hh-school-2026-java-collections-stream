package tasks;

import common.Person;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

/*
Далее вы увидите код, который специально написан максимально плохо.
Постарайтесь без ругани привести его в надлежащий вид
P.S. Код в целом рабочий (не везде), комментарии оставлены чтобы вам проще понять чего же хотел автор
P.P.S Здесь ваши правки необходимо прокомментировать (можно в коде, можно в PR на Github)
 */
public class Task9 {


  // Костыль, эластик всегда выдает в топе "фальшивую персону".
  // Конвертируем начиная со второй
  public List<String> getNames(List<Person> persons) {
    return persons.stream()
            .skip(1) // изменение входного параметра показалось мне лишним, учитывая, что есть skip
            .map(Person::firstName)
            .toList();
  }

  // Зачем-то нужны различные имена этих же персон (без учета фальшивой разумеется)
  public Set<String> getDifferentNames(List<Person> persons) {
    return new HashSet<>(getNames(persons)); // был distinct, но Set уже уберет дубликаты +
    // и в стриме не было смысла, ибо есть конструктор сета, что может сделать множество на основе листа
  }

  // Тут фронтовая логика, делаем за них работу - склеиваем ФИО
  public String convertPersonToString(Person person) {
    return Stream.of(person.secondName(), person.firstName(), person.middleName()) // изменил 2ой secondName на middleName, а также в целом изменил реализацию из-за того, что могут возникнуть лишние пробелы
            .filter(s -> s != null && !s.isBlank())
            .collect(Collectors.joining(" "));
  }

  // словарь id персоны -> ее имя
  public Map<Integer, String> getPersonNames(Collection<Person> persons) {
    // Ставить capacity = 1 не имело вообще никакого смысла.
    // Проверка на containsKey тоже была лишней, ибо все равно значение пары либо изменится, либо нет.
    // В итоге использовал стримы
    return persons.stream()
            .collect(Collectors.toMap(
                    Person::id,
                    this::convertPersonToString,
                    (existing, replacement) -> replacement
            ));
  }

  // есть ли совпадающие в двух коллекциях персоны?
  public boolean hasSamePersons(Collection<Person> persons1, Collection<Person> persons2) {
    Set<Person> set = new HashSet<>(persons1); // Создаем множество из persons1, избавляясь от дубликатов (хотя это для нас не так важно. O(n)
    return persons2.stream().anyMatch(set::contains);
  }

  // Посчитать число четных чисел
  public long countEven(List<Integer> numbers) { // Принимаемая на вход стрима до редактирования кажется неудобной в использовании
    // Также нет смысла использовать поле count. Его я вообще убрал, ибо он больше нигде не нужен
    return numbers.stream().filter(n -> n % 2 == 0).count();
  }

  // Загадка - объясните почему assert тут всегда верен
  // Пояснение в чем соль - мы перетасовали числа, обернули в HashSet,
  // а toString() у него вернул их в сортированном порядке
  void listVsSet() {
    // Так как множество основано на Map, где все значения сета - ключи в мапе, все числа, что были переданы туда (от 1 до 10000) будет прохэшированы.
    // А так как у Integer хэш код - само число, все эти числа попадут последовательно в бакеты, как будто они отсортированы, хотя это просто совпадение.
    List<Integer> integers = IntStream.rangeClosed(1, 10000).boxed().collect(toList());
    List<Integer> snapshot = new ArrayList<>(integers);
    Collections.shuffle(integers);
    Set<Integer> set = new HashSet<>(integers);
    assert snapshot.toString().equals(set.toString());
  }
}
