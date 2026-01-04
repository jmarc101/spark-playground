package example

import org.apache.spark.sql.SparkSession

object Hello extends App {
  val spark = SparkSession.builder()
    .appName("Playground")
    .master("local[*]")
    .getOrCreate()

  import spark.implicits._

  val df = Seq(
    ("alice", 1),
    ("bob", 2)
  ).toDF("name", "id")

  df.show()

  spark.stop()
}
