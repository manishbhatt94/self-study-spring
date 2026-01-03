package constructorBased.unambiguous;

public class ThingOne {

	private final ThingTwo thingTwo;
	private final ThingThree thingThree;

	public ThingOne(ThingTwo thingTwo, ThingThree thingThree) {
		super();
		this.thingTwo = thingTwo;
		this.thingThree = thingThree;
	}

	public void doYourThing() {
		System.out.println("Do Your Thing!~");
		thingTwo.doSecondThing();
		thingThree.doThirdThing();
	}

}
