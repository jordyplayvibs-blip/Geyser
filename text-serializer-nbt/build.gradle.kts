plugins {
    id("geyser.base-conventions")
}

group = "org.geysermc.mcprotocollib"
version = "0.2.1"

dependencies {
    api(libs.adventure.api)
    api(libs.cloudburst.nbt)
    api(libs.jspecify)
    compileOnly(libs.jetbrains.annotations)
}
