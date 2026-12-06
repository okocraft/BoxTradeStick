plugins {
    alias(libs.plugins.paperNms)
}

group = "net.okocraft.boxtradestick"
// The version of the jar and of paper-plugin.yml carries the Minecraft version it is built for.
version = "1.7-mc${libs.versions.paper.get().replaceAfter(".build", "").removeSuffix(".build")}"

repositories {
    mavenCentral()
    maven("https://okocraft.github.io/Box/maven/")
}

paperPlugin {
    paper(libs.paper.api)
    paperDescriptor()
    jarName = "BoxTradeStick-${project.version}"
}

tests {
    junit(libs.junit.bom)
}

dependencies {
    compileOnly("net.okocraft.box:box-api:6.0.0-rc.8")
    compileOnly("net.okocraft.box:box-gui-feature:6.0.0-rc.8")
    compileOnly("net.okocraft.box:box-stick-feature:6.0.0-rc.8")

    testImplementation(libs.junit.jupiter)
}
