# AETHERIUM GUI MOD

Integrador de interfaces para AETHERIUM en Fabric 1.21.4 / Java 21.

Versión actual: `0.2.2`.

El integrador conserva la pantalla de origen al abrir IMAGENES, de modo que ESC y Cerrar regresan al menú anterior. La integración usa fallback si IMAGENES no está instalado o no ofrece el constructor compatible.

Responsabilidad: coordinar apertura, cierre, navegación y registro de pantallas; conectar AETHERIUM-IMAGENES con AETHERIUM-PACK sin duplicar sus responsabilidades.
