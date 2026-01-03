package constructorBased.unambiguous;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UnambiguousContructorArgsDemo {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("unambiguous-beans-def.xml");

		ThingOne thingOne = context.getBean("beanOne", ThingOne.class);
		thingOne.doYourThing();

	}

}
