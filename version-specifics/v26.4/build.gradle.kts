repositories {
    maven("https://maven.canvasmc.io/releases") {
        content { includeGroupByRegex("io\\.canvasmc(\\..*)?") }
    }
    maven("https://maven.canvasmc.io/snapshots") {
        content { includeGroupByRegex("io\\.canvasmc(\\..*)?") }
    }
}

dependencies {
    // No Folia dev bundle exists for 26.4 yet; Canvas is the Folia fork we run.
    paperweight.devBundle("io.canvasmc.canvas", "26.4.1.build.1073-beta")
}
