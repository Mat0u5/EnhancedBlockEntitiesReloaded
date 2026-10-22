plugins {
	id("mod-platform")
	id("net.neoforged.moddev")
}

platform {
	loader = "neoforge"
	dependencies {
		required("minecraft") {
			forgeVersionRange = "[${prop("deps.minecraft")}]"
		}
		required("neoforge") {
			forgeVersionRange = "[1,)"
		}
	}
}

neoForge {
	version = property("deps.neoforge") as String
	accessTransformers.from(rootProject.file("access/aw/${stonecutter.current.version}.cfg"))
	validateAccessTransformers = true

	runs {
		register("client") {
			client()
			gameDirectory = file("run/")
			ideName = "NeoForge Client (${stonecutter.active?.version})"
			programArgument("--username=Player")
			disableIdeRun()
		}
		register("server") {
			server()
			gameDirectory = file("run/")
			ideName = "NeoForge Server (${stonecutter.active?.version})"
			disableIdeRun()
		}
	}

	mods {
		register(property("mod.id") as String) {
			sourceSet(sourceSets["main"])
		}
	}
	sourceSets["main"].resources.srcDir("${rootDir}/versions/datagen/${stonecutter.current.version.split("-")[0]}/src/main/generated")
}

repositories {
	mavenLocal()
	mavenCentral()
	strictMaven("https://api.modrinth.com/maven", "maven.modrinth") { name = "Modrinth" }
}

configurations.all {
	resolutionStrategy.cacheDynamicVersionsFor(0, TimeUnit.SECONDS)
}

dependencies {
	implementation(libs.moulberry.mixinconstraints)
	jarJar(libs.moulberry.mixinconstraints)

	if (prop("deps.sodium_version").isNotEmpty()) {
		compileOnly("maven.modrinth:sodium:${prop("deps.sodium_version")}")
	}

	if (stonecutter.eval(stonecutter.current.version, ">=1.20")) {
		if (prop("deps.matlib.local").equals("true", ignoreCase = true)) {
			implementation("net.mat0u5:matlib-neoforge-${prop("deps.minecraft")}:local-+")
		}
		else {
			implementation("maven.modrinth:matlib:neoforge-${prop("deps.matlib")}+${prop("deps.minecraft")}")
		}

		compileOnly("com.google.auto.service:auto-service-annotations:1.1.1")
		annotationProcessor("com.google.auto.service:auto-service:1.1.1")
	}
}

tasks.named("createMinecraftArtifacts") {
	dependsOn(tasks.named("stonecutterGenerate"))
}

tasks.named<ProcessResources>("processResources") {
	from(rootProject.file("access/aw/${stonecutter.current.version}.cfg")) {
		into("META-INF")
		rename { "accesstransformer.cfg" }
		duplicatesStrategy = DuplicatesStrategy.INCLUDE
	}
}
