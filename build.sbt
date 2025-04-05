ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.3.3"

libraryDependencies += "org.scalameta" %% "munit" % "1.1.0" % Test

lazy val root = (project in file("."))
  .settings(
    name := "template-2025-1"
  )