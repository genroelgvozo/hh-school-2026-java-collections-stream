package tasks;

import common.Person;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/*
Далее вы увидите код, который специально написан максимально плохо.
Постарайтесь без ругани привести его в надлежащий вид
P.S. Код в целом рабочий (не везде), комментарии оставлены чтобы вам проще понять чего же хотел автор
P.P.S Здесь ваши правки необходимо прокомментировать (можно в коде, можно в PR на Github)
 */
public class Task9 {

  private long count;

  // Костыль, эластик всегда выдает в топе "фальшивую персону".
  // Конвертируем начиная со второй
  public List<String> getNames(List<Person> persons) {
    // (Vadim) Заменил удаление объекта на skip
    return persons.stream().skip(1).map(Person::firstName).collect(Collectors.toList());
  }

  // Зачем-то нужны различные имена этих же персон (без учета фальшивой разумеется)
  public Set<String> getDifferentNames(List<Person> persons) {
    // (Vadim) Ненужное использование stream-ов заменил на вызов конструктора с переводом List в HashSet.
    // (Vadim) Строчка стала короче и понятнее.
    return new HashSet<>(getNames(persons));
  }

  // Тут фронтовая логика, делаем за них работу - склеиваем ФИО
  public String convertPersonToString(Person person) {
    // (Vadim) Убрал многострочные if-else с конкатенацией not null строк в одну строку
    // и заменил на stream. Как итог - строчек меньше, код не менее понятный и, насколько я понимаю, чуть быстрее (Idea немного помогла).
    return Stream.of(person.secondName(), person.firstName(), person.middleName())
            .filter(Objects::nonNull)
            .collect(Collectors.joining(" "));
}

  // словарь id персоны -> ее имя
  public Map<Integer, String> getPersonNames(Collection<Person> persons) {
    // (Vadim) Заменил цикл с условием на stream (строчек стало меньше, читаемость не упала)
    return persons.stream().collect(
            Collectors.toMap(
                    Person::id,
                    this::convertPersonToString,
                    (first, second) -> first
            ));
  }

  // есть ли совпадающие в двух коллекциях персоны?
  public boolean hasSamePersons(Collection<Person> persons1, Collection<Person> persons2) {
    // (Vadim) Исходный алгоритм работал за O(n^2).
    // Использование HashSet позволяет сократить время выполнения за O(n),
    // т.к. мы по хэшу за константное время можем узнать о наличии элемента в множестве.
    HashSet<Person> set = new HashSet<>(persons1);
    for(Person person : persons2){
      if(set.contains(person)){
        return true;
      }
    }
    return false;
  }

  // Посчитать число четных чисел
  // (Vadim) Поменял сигнатуру т.к. заставлять пользователей метода конвертировать коллекцию в stream не очень (наверное)
  // Убрал лишнюю переменную count и использовал стандартный метод count для stream-ов.
  public long countEven(Collection<Integer> numbers) {
    return numbers.stream().
            filter(num -> num % 2 == 0)
            .count();
  }

  // Загадка - объясните почему assert тут всегда верен
  // Пояснение в чем соль - мы перетасовали числа, обернули в HashSet, а toString() у него вернул их в сортированном порядке
  //(Vadim) Рискну предположить, что при приведении перетасованных чисел к HashSet, они возвращаются к исходному порядку
  // т.к. HashSet содержит в себе HashMap, а для Integer метод hash возвращает число, на которое ссылается Integer.
  // А это значит, что числа займут позиции в массиве HashMap по индексам, равным их значениям, т.е. отсортируются по возрастанию.
  // И исходный List у нас тоже был сгенерирован из чисел от 1 до 10000, отсортированных по возрастанию.
  // Небольшая визуализация алгоритма
  // integers = snapshot = {3, 4, 5}
  // Перетасовали integers и получили integers = {4, 3, 5}
  // set = HashSet(integers) =>
  //    1) set = [] [] [] [] []
  //    2) hashCode(4) = 4 => set = [] [] [] [] [4] []
  //    3) hashCode(3) = 3 => set = [] [] [] [3] [4] []
  //    4) hashCode(5) = 5 => set = [] [] [] [3] [4] [5]
  //set.toString = "[3, 4, 5]"
  //snapshot.toString = "[3, 4, 5]"
  void listVsSet() {
    List<Integer> integers = IntStream.rangeClosed(1, 10000).boxed().collect(Collectors.toList());
    List<Integer> snapshot = new ArrayList<>(integers);
    Collections.shuffle(integers);
    Set<Integer> set = new HashSet<>(integers);
    assert snapshot.toString().equals(set.toString());
  }
}
