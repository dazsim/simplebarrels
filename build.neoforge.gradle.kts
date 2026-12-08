plugins {
    id("net.neoforged.moddev")
    id("neoforge-mutex")
}

// -Pversion=3.0.0-alpha.7 overrides mod.version for test jars
val modVersion = project.version.toString().takeIf { it != "unspecified" } ?: sc.properties.get<String>("mod.version")
val modId = sc.properties.get<String>("mod.id")
val modName = sc.properties.get<String>("mod.name")
val mc = sc.current.version

version = modVersion
group = sc.properties.get<String>("mod.group")
base.archivesName = "$modId-neoforge-$mc"

val requiredJava = when {
    sc.current.parsed >= "26.1" -> JavaVersion.VERSION_25
    else -> JavaVersion.VERSION_21
}

// resources (json, textures, access widener and transformer) per era; 26.2 and 26.3 read the 26.1 files
val era = when {
    sc.current.parsed >= "26.1" -> "26.1"
    else -> "1.21.1"
}
sourceSets.main { resources.srcDir(rootProject.file("src/eras/$era")) }
fun prop(key: String) = runCatching { sc.properties.get<String>(key) }.getOrDefault("")

neoForge {
    version = sc.properties.get<String>("deps.neo_loader")
    accessTransformers.from(rootProject.file("src/eras/$era/META-INF/accesstransformer.cfg"))
    mods {
        register(modId) {
            sourceSet(sourceSets.main.get())
        }
    }
    runs {
        configureEach {
            systemProperty("neoforge.enabledGameTestNamespaces", modId)
        }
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
    jarJar(implementation("com.workshopcraft.workshopcore:workshopcore-neoforge-$mc") {
        version {
            strictly(sc.properties.get<String>("deps.core_range"))
            prefer(sc.properties.get<String>("deps.core"))
        }
    })
}

java {
    withSourcesJar()
    targetCompatibility = requiredJava
    sourceCompatibility = requiredJava
    toolchain.languageVersion = JavaLanguageVersion.of(requiredJava.majorVersion)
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
            "neoforge_version_range" to sc.properties.get<String>("deps.neo_compat"),
            "neoforge_loader_version_range" to sc.properties.get<String>("deps.neo_fml_compat"),
            "logo_key" to if (sc.current.parsed >= "26.2") "iconFile" else "logoFile",
            "pack_min" to prop("mod.pack_min"),
            "pack_max" to prop("mod.pack_max"),
        )
        inputs.properties(props)
        filesMatching(listOf("META-INF/neoforge.mods.toml", "pack.mcmeta")) { expand(props) }
        exclude("fabric.mod.json", "META-INF/mods.toml")
        // 26.3 recipe unlock criteria take "recipes" instead of "recipe"; the 26.1 era advancements still use "recipe"
        if (sc.current.parsed >= "26.3") {
            filesMatching("data/$modId/advancement/**/*.json") {
                filter { line -> line.replace("\"recipe\": \"simplebarrels", "\"recipes\": \"simplebarrels") }
            }
        }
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
            "Implementation-Title" to "neoforge",
            "Implementation-Version" to modVersion,
            "Implementation-Vendor" to sc.properties.get<String>("mod.author"),
            "Built-On-Minecraft" to mc,
        )
    }
}
