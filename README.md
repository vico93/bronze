![bronze banner](https://cdn.modrinth.com/data/cached_images/91e53d8a1afce20bfde2054d2f4dea4e2c4c91a4.png)

<h1 align="center" style="text-align: center;">
  <div>
    <a href="https://discord.gg/vEZUkSxwR9">
      <img alt="Discord" src="https://img.shields.io/discord/1272157572379574343?logo=Discord&logoColor=1C1C1C&label=%20&labelColor=5865F2&color=2C2C2C">
    </a>
    <a href="https://modrinth.com/project/bronze">
      <img src="https://img.shields.io/modrinth/dt/bronze?logo=modrinth&amp;label=&amp;suffix=%20&amp;style=flat&amp;color=242629&amp;labelColor=1bd96a&amp;logoColor=1C1C1C" alt="Modrinth Download"/>
    </a>
    <a href="https://www.curseforge.com/minecraft/mc-mods/bronze">
      <img src="https://img.shields.io/curseforge/dt/1010300?logo=curseforge&amp;label=&amp;suffix=%20&amp;style=flat&amp;color=242629&amp;labelColor=F05A28&amp;logoColor=1C1C1C" alt="CurseForge Download"/>
    </a>
  </div>
</h1>

This branch targets Minecraft **26.4.1** on **Fabric** with **Java 25**.
It requires Fabric Loader **0.20.1+**, Fabric API **0.170.0+26.4.1**, and
[KhazodaCore **1.1.0+26.4**](https://maven.khazoda.com/releases/com/khazoda/khazodacore-fabric/1.1.0+26.4/).

Build with `.\gradlew.bat build` in PowerShell or `./gradlew build` on Linux/macOS.
The playable mod jar is written to `export/`.

Farmer's Delight recipes and knives remain optional. The conditional Create and
Alloy Forgery recipes are retained, but neither integration has been verified on
26.4 because compatible Fabric releases were not available during this port.
