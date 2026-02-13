plugins {
    java
    application
}

group = "com.MiguelCampos.tema4gradle"
version = "1.0-SNAPSHOT"

application {
    mainClass.set("com.campos.tema4gradle.Main")
}

repositories {
    mavenCentral()
}

dependencies {

    implementation("dev.langchain4j:langchain4j:0.35.0")
    implementation("dev.langchain4j:langchain4j-open-ai:0.35.0")


    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}


val isWindows = System.getProperty("os.name").lowercase().contains("windows")

tasks.register<Exec>("ollamaVersion") {
    group = "ollama"
    description = "Muestra la versión de Ollama detectando el SO"

    if (isWindows) {
        commandLine("powershell", "-NoProfile", "-Command", "ollama --version")
    } else {
        commandLine("bash", "-c", "ollama --version")
    }
}

tasks.register<Exec>("ollamaPs") {
    group = "ollama"
    description = "Muestra modelos cargados detectando el SO"

    if (isWindows) {
        commandLine("powershell", "-NoProfile", "-Command", "ollama ps")
    } else {
        commandLine("bash", "-c", "ollama ps")
    }
}

tasks.register("llmInfo") {
    group = "ollama"
    description = "Ejecuta comandos de Ollama y muestra info final"
    dependsOn("ollamaVersion", "ollamaPs")

    doLast {
        val so = System.getProperty("os.name")
        println("Demo finalizada con éxito en $so")
    }
}

tasks.test {
    useJUnitPlatform()
}