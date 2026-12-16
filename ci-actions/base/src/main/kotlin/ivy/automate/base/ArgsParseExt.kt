package ivy.automate.base

import arrow.core.raise.Raise

fun List<String>.parseAsMap(): Map<String, String> {
    return mapNotNull { arg ->
        val values = arg.split("=")
            .takeIf { it.size == 2 } ?: return@mapNotNull null
        values[0] to values[1]
    }.toMap()
}

context(raise: Raise<String>)
fun Map<String, String>.ensureArgument(key: String): String =
    this[key] ?: raise.raise("Argument '$key' is missing.")
