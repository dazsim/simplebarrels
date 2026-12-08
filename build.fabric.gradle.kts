plugins {
    id("dev.kikugie.loom-back-compat")
}

// -Pversion=3.0.0-alpha.7 overrides mod.version for test jars
val modVersion = project.version.toString().takeIf { it != "unspecified" } ?: sc.properties.get<String>("mod.version")
val modId = sc.properties.get<String>("mod.id")
val modName = sc.properties.get<String>("mod.name")
val mc = sc.current.version

version = modVersion
group = sc.properties.get<String>("mod.group")
base.archivesName = "$modId-fabric-$mc"

val requiredJava = when {
    sc.current.parsed >= "26.1" -> JavaVersion.VERSION_25
    sc.current.parsed >= "1.20.5" -> JavaVersion.VERSION_21
    else -> JavaVersion.VERSION_17
}

// resources (json, textures, access widener and transformer) per era; 26.2 and 26.3 read the 26.1 files
val era = when {
    sc.current.parsed >= "26.1" -> "26.1"
    sc.current.parsed >= "1.21" -> "1.21.1"
    else -> "1.20.1"
}
sourceSets.main { resources.srcDir(rootProject.file("src/eras/$era")) }
fun prop(key: String) = runCatching { sc.properties.get<String>(key) }.getOrDefault("")

repositories {
    maven { url = uri(rootProject.file("../workshopcore-maven")) }
}

dependencies {
    minecraft("com.mojang:minecraft:$mc")
    loomx.applyMojangMappings()
    modImplementation("net.fabricmc:fabric-loader:${sc.properties.get<String>("deps.fabric_loader")}")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${sc.properties.get<String>("deps.fabric_api")}")
    // Workshop Core: the exact jar is nested; no Core classes are referenced at compile time
    val core = "com.workshopcraft.workshopcore:workshopcore-fabric-$mc:${sc.properties.get<String>("deps.core")}"
    implementation(core) { isTransitive = false }
    include(core)
}

loom {
    fabricModJsonPath = rootProject.file("src/main/resources/fabric.mod.json")
    accessWidenerPath = rootProject.file("src/eras/$era/$modId.accesswidener")
    runConfigs.all {
        runDirectory = rootProject.file("runs/${sc.current.project}")
    }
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
            "fabric_minecraft_range" to sc.properties.get<String>("mod.mc_compat"),
            "fabric_loader_version" to sc.properties.get<String>("deps.fabric_loader"),
            "java_version" to requiredJava.majorVersion,
            "pack_min" to prop("mod.pack_min"),
            "pack_max" to prop("mod.pack_max"),
        )
        inputs.properties(props)
        filesMatching(listOf("fabric.mod.json", "pack.mcmeta")) { expand(props) }
        exclude("META-INF/neoforge.mods.toml", "META-INF/mods.toml")
        // 26.3 recipe unlock criteria take "recipes" instead of "recipe"; the 26.1 era advancements still use "recipe"
        if (sc.current.parsed >= "26.3") {
            filesMatching("data/$modId/advancement/**/*.json") {
                filter { line -> line.replace("\"recipe\": \"simplebarrels", "\"recipes\": \"simplebarrels") }
            }
        }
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
            "Implementation-Title" to "fabric",
            "Implementation-Version" to modVersion,
            "Implementation-Vendor" to sc.properties.get<String>("mod.author"),
            "Built-On-Minecraft" to mc,
        )
    }
}
