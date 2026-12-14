package dev.hyperdesk

fun main() {
    check(DesktopRouting.isDirectScrcpy("Desktop", 5))
    check(DesktopRouting.isDirectScrcpy("scrcpy", 5))
    check(DesktopRouting.isDirectScrcpy("HyperDesk-scrcpy", 5))
    check(DesktopRouting.isDirectScrcpy("DESKTOP", null))
    check(!DesktopRouting.isDirectScrcpy("Desktop", 2))
    check(!DesktopRouting.isDirectScrcpy("HyperDesk", 5))
    check(!DesktopRouting.isDirectScrcpy("Cast display", 5))
    check(!DesktopRouting.needsBridge(36, false))
    check(DesktopRouting.needsBridge(37, false))
    check(!DesktopRouting.needsBridge(37, true))
    check(!DesktopRouting.needsBridge(38, true))
    println("11 display-routing checks passed")
}
