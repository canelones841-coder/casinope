plugins { java }

group = "me.casino"
version = "1.1.0"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies { compileOnly("io.papermc.paper:paper-api:26.2.build.+") }

java { toolchain.languageVersion.set(JavaLanguageVersion.of(25)) }

tasks.withType<JavaCompile> { options.encoding = "UTF-8" }

tasks.register<Zip>("resourcePack") {
    from("resourcepack")
    archiveFileName.set("Casino-resourcepack.zip")
    destinationDirectory.set(layout.buildDirectory.dir("libs"))
}
tasks.build { dependsOn("resourcePack") }
