# Екзаменаційний білет №28 — програмування мовою Java

## Питання 1. Читання із текстових файлів. Дозапис

Текстовий файл зберігає інформацію у вигляді символів. Під час роботи з ним у Java важливо вказати правильне кодування, найчастіше UTF-8, і після роботи закрити файл. Якщо потік не закрити, частина даних може не записатися, а ресурс залишиться зайнятим. Найзручніше для автоматичного закриття використовувати конструкцію try-with-resources.

### Основні способи читання

У сучасній Java для невеликих файлів зручно використовувати клас Files із пакета java.nio.file:

~~~java
Path path = Path.of("notes.txt");

String wholeText = Files.readString(path, StandardCharsets.UTF_8);
List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
~~~

Files.readString() читає весь файл в один рядок, а Files.readAllLines() — у список рядків. Обидва варіанти прості, але весь вміст одразу потрапляє в оперативну пам'ять. Тому вони підходять переважно для невеликих файлів.

Для великих файлів краще читати інформацію послідовно за допомогою BufferedReader:

~~~java
Path path = Path.of("notes.txt");

try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
    String line;
    while ((line = reader.readLine()) != null) {
        System.out.println(line);
    }
} catch (IOException e) {
    System.out.println("Помилка читання: " + e.getMessage());
}
~~~

Метод readLine() повертає черговий рядок без символу перенесення. Коли файл закінчився, він повертає null. BufferedReader використовує буфер, тому не звертається до диска для кожного окремого символу і працює ефективніше.

Ще один сучасний варіант — Files.lines(). Він повертає потік Stream<String> і дозволяє одразу фільтрувати або обробляти рядки:

~~~java
try (Stream<String> lines = Files.lines(path, StandardCharsets.UTF_8)) {
    lines.filter(line -> !line.isBlank())
         .forEach(System.out::println);
}
~~~

Клас Scanner теж може читати файл. Його перевага — зручне розпізнавання чисел, слів та інших типів даних, але для простого построкового читання він зазвичай повільніший за BufferedReader.

### Дозапис у текстовий файл

Звичайний запис без спеціальної опції замінює старий вміст файлу. **Дозапис** означає, що нові дані додаються в кінець, а те, що вже було у файлі, залишається. Для цього використовується StandardOpenOption.APPEND:

~~~java
Path path = Path.of("notes.txt");
String newLine = "Новий запис" + System.lineSeparator();

try {
    Files.writeString(
            path,
            newLine,
            StandardCharsets.UTF_8,
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
    );
} catch (IOException e) {
    System.out.println("Помилка запису: " + e.getMessage());
}
~~~

- CREATE створює файл, якщо його ще немає;
- APPEND ставить позицію запису в кінець файлу;
- System.lineSeparator() додає правильний перенос рядка для операційної системи.

Дозапис також можна зробити через BufferedWriter:

~~~java
try (BufferedWriter writer = Files.newBufferedWriter(
        path,
        StandardCharsets.UTF_8,
        StandardOpenOption.CREATE,
        StandardOpenOption.APPEND)) {
    writer.write("Ще один запис");
    writer.newLine();
}
~~~

У старішому API є FileWriter. Другий параметр true вмикає режим дозапису:

~~~java
try (FileWriter writer = new FileWriter("notes.txt", true)) {
    writer.write("Новий рядок" + System.lineSeparator());
}
~~~

Однак Files.newBufferedWriter() з явним UTF-8 краще показує, яке саме кодування і режим відкриття застосовуються.

### Винятки та важливі моменти

Операції з файлами можуть спричинити IOException, наприклад якщо файл не існує, немає прав доступу, вказано неправильний шлях або сталася помилка диска. Виняток потрібно або обробити через try-catch, або передати вище за допомогою throws.

Перед читанням за потреби можна перевірити Files.exists(path) та Files.isReadable(path). Для запису корисно перевірити Files.isWritable(path). Але навіть після перевірки все одно може виникнути помилка, тому обробка IOException залишається необхідною.

Отже, для невеликого текстового файлу достатньо Files.readString() або Files.readAllLines(), для великого — BufferedReader чи Files.lines(), а для дозапису слід відкрити файл з опціями CREATE і APPEND.

## Питання 2. Програма «Книгарня»

У проєкті створено три класи предметної області:

- Author — ПІБ і рік народження; метод printFullName() виводить ПІБ;
- Book — назва, список авторів, рік видання, кількість сторінок, кількість примірників і ціна; метод printInfo() виводить повну інформацію;
- Bookstore — набір книг; метод printBooksAndTotalValueByAuthor() знаходить книги введеного користувачем автора та рахує вартість усіх їхніх примірників.

У кожного класу є конструктор без параметрів і конструктор з параметрами. У Main створюються тестові об'єкти, демонструються методи класів і зчитується ПІБ автора з консолі.

Бонусну умову теж виконано: клас DatabaseManager через JDBC зберігає авторів і книги в локальну базу H2. Після першого запуску файл бази з'явиться в папці data.

### Запуск

Потрібні JDK 8 або новіша версія та Maven. У корені проєкту виконати:

~~~bash
mvn clean compile exec:java
~~~

Для перевірки можна ввести, наприклад, «Тарас Шевченко». Програма знайде «Кобзар» і «Українську класику», після чого порахує загальну вартість усіх їхніх примірників.
