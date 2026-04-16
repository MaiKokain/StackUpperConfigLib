plugins {
    id("java")
    antlr
    id("maven-publish")
    id("idea")
}

group = "yuuria"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    antlr("org.antlr:antlr4:4.13.2")
    implementation("org.apache.logging.log4j:log4j-api:2.25.4")
    implementation("org.apache.logging.log4j:log4j-core:2.25.4")
    implementation("org.apache.logging.log4j:log4j-slf4j2-impl:2.25.4")
    implementation("org.apache.directory.studio:org.apache.commons.io:2.4")
}
tasks.generateGrammarSource {
    maxHeapSize = "512m"
    packageName = "yuuria.stackupper.language"
//    arguments = arguments + listOf("-visitor", "-package", "yuuria.stackupper.language")
//    outputDirectory = file("${layout.buildDirectory.asFile.get()}/generated-src/antlr/main/yuuria/stackupper/language")
}

sourceSets {
    main {
        java {
            srcDir(tasks.generateGrammarSource.map { it.outputDirectory })
        }
    }
}

tasks.jar {
    manifest {
        attributes["FMLModType"] = "GAMELIBRARY"
    }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            groupId = "yuuria.stackupper"
            artifactId = "StackUpperConfigLibrary"
            version = "1"

            from(components["java"])
        }
    }
}

tasks.register("buildAndPublishLocal") {
    dependsOn(listOf("build", "publishToMavenLocal"))
}

idea {
    module {
        generatedSourceDirs.add(file("build/generated-src/antlr/main"))
        sourceDirs.add(file("build/generated-src/antlr/main"))
    }
}