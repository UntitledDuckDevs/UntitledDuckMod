import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream

plugins {
	id("mod-platform")
	id("dev.kikugie.loom-back-compat")
}

stonecutter {
	replacements.string(current.parsed >= "26.1.2") {
		replace("FabricDataOutput", "FabricPackOutput")
	}
}

if (sc.current.parsed < "1.21.1") {
	tasks.withType<Javadoc>().configureEach { isFailOnError = false }
}

platform {
	loader = "fabric"
	dependencies {
		required("minecraft") {
			fabricLikeVersionRange = prop("deps.minecraft")
		}
		required("fabric-api") {
			slug("fabric-api")
			fabricLikeVersionRange = ">=${prop("deps.fabric-api")}"
		}
		required("fabricloader") {
			fabricLikeVersionRange = ">=${prop("deps.fabric-loader")}"
		}
		required("geckolib") {
			slug("geckolib")
			fabricLikeVersionRange = ">=${prop("deps.geckolib")}"
		}
		optional("jade") {
			slug("jade")
		}
		optional("modmenu") {
			slug("modmenu")
		}
	}
}

val geckolibGroup = if (sc.current.parsed >= "26.1.2") "com.geckolib" else "software.bernie.geckolib"
val geckolibMinecraft = if (sc.properties.contains("deps.geckolib-minecraft")) prop("deps.geckolib-minecraft") else prop("deps.minecraft")
val jeiMinecraft = if (sc.properties.contains("deps.jei-minecraft")) prop("deps.jei-minecraft") else prop("deps.minecraft")

loom {
	val devJvmArgs = propsList("mod", "dev_jvm_args") +
		propsList("mod", "dev_jvm_args_mixin_debug")
	runs.named("client") {
		client()
		generateRunConfig.set(true)
		runDirectory.set(layout.projectDirectory.dir("run"))
		programArguments.add("--username=Dev")
		jvmArguments.addAll(devJvmArgs)
		displayName.set("Fabric Client")
	}
	runs.named("server") {
		server()
		generateRunConfig.set(true)
		runDirectory.set(layout.projectDirectory.dir("run"))
		jvmArguments.addAll(devJvmArgs)
		displayName.set("Fabric Server")
	}
}

fabricApi {
	configureDataGeneration {
		outputDirectory = file("${rootDir}/versions/datagen/${sc.current.version}/src/main/generated")
		client = true
	}
}

tasks.withType<Jar>().configureEach {
	exclude("net/untitledduckmod/platform/fabric/datagen/**")
}

tasks.named<Jar>("jar") {
	doLast {
		val jarFile = archiveFile.get().asFile
		if (!jarFile.exists()) return@doLast
		val tmp = File(jarFile.parentFile, jarFile.name + ".tmp")
		ZipFile(jarFile).use { zip ->
			ZipOutputStream(tmp.outputStream()).use { out ->
				for (entry in zip.entries()) {
					val bytes = zip.getInputStream(entry).readBytes()
					val data = if (entry.name == "fabric.mod.json") {
						String(bytes, Charsets.UTF_8)
							.replace(Regex(""",\s*"fabric-datagen"\s*:\s*\[[^\]]*\]"""), "")
							.toByteArray(Charsets.UTF_8)
					} else bytes
					out.putNextEntry(ZipEntry(entry.name))
					out.write(data)
					out.closeEntry()
				}
			}
		}
		tmp.copyTo(jarFile, overwrite = true)
		tmp.delete()
	}
}

repositories {
	mavenCentral()
	strictMaven("https://maven.blamejared.com", "mezz.jei", "net.mezzdev.config") { name = "BlameJared" }
	strictMaven("https://maven.terraformersmc.com/", "com.terraformersmc") { name = "TerraformersMC" }
	strictMaven("https://api.modrinth.com/maven", "maven.modrinth") { name = "Modrinth" }
	strictMaven("https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/", "software.bernie.geckolib", "com.geckolib", "com.eliotlash.mclib") { name = "GeckoLib" }
}

configurations.all {
	resolutionStrategy {
		force("net.fabricmc:fabric-loader:${prop("deps.fabric-loader")}")
	}
}

dependencies {
	minecraft("com.mojang:minecraft:${prop("deps.minecraft")}")
	if (sc.current.parsed < "26") {
		mappings(loom.layered {
			officialMojangMappings()
			if (sc.properties.contains("deps.parchment"))
				parchment("org.parchmentmc.data:parchment-${prop("deps.parchment")}@zip")
		})
	}
	modImplementation("net.fabricmc:fabric-loader:${prop("deps.fabric-loader")}")
	modImplementation("net.fabricmc.fabric-api:fabric-api:${prop("deps.fabric-api")}")
	modImplementation("$geckolibGroup:geckolib-fabric-$geckolibMinecraft:${prop("deps.geckolib")}")
	modCompileOnly("com.terraformersmc:modmenu:${prop("deps.modmenu")}")
	modLocalRuntime("com.terraformersmc:modmenu:${prop("deps.modmenu")}")
	modCompileOnly("maven.modrinth:jade:${prop("deps.jade")}+fabric")
	modLocalRuntime("maven.modrinth:jade:${prop("deps.jade")}+fabric")
	if (sc.properties.contains("deps.jei")) {
		modLocalRuntime("mezz.jei:jei-$jeiMinecraft-fabric:${prop("deps.jei")}")
	}
}