plugins {
  base
}

tasks.register("publish") {
  dependsOn("build")
}
