package in.ashokit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import in.ashokit.beans.Car;

@Component
public class AppConfig {
	public AppConfig() {
		System.out.println("constructor :: Appconfig");
	}
	@Bean
	public Car getCar() {
		Car c=new Car();
		return c;
	}
}
