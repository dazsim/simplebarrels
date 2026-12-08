plugins {
    id("net.neoforged.moddev.legacyforge")
    id("neoforge-mutex")
}

// -Pversion=3.0.0-alpha.7 overrides mod.version for test jars
val modVersion = project.version.toString().takeIf { it != "unspecified" } ?: sc.properties.get<String>("mod.version")
val modId = sc.properties.get<String>("mod.id")
val modName = sc.properties.get<String>("mod.name")
val mc = sc.current.version
val forge = sc.properties.get<String>("deps.forge")

version = modVersion
group = sc.properties.get<String>("mod.group")
base.archivesName = "$modId-forge-$mc"

sourceSets.main { resources.srcDir(rootProject.file("src/eras/1.20.1")) }

legacyForge {
    version = "$mc-$forge"
    validateAccessTransformers = false
    accessTransformers.from(rootProject.file("src/eras/1.20.1/META-INF/accesstransformer.cfg"))
    mods {
        register(modId) {
            sourceSet(sourceSets.main.get())
        }
    }
    runs {
        register("client") {
            gameDirectory = rootProject.file("runs/${sc.current.project}")
            client()
        }
        register("server") {
            gameDirectory = rootProject.file("runs/${sc.current.project}-server")
            server()
        }
    }
}

repositories {
    maven { url = uri(rootProject.file("../workshopcore-maven")) }
}

dependencies {
    jarJar(implementation("com.workshopcraft.workshopcore:workshopcore-forge-$mc") {
        version {
            strictly(sc.properties.get<String>("deps.core_range"))
            prefer(sc.properties.get<String>("deps.core"))
        }
    })
}

java {
    withSourcesJar()
    targetCompatibility = JavaVersion.VERSION_17
    sourceCompatibility = JavaVersion.VERSION_17
    toolchain.languageVersion = JavaLanguageVersion.of(17)
}

tasks {
    processResources {
        val props = mapOf(
            "version" to modVersion,
            "mod_id" to modId,
            "mod_name" to modName,
            "mod_author" to sc.properties.get<String>("mod.author"),
            "license" to sc.properties.get<String>("mod.license"),
            "credits" to sc.properties.get<String>("mod.credits"),
            "description" to sc.properties.get<String>("mod.description"),
            "minecraft_version_range" to sc.properties.get<String>("mod.mc_compat"),
            "forge_version" to forge,
            "forge_loader_version_range" to sc.properties.get<String>("deps.forge_fml_compat"),
        )
        inputs.properties(props)
        filesMatching(listOf("META-INF/mods.toml", "pack.mcmeta")) { expand(props) }
        exclude("fabric.mod.json", "META-INF/neoforge.mods.toml")
    }

    named("createMinecraftArtifacts") {
        dependsOn("stonecutterGenerate")
    }

    withType<Jar> {
        inputs.property("mod_name", modName)
        from(rootProject.file("LICENSE")) { rename { "${it}_$modName" } }
    }

    jar {
        manifest.attributes(
            "Specification-Title" to modName,
            "Specification-Vendor" to sc.properties.get<String>("mod.author"),
            "Specification-Version" to modVersion,
            "Implementation-Title" to "forge",
            "Implementation-Version" to modVersion,
            "Implementation-Vendor" to sc.properties.get<String>("mod.author"),
            "Built-On-Minecraft" to mc,
        )
        finalizedBy("reobfJar")
    }
}
