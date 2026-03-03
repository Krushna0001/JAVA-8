package practice;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

public class Demo {
	
	public static void main(String[] args) throws ScriptException {
		
		// 1. Lambda Expression
		
		Runnable r = () -> System.out.println("Hello Java 8");
		r.run();
		
		
		// 2. Functional Interface
		
		interface Myinterface {
			void show();
		}
		
		Myinterface obj = () -> System.out.println("Lambada Running");
		obj.show();
		
		//Predicate<T>
		
		Predicate<Integer> isEven = x -> x % 2 == 0;
		
		System.out.println(isEven.test(10));
		
		//Function <T,R>
		
		Function<String, Integer> length = str -> str.length();
		
		System.out.println(length.apply("krushna"));
		
		//Consumer<T>
		
		Consumer<String> print = name -> System.out.println(name);

		print.accept("Krushna");
		
		//Supplier
		
		Supplier<Double> randomValue = () -> Math.random();

		System.out.println(randomValue.get());
		
		//3. Method Referance
		
		List<String> list = Arrays.asList("A", "B", "C");
		list.forEach(System.out::println);
		
		// 4. Stream api
		
		List<Integer> nums = Arrays.asList(10, 20, 30, 40);

		nums.stream()
		    .filter(n -> n > 20)
		    .map(n -> n * 2)
		    .forEach(System.out::println);
		
		//5. Default method (Interface)
		
		interface Vehicle {
		    default void start() {
		        System.out.println("Starting...");
		    }
		}
		
		//6. Static method (interface)
		
		interface MathUtil {
		    static int add(int a, int b) {
		        return a + b;
		    }
		}

		System.out.println(MathUtil.add(5, 3));
		
		//7. Optional Class
		
		Optional<String> name = Optional.ofNullable(null);
		System.out.println(name.orElse("Default"));
		
		//isPresent(), orElse(), orElseGet(), orElseThrow()
		
		// 8 . Date and Time api 
		
		LocalDate date = LocalDate.now();
		LocalTime time = LocalTime.now();
		LocalDateTime dt = LocalDateTime.now();

		System.out.println(date);
		
		// 9 . Parallel Stream
		
		nums.parallelStream()
	    .forEach(System.out::println);
		
		// 10 . Nashorn JavaScript Engine
		
		ScriptEngine engine =
			    new ScriptEngineManager().getEngineByName("nashorn");
			engine.eval("print('Hello JS')");
	}
}