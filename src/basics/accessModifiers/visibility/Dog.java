package basics.accessModifiers.visibility;

public class Dog extends Animal {

//	Cannot reduce the visibility of the inherited method from AnimalC
//	private void show()     
//	{ 
//		System.out.println("Child - DogC Show !!!");
//	}

    public void play()
	{
		System.out.println("protected - Child - DogC Play !!!");
	}

//    Assumes private - display() method
//    private void display()
//    {
//        System.out.println("Child - DogC Display !!!");
//    }

}
