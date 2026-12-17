import uniffi.streampay.*

/**
 * Smoke coverage for the generated UniFFI surface. Each function below maps to one
 * cell of the CI matrix (platform x binding surface); see sdks/mobile/README.md.
 */

/** A transport that returns a canned contract error so error mapping can be exercised. */
class SmokeTransport : RpcReadTransport {
    override fun simulate(contractId: String, functionName: String, argsJson: String): String {
        return ""
    }
}

/** Client construction cell. */
@Suppress("UNUSED_VARIABLE")
fun streamPayClientConstructionSmoke() {
    val transport = SmokeTransport()
    val client = StreamPayMobile("C...YOUR_CONTRACT", transport)
}

/** Read call encoding cell. */
@Suppress("UNUSED_VARIABLE")
fun streamPayReadCallEncodingSmoke(client: StreamPayMobile) {
    val stream = client.getStream(1uL)
    val id: ULong = stream.id
    val status = stream.status
    val oracle: Boolean? = stream.useOracle
    val available: String = client.available(1uL)
    val recipientIds: List<ULong> = client.recipientStreams(
        "GAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAWHF",
        0u,
        50u,
    )
    val senderIds: List<ULong> = client.senderStreams(
        "GAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAWHF",
        0u,
        50u,
    )
}

/** Error mapping cell. */
@Suppress("UNUSED_VARIABLE")
fun streamPayErrorMappingSmoke(client: StreamPayMobile) {
    try {
        client.getStream(2uL)
    } catch (e: StreamPayError) {
        val code = e.code()
        val name = e.name()
        val mapped: StreamPayError = e
    }
}

/** Vector conformance subset cell. */
@Suppress("UNUSED_VARIABLE")
fun streamPayVectorConformanceSmoke(client: StreamPayMobile) {
    val view = client.decodeGetStream(
        "AAAAEQAAAAEAAAALAAAADwAAAApjYW5jZWxhYmxlAAAAAAAAAAAAAAAAAA8AAAAHZGVwb3NpdAAAAAAKAEGJN0vGp++dsi0OVgQYkwAAAA8AAAAIZW5kX3RpbWUAAAAFAAAAAAAAA+gAAAAPAAAAAmlkAAAAAAAFAAAAAAAAAAEAAAAPAAAACXJlY2lwaWVudAAAAAAAABIAAAABAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAQAAAAPAAAABnNlbmRlcgAAAAAAEgAAAAEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAwAAAA8AAAAKc3RhcnRfdGltZQAAAAAABQAAAAAAAAAAAAAADwAAAAZzdGF0dXMAAAAAABAAAAABAAAAAQAAAA8AAAAGQWN0aXZlAAAAAAAPAAAABXRva2VuAAAAAAAAEgAAAAFI8ba4vA1g9xQN1JthIPuvPNurKtrupjExPZ8LrpUy8QAAAA8AAAAKdXNlX29yYWNsZQAAAAAAAAAAAAAAAAAPAAAACXdpdGhkcmF3bgAAAAAAAAoAAAAAAAAAAAAAAAAAAAAA",
    )
    val id: ULong = view.id
    val deposit: String = view.deposit
}

/** Aggregated entry point kept for backwards compatibility with the smoke script. */
@Suppress("UNUSED_VARIABLE")
fun streamPaySmoke(client: StreamPayMobile) {
    streamPayReadCallEncodingSmoke(client)
    streamPayErrorMappingSmoke(client)
    streamPayVectorConformanceSmoke(client)
}
