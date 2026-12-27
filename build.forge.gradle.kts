import org.gradle.language.jvm.tasks.ProcessResources
plugins {
	id("mod-platform")
	id("net.neoforged.moddev.legacyforge")
}

if (sc.current.parsed < "1.21.1") {
	tasks.withType<Javadoc>().configureEach { isFailOnError = false }
}

platform {
	loader = "forge"
	dependencies {
		required("minecraft") {
			forgeLikeVersionRange = prop("deps.minecraft")
		}
		required("forge") {
			forgeLikeVersionRange.set("[${prop("deps.forge")},)")
		}
		required("geckolib") {
			slug("geckolib")
			forgeLikeVersionRange.set("[${prop("deps.geckolib")},)")
		}
		optional("jade") {
			slug("jade")
			forgeLikeVersionRange.set("[${prop("deps.jade")},)")
		}
		optional("incubation") {
			forgeLikeVersionRange.set("[4.0,)")
			forgeOrdering.set("AFTER")
		}
	}
}

legacyForge {
	version = "${prop("deps.minecraft")}-${prop("deps.forge")}"

	val devJvmArgs = propsList("mod", "dev_jvm_args") +
		propsList("mod", "dev_jvm_args_mixin_debug")
	runs {
		register("client") {
			client()
			gameDirectory = file("run/")
			ideName = "Forge Client (${sc.current.version})"
			programArgument("--username=Dev")
			jvmArguments.addAll(devJvmArgs)
		}
		register("server") {
			server()
			gameDirectory = file("run/")
			ideName = "Forge Server (${sc.current.version})"
			jvmArguments.addAll(devJvmArgs)
		}
	}

	mods {
		register(prop("mod.id")) {
			sourceSet(sourceSets["main"])
		}
	}
}

mixin {
	add(sourceSets.main.get(), "${prop("mod.id")}.mixins.refmap.json")
	config("${prop("mod.id")}.mixins.json")
}

sourceSets["main"].resources.srcDir("${rootDir}/versions/datagen/${sc.current.version}/src/main/generated")

repositories {
	mavenCentral()
	strictMaven("https://maven.blamejared.com", "mezz.jei", "net.mezzdev.config") { name = "BlameJared" }
	strictMaven("https://api.modrinth.com/maven", "maven.modrinth") { name = "Modrinth" }
	strictMaven("https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/", "software.bernie.geckolib", "com.geckolib", "com.eliotlash.mclib") { name = "GeckoLib" }
}

dependencies {
	annotationProcessor("org.spongepowered:mixin:${libs.versions.mixin.get()}:processor")
	modImplementation("software.bernie.geckolib:geckolib-forge-${prop("deps.minecraft")}:${prop("deps.geckolib")}")
	modCompileOnly("maven.modrinth:jade:${prop("deps.jade")}+forge")
	modRuntimeOnly("maven.modrinth:jade:${prop("deps.jade")}+forge")
	modRuntimeOnly("mezz.jei:jei-1.20.1-forge:${prop("deps.jei")}")
	modCompileOnly("maven.modrinth:incubation:4.0.4")
	modCompileOnly("maven.modrinth:blueprint:7.1.0")
}

tasks.named("createMinecraftArtifacts") {
	dependsOn(tasks.named("stonecutterGenerate"))
}
tasks.named<ProcessResources>("processResources") {
	val mixinConfig = layout.buildDirectory.file("resources/main/${prop("mod.id")}.mixins.json").get().asFile
	val refmapName = "${prop("mod.id")}.mixins.refmap.json"
	doLast {
		if (!mixinConfig.exists()) return@doLast
		val text = mixinConfig.readText()
		if (text.contains("\"refmap\"")) return@doLast
		mixinConfig.writeText(
			text.replaceFirst(
				"\"minVersion\"",
				"\"refmap\": \"$refmapName\",\n  \"minVersion\""
			)
		)
	}
}
