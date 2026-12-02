ThisBuild / scalaVersion := "3.8.3"
ThisBuild / organization := "com.github.dlagrava"
ThisBuild / version := "0.1.0-SNAPSHOT"
ThisBuild / organizationName := "Daniel Lagrava"
ThisBuild / startYear := Some(2025)
ThisBuild / licenses := Seq(
  "GPL-3.0-or-later" -> url("https://www.gnu.org/licenses/gpl-3.0.html")
)
ThisBuild / homepage := Some(
  url("https://github.com/dlagrava/cellular-automata-scala")
)
ThisBuild / scmInfo := Some(
  ScmInfo(
    url("https://github.com/dlagrava/cellular-automata-scala"),
    "scm:git:git@github.com:dlagrava/cellular-automata-scala.git"
  )
)
ThisBuild / developers := List(
  Developer(
    id = "dlagrava",
    name = "Daniel Lagrava",
    email = "dlagrava@users.noreply.github.com",
    url = url("https://github.com/dlagrava")
  )
)

lazy val root = (project in file("."))
  .settings(
    name := "cellular-automata-scala",
    description := "Generic 2D cellular automata in Scala 3 with a ScalaFX visualizer",
    fork := true,
    Compile / run / mainClass := Some("run")
  )

libraryDependencies += "org.slf4j" % "slf4j-simple" % "2.0.7"
libraryDependencies += "org.scalameta" %% "munit" % "1.3.3" % Test
libraryDependencies += "org.scalafx" %% "scalafx" % "22.0.0-R33"
