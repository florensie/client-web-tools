plugins {
	id("net.fabricmc.fabric-loom-remap")
	`maven-publish`
}

version = providers.gradleProperty("mod_version").get()
group = providers.gradleProperty("maven_group").get()

base {
	archivesName = providers.gradleProperty("archives_base_name")
}

repositories {
}

loom {
	splitEnvironmentSourceSets()

	mods {
		register("client-web-tools") {
			sourceSet(sourceSets.getByName("client"))
		}
	}
}

dependencies {
	minecraft("com.mojang:minecraft:${providers.gradleProperty("minecraft_version").get()}")
	mappings(loom.officialMojangMappings())
	modImplementation("net.fabricmc:fabric-loader:${providers.gradleProperty("loader_version").get()}")

	// Required for kotlin stdlib only
	modRuntimeOnly("net.fabricmc:fabric-language-kotlin:1.13.9+kotlin.2.3.10")

	modImplementation(include("io.javalin:javalin:7.1.0") {})
	include("jakarta.servlet:jakarta.servlet-api:6.0.0")
	include("org.eclipse.jetty:jetty-server:12.1.6")
	include("org.eclipse.jetty:jetty-http:12.1.6")
	include("org.eclipse.jetty:jetty-io:12.1.6")
	include("org.eclipse.jetty:jetty-session:12.1.6")
	include("org.eclipse.jetty:jetty-security:12.1.6")
	include("org.eclipse.jetty:jetty-util:12.1.6")
	include("org.eclipse.jetty.ee10:jetty-ee10-servlet:12.1.6")
}

tasks.processResources {
	inputs.property("version", version)

	filesMatching("fabric.mod.json") {
		expand("version" to version)
	}
}

tasks.withType<JavaCompile>().configureEach {
	options.release = 21
}

java {
	sourceCompatibility = JavaVersion.VERSION_21
	targetCompatibility = JavaVersion.VERSION_21
}

tasks.jar {
	inputs.property("archivesName", base.archivesName)

	from("LICENSE") {
		rename { "${it}_${base.archivesName.get()}" }
	}
}
