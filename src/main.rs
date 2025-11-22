use axum::{
    routing::{get, post},
    Router,
};
use std::net::SocketAddr;
use axiom_rs::Client;
use serde_json::json;
use dotenv::dotenv;

#[tokio::main]
async fn main() {
    dotenv().ok();

    let dataset = std::env::var("AXIOM_DATASET").expect("AXIOM_DATASET no encontrado");

    // Cliente Axiom
    let client = Client::new().unwrap();

    // Enviar log inicial — OBLIGATORIO usar vec![ ... ]
    client
        .datasets
        .ingest(
            &dataset,
            vec![json!({
                "message": "Servidor iniciado",
                "status": "ok"
            })],
        )
        .await
        .unwrap();

    // App de Axum
    let app = Router::new()
        .route("/ping", get(move || {
            let dataset = dataset.clone();
            async move {
                tokio::spawn(async move {
                    let client = Client::new().unwrap();

                    client
                        .datasets
                        .ingest(
                            &dataset,
                            vec![json!({
                                "endpoint": "/ping",
                                "response": "pong"
                            })],
                        )
                        .await
                        .unwrap();
                });

                "pong"
            }
        }))
        .route("/health", get(|| async { "ok" }))
        .route("/cat", post(|| async { "cat created" }));

    let addr = SocketAddr::from(([0, 0, 0, 0], 3000));

    println!("🚀 Servidor corriendo en http://0.0.0.0:3000");

    axum::serve(tokio::net::TcpListener::bind(addr).await.unwrap(), app)
        .await
        .unwrap();
}
