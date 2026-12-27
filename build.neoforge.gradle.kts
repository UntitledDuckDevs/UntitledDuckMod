plugins {
	id("mod-platform")
	id("net.neoforged.moddev")
}

platform {
	loader = "neoforge"
	dependencies {
		required("minecraft") {
			forgeLikeVersionRange = prop("deps.minecraft")
		}
		required("neoforge") {
			forgeLikeVersionRange.set("[${prop("deps.neoforge")},)")
		}
		required("geckolib") {
			slug("geckolib")
			forgeLikeVersionRange.set("[${prop("deps.geckolib")},)")
		}
		optional("jade") {
			slug("jade")
			forgeLikeVersionRange.set("[${prop("deps.jade")},)")
		}
		if (sc.current.parsed < "1.21.11") {
			optional("incubation") {
				forgeLikeVersionRange.set("[5.0,)")
				forgeOrdering.set("AFTER")
			}
		}
	}
}

val geckolibGroup = if (sc.current.parsed >= "26.1.2") "com.geckolib" else "software.bernie.geckolib"
val geckolibMinecraft = if (sc.properties.contains("deps.geckolib-minecraft")) prop("deps.geckolib-minecraft") else prop("deps.minecraft")
val jeiMinecraft = if (sc.properties.contains("deps.jei-minecraft")) prop("deps.jei-minecraft") else prop("deps.minecraft")

neoForge {
	version = prop("deps.neoforge")

	if (sc.properties.contains("deps.parchment")) parchment {
		val (mc, ver) = prop("deps.parchment").split(':')
		mappingsVersion = ver
		minecraftVersion = mc
	}

	runs {
		val devJvmArgs = propsList("mod", "dev_jvm_args") +
			propsList("mod", "dev_jvm_args_mixin_debug")
		register("client") {
			client()
			gameDirectory = file("run/")
			ideName = "NeoForge Client (${stonecutter.current.version})"
			programArgument("--username=Dev")
			jvmArguments.addAll(devJvmArgs)
		}
		register("server") {
			server()
			gameDirectory = file("run/")
			ideName = "NeoForge Server (${stonecutter.current.version})"
			jvmArguments.addAll(devJvmArgs)
		}
	}

	mods {
		register(prop("mod.id")) {
			sourceSet(sourceSets["main"])
		}
	}
}

sourceSets["main"].resources.srcDir("${rootDir}/versions/datagen/${sc.current.version}/src/main/generated")

repositories {
	mavenCentral()
	strictMaven("https://maven.blamejared.com", "mezz.jei", "net.mezzdev.config") { name = "BlameJared" }
	strictMaven("https://api.modrinth.com/maven", "maven.modrinth") { name = "Modrinth" }
	strictMaven("https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/", "software.bernie.geckolib", "com.geckolib", "com.eliotlash.mclib") { name = "GeckoLib" }
}

dependencies {
	implementation("$geckolibGroup:geckolib-neoforge-$geckolibMinecraft:${prop("deps.geckolib")}")
	compileOnly("maven.modrinth:jade:${prop("deps.jade")}+neoforge")
	runtimeOnly("maven.modrinth:jade:${prop("deps.jade")}+neoforge")
	if (sc.properties.contains("deps.jei")) {
		runtimeOnly("mezz.jei:jei-$jeiMinecraft-neoforge:${prop("deps.jei")}")
	}
	if (sc.current.parsed < "1.21.11") {
		compileOnly("maven.modrinth:incubation:5.0.2")
		compileOnly("maven.modrinth:blueprint:8.1.1")
	}
}

tasks.named("createMinecraftArtifacts") {
	dependsOn(tasks.named("stonecutterGenerate"))
}
