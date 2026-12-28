import IdeSettings.packagePrefix
import sbtunidoc.ScalaUnidocPlugin

ThisBuild / description :=
  "Ranking by pairwise comparison in Scala, with any judge, from a language model to a match."

ThisBuild / homepage := Some(uri("https://github.com/SgtSwagrid/dike"))

ThisBuild / organization         := "com.alecdorrington"
ThisBuild / organizationName     := "SgtSwagrid"
ThisBuild / organizationHomepage := Some(uri("https://github.com/SgtSwagrid"))

// Still in beta: anything may change between minor versions until 1.0.0.
ThisBuild / versionScheme := Some("early-semver")

ThisBuild / licenses :=
  List("MIT" -> uri("https://opensource.org/licenses/MIT"))

ThisBuild / developers := List(Developer(
  id = "SgtSwagrid",
  name = "Alec Dorrington",
  email = "alecdorrington@gmail.com",
  url = uri("https://github.com/SgtSwagrid"),
))

val scala3 = "3.9.0"

ThisBuild / scalaVersion := scala3

ThisBuild / scalacOptions ++= Seq(
  "-explain",
  "-explain-types",
  "-explain-cyclic",
  "-deprecation",
  "-feature",
  "-unchecked",
  "-Wunused:all",
)

// Named after the library so as not to clash with the projects of a build that
// includes this one by reference.
lazy val dike = project
  .in(file("."))
  .enablePlugins(ScalaUnidocPlugin)
  .settings(
    name          := "dike",
    packagePrefix := "com.alecdorrington.dike",
    Dependencies.cats,
    Dependencies.munit,
    // sbt already names the project to Scaladoc, after its artifact, so that
    // name is replaced: an option given twice is warned of.
    ScalaUnidoc / unidoc / scalacOptions ~= { options =>
      val (before, after) = options.span(_ != "-project")
      before ++ Seq("-project", "Dike") ++ after.drop(2)
    },
  )
