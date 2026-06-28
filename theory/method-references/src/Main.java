import model.Person;
import model.Professor;
import model.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // * Example four: REFERENCE TO AN INSTANCE METHOD OF A CUSTOM OBJECT.
        List<Person> personList = new ArrayList<>();
        personList.add(new Student());
        personList.add(new Professor());
        personList.add(new Student());
        personList.add(new Professor());

        personList.forEach(Person::sayHello); //  REFERENCE TO AN INSTANCE METHOD OF A CUSTOM OBJECT..


    }
}
// METHODS REFERENCES:

/* Example one: FUNCTION REFERENCES
*
        // * Function<Type of input , Type of output> variable_name ...
        Function<Integer, String> change = String::valueOf; //  FUNCTION REFERENCES

        // * Apply is a method of Function , that 'applies'.
        String result = change.apply(100);
        System.out.println("Result is: " + result);
* */

/*  // * Example two: METHODS REFERENCES

        Person carlosPerson = new Person();
        carlosPerson.name = "Carlos";
        Runnable runnable = carlosPerson::sayHello; // METHODS REFERENCES
        runnable.run();
* */

/* // * Example three: CONSTRUCTOR REFERENCES.
*

        // * BiFunction<Type of input, Type of input, Type of output>
        BiFunction<String, Double, Person> createPerson = Person::new; //  CONSTRUCTOR REFERENCES.

        Person carlosPerson = createPerson.apply("Carlos", 1.68);
        System.out.println(carlosPerson);
* */