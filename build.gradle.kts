plugins {
  base
}

val publicationVersion = version.toString()
val publishedVersionFile = layout.buildDirectory.file("published-version.txt")

tasks.register("publish") {
  group = "publishing"
  description = "Records the version for the deployment simulation."
  dependsOn("build")
  inputs.property("version", publicationVersion)
  outputs.file(publishedVersionFile)

  doLast {
    val outputFile = publishedVersionFile.get().asFile
    outputFile.parentFile.mkdirs()
    outputFile.writeText("$publicationVersion\n")
  }
}
