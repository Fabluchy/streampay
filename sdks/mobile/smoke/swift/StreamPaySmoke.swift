import Foundation

/**
 * Smoke coverage for the generated UniFFI surface. Each function below maps to one
 * cell of the CI matrix (platform x binding surface); see sdks/mobile/README.md.
 */

class SmokeTransport: RpcReadTransport {
    func simulate(contractId: String, functionName: String, argsJson: String) throws -> String {
        return ""
    }
}

// Client construction cell.
func streamPayClientConstructionSmoke() {
    let transport = SmokeTransport()
    let client = StreamPayMobile(contractId: "C...YOUR_CONTRACT", transport: transport)
    _ = client
}

// Read call encoding cell.
func streamPayReadCallEncodingSmoke(_ client: StreamPayMobile) throws {
    let stream = try client.getStream(streamId: 1)
    let id: UInt64 = stream.id
    let status = stream.status
    let oracle: Bool? = stream.useOracle
    let available: String = try client.available(streamId: 1)
    let recipientIds: [UInt64] = try client.recipientStreams(
        recipient: "GAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAWHF",
        offset: 0,
        limit: 50
    )
    let senderIds: [UInt64] = try client.senderStreams(
        sender: "GAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAWHF",
        offset: 0,
        limit: 50
    )
    _ = (id, status, oracle, available, recipientIds, senderIds)
}

// Error mapping cell.
func streamPayErrorMappingSmoke(_ client: StreamPayMobile) {
    do {
        _ = try client.getStream(streamId: 2)
    } catch let e as StreamPayError {
        let code = e.code()
        let name = e.name()
        _ = (code, name)
    } catch {
        // ignore
    }
}

// Vector conformance subset cell.
func streamPayVectorConformanceSmoke(_ client: StreamPayMobile) throws {
    let view = try client.decodeGetStream(resultXdr:
        "AAAAEQAAAAEAAAALAAAADwAAAApjYW5jZWxhYmxlAAAAAAAAAAAAAAAAAA8AAAAHZGVwb3NpdAAAAAAKAEGJN0vGp++dsi0OVgQYkwAAAA8AAAAIZW5kX3RpbWUAAAAFAAAAAAAAA+gAAAAPAAAAAmlkAAAAAAAFAAAAAAAAAAEAAAAPAAAACXJlY2lwaWVudAAAAAAAABIAAAABAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAQAAAAPAAAABnNlbmRlcgAAAAAAEgAAAAEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAwAAAA8AAAAKc3RhcnRfdGltZQAAAAAABQAAAAAAAAAAAAAADwAAAAZzdGF0dXMAAAAAABAAAAABAAAAAQAAAA8AAAAGQWN0aXZlAAAAAAAPAAAABXRva2VuAAAAAAAAEgAAAAFI8ba4vA1g9xQN1JthIPuvPNurKtrupjExPZ8LrpUy8QAAAA8AAAAKdXNlX29yYWNsZQAAAAAAAAAAAAAAAAAPAAAACXdpdGhkcmF3bgAAAAAAAAoAAAAAAAAAAAAAAAAAAAAA")
    let id: UInt64 = view.id
    let deposit: String = view.deposit
    _ = (id, deposit)
}

// Aggregated entry point kept for backwards compatibility with the smoke script.
func streamPaySmoke(_ client: StreamPayMobile) throws {
    try streamPayReadCallEncodingSmoke(client)
    streamPayErrorMappingSmoke(client)
    try streamPayVectorConformanceSmoke(client)
}
