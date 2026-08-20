import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        Scanner scr = new Scanner(System.in);
        boolean running = true;
        while(running){
            System.out.println("МЕНЮ");
            System.out.println("1. Ввести ученика");
            System.out.println("2. Вывести всех учеников по возрастанию");
            System.out.println("3. Вывести всех учеников по убыванию");
            System.out.println("4. Удалить ученика по индексу");
            System.out.println("5. Выйти из программы");
            String menu = scr.nextLine();
            switch (menu){
                case "1":
                    System.out.println("Создание ученика");
                    try {
                        createStudent(students,scr);
                    }
                    catch (IllegalArgumentException iae){
                        System.out.println("Ошибка ввода: "+iae.getMessage());
                    }
                    break;
                case "2":
                    if(students.isEmpty()){
                        System.out.println("Пока не добавлено ни одного студента");
                    }
                    else{
                        System.out.println("Студенты по возрастанию по ФИО и возврасту:");
                        students.sort(Comparator
                                .comparing(Student::getFullName)
                                .thenComparingInt(Student::getAge));
                        for (Student s: students){
                            System.out.println(s);
                        }
                    }
                    break;
                case "3":
                    if(students.isEmpty()){
                        System.out.println("Пока не добавлено ни одного студента");
                    }
                    else{
                        System.out.println("Студенты по убыванию по ФИО и возврасту");
                        students.sort(Comparator
                                .comparing(Student::getFullName)
                                .thenComparingInt(Student::getAge).reversed());
                        for(Student s: students){
                            System.out.println(s);
                        }
                    }
                    break;
                case "4":
                    System.out.println("Удаление ученика по ID");
                    int id = scr.nextInt();
                    scr.nextLine();
                    int indexToRemove = -1;
                    for(int i=0; i<students.size(); i++){
                        if(students.get(i).getId()==id){
                            indexToRemove=i;
                            break;
                        }
                    }
                    if(indexToRemove==-1){
                        System.out.println("Пользователь с таким ID не найден");
                    }
                    else {
                        students.remove(indexToRemove);
                        System.out.println("Ученик с ID " + id+ " удален");
                    }
                    break;
                case "5":
                    System.out.println("До свидания!");
                    running=false;
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }
    public static void createStudent(List<Student> students, Scanner scr) throws IllegalArgumentException{
        System.out.println("Введите полное имя ученика");
        String fullName = scr.nextLine();
        if(fullName == null || fullName.trim().isEmpty() ){
            throw new IllegalArgumentException("Имя не должно быть пустым");}
        System.out.println("Введите возвраст ученика");
        int age = scr.nextInt();
        scr.nextLine();
        if(age<0 || age>130){
            throw new IllegalArgumentException("Возраст должен быть в границах от 0 до 130");
        }
        System.out.println("Введите класс ученика");
        int schoolClass = scr.nextInt();
        scr.nextLine();
        if(schoolClass<1 || schoolClass>11){
            throw new IllegalArgumentException("Класс должен быть в границах от 1 до 11");
        }
        System.out.println("Введите любимый предмет ученика");
        System.out.println("1. Математика");
        System.out.println("2. Английский язык");
        System.out.println("3. Русский язык");
        System.out.println("4. Музыка");
        System.out.println("5. История");
        Subjects.Subject favoriteSubject = null;
        int fS = scr.nextInt();
        scr.nextLine();
        switch (fS){
            case 1:
                favoriteSubject= Subjects.Subject.MATH;
                break;
            case 2:
                favoriteSubject = Subjects.Subject.ENGLISH;
                break;
            case 3:
                favoriteSubject = Subjects.Subject.RUSSIAN;
                break;
            case 4:
                favoriteSubject = Subjects.Subject.MUSIC;
                break;
            case 5:
                favoriteSubject = Subjects.Subject.HISTORY;
                break;
            default:
                System.out.println("Неизвестный предмет. По умолчанию установили математку");
                favoriteSubject= Subjects.Subject.MATH;
                break;
        }

        Student student=new Student(fullName, age, schoolClass, favoriteSubject);
        if(students.contains(student)){
            System.out.println("Такой ученик уже есть");
        }
        else students.add(student);
        System.out.println("Ученик добавлен");
    }

}