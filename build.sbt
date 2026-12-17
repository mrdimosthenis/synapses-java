inThisBuild(List(
  organization := "com.github.mrdimosthenis",
  homepage := Some(url("https://github.com/mrdimosthenis/Synapses")),
  versionScheme := Some("early-semver"),
  licenses := List("MIT" -> url("https://opensource.org/licenses/MIT")),
  developers := List(
    Developer(
      "mrdimosthenis",
      "Dimos Michailidis",
      "mrdimosthenis@hotmail.com",
      url("https://github.com/mrdimosthenis")
    )
  )
))

val scala3Version = "3.3.9"

lazy val root = project
  .in(file("."))
  .settings(
    name := "synapses-java",

    scalaVersion := scala3Version,

    javacOptions ++= Seq("--release", "11"),

    libraryDependencies ++= Seq(
      "com.github.mrdimosthenis" % "synapses_3" % "8.1.0",
      "com.novocode" % "junit-interface" % "0.11" % "test",
      "junit" % "junit" % "4.13.2" % "test",
      "org.apache.commons" % "commons-csv" % "1.14.1" % "test",
      "org.apache.commons" % "commons-lang3" % "3.22.0" % "test"
    ),

    crossPaths := false,
    autoScalaLibrary := false
  )
