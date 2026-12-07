name := "langchain4j"
organization := "objektwerks"
version := "5.0.0"
scalaVersion := "3.10.2-RC1"
libraryDependencies ++= {
  val langchain4jVersion = "1.13.0"
  Seq(
    "dev.langchain4j" % "langchain4j" % langchain4jVersion,
    "dev.langchain4j" % "langchain4j-open-ai" % langchain4jVersion,
    "ch.qos.logback" % "logback-classic" % "1.6.6"
  )
}
scalacOptions ++= Seq(
  "-Wunused:all"
)
