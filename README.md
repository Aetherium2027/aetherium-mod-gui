# AETHERIUM GUI MOD

Integrador de interfaces para AETHERIUM en Fabric 1.21.4 / Java 21.

Versión actual: `0.2.4`.

IMAGENES y PACK se declaran como integraciones opcionales: el integrador conserva sus pantallas fallback si falta alguno de ellos.

- Registra rutas estables `aetherium:player/*` y `aetherium:architect/*`.
- Abre IMAGENES para Razas, Clases y Habilidades cuando está instalado y conserva fallback si falta.
- Pasa la pantalla de origen para que ESC y Cerrar regresen al menú anterior.
- IMAGENES puede reutilizar AETHERIUM-PACK como motor visual; el integrador no duplica su renderizador.
- Recibe la orden de apertura del servidor por `aetherium:ui`; la autorización del panel Arquitecto se valida en Paper antes de enviarla.

GUI-MOD coordina navegación. CONTROLGUI conserva permisos y acciones; IMAGENES presenta catálogos y fichas; PACK dibuja los componentes visuales compartidos.
