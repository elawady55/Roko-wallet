package com.ivy.frp

/**
 * Non suspend function composition. !EXPERIMENTAL!
 */

// Cases:
// A
// () -> B
// (A) -> B

// Eligible 2nd position
// (A) -> B

// () -> B => (B) -> C
@Deprecated("Legacy code. Don't use it, please.")
inline infix fun <B, C> (() -> B).then2(crossinline f: (B) -> C): () -> C = {
    f(this())
}

// (A) -> B => (B) -> C
@Deprecated("Legacy code. Don't use it, please.")
inline infix fun <A, B, C> ((A) -> B).then2(crossinline f: (B) -> C): (A) -> C = { a ->
    val b = this(a)
    f(b)
}

@Deprecated("Legacy code. Don't use it, please.")
fun <T> forward(): (T) -> T = { v: T -> v }
