fun main() {
    println(
        Class.forName("groovyjarjarasm.asm.Attribute")
            .kotlin.members.single { it.name == "write" && it.returnType.toString().contains("ByteArray") }
            .returnType
            .run { "${classifier}, ${arguments}" }
    )
}