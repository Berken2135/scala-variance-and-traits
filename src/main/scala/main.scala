//Ex1
// Ability trait
trait CanFly {
  def fly(): String = "I'm flying yeey"
}

// Animal base
trait Animal {
  def name: String
}

// New animal class
final case class Eagle(name: String) extends Animal with CanFly


//Ex2 cage kafes occupant kafesin içindeki canlı canlı da A tipinde bir tane a var  a type demek
//covariance olduğu için a değiştirilemez  occupant canlının kendisi a sadece return edilir
//covariant(produce) demek sadece üretilir demek içine yeni değer koyamazsın miras aynı yönde subtype
trait Cage[+A] {
  def occupant: A

  def map[B](f: A => B): Cage[B] = //A yı b ye çevirirsen sana b içerene bir cage veririm
    SimpleCage(f(occupant)) //var olan a yı kullanıyoruz ondan dolayı covariance bozulmuyor

  //helper method kafesin içinde ne olduğunu yazdırmak için
  def description: String =
    s"Cage contains: $occupant"

  //hocanın eklediği tarzda bir method: içindeki canlıyı yazdırır
  //A parametre olarak alınmıyor, fonksiyonla kullanılıyor = covariance bozulmaz
  def printOccupantInfo(toText: A => String): Unit =
    println(toText(occupant))
}

final case class SimpleCage[+A](occupant: A) extends Cage[A]

//a yı parametre olarak alır ama geri döndürmez supertype dışarıdan değer alır
//Ex3 contravariance(to consume) demek sadece tüketilir hiçbir şey döndüremezsin miras yönü ters
trait Trainer[-A] {
  //hocanın istediği train metodu ekrana yazdırmalı
  def train(animal: A): Unit
}

final class AnyAnimalTrainer extends Trainer[Animal] {
  override def train(animal: Animal): Unit =
    println(s"Training ${animal.name}")
}


//Ex4


object Main {
  def main(args: Array[String]): Unit = {

    val eagleCage: Cage[Eagle] = SimpleCage(Eagle("Aquila"))
    val animalCage: Cage[Animal] = eagleCage   // covariance subtype

    val animalTrainer: Trainer[Animal] = new AnyAnimalTrainer
    val eagleTrainer: Trainer[Eagle] = animalTrainer // contravariance supertype

    println(animalCage.description)

    //Cage içindeki canlıyı yazdırma örneği
    eagleCage.printOccupantInfo(e => s"Occupant name is: ${e.name}")

    //train zaten print ediyor, o yüzden println yok
    eagleTrainer.train(Eagle("Sky"))
  }
}




