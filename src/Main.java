public static void main() {

    Book book1 = new Book("Книга_1", "Автор_1", 1869, 1300);
    Book book2 = new Book("Книга_2", "Автор_2", 1866, 672);
    Book book3 = new Book("Книга_3", "Автор_3", 2003, 454);
    Book book4 = new Book("Книга_4", "Автор_4", 2009, 1312);
    Book book5 = new Book("Книга_5", "Автор_5", 2008, 464);
    Book book6 = new Book("Книга_6", "Автор_6", 1997, 309);

    Student student1 = new Student("Иван", new ArrayList<>(Arrays.asList(book1, book3, book5)));
    Student student2 = new Student("Мария", new ArrayList<>(Arrays.asList(book2, book4, book5)));
    Student student3 = new Student("Петр", new ArrayList<>(Arrays.asList(book1, book6, book4)));

    ArrayList<Student> students = new ArrayList<>(Arrays.asList(student1, student2, student3));

    students.stream()
            .peek(System.out::println)
            .flatMap(student -> student.getBooks().stream())
            .sorted((b1, b2) -> Integer.compare(b1.getPageCount(), b2.getPageCount()))
            .distinct()
            .filter(book -> book.getPublicationYear() > 2000)
            .limit(3)
            .findFirst()
            .map(Book::getPublicationYear)
            .ifPresentOrElse(
                    year -> System.out.println("\nГод выпуска первой найденной книги: " + year),
                    () -> System.out.println("\nТакая книга отсутствует.")
            );
}