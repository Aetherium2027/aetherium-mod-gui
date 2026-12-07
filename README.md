# AETHERIUM GUI MOD

Integrador de interfaces para AETHERIUM en Fabric 1.21.4 / Java 21.

Versión actual: `0.2.8`.

RouterScreen y CategoryScreen usan los paneles y botones del motor AETHERIUM-PACK cuando está instalado; conservan dibujo local de respaldo si falta PACK.

IMAGENES y PACK se declaran como integraciones opcionales: el integrador conserva sus pantallas fallback si falta alguno de ellos.

- Registra rutas estables `aetherium:player/*` y `aetherium:architect/*`.
- Abre IMAGENES para Razas, Clases y Habilidades cuando está instalado y conserva fallback si falta.
- Pasa la pantalla de origen para que ESC y Cerrar regresen al menú anterior.
- IMAGENES puede reutilizar AETHERIUM-PACK como motor visual; el integrador no duplica su renderizador.
- Recibe la orden de apertura del servidor por `aetherium:ui`; la autorización del panel Arquitecto se valida en Paper antes de enviarla.

GUI-MOD coordina navegación. CONTROLGUI conserva permisos y acciones; IMAGENES presenta catálogos y fichas; PACK dibuja los componentes visuales compartidos.

 
### 0.2.6
- Decoración visual del router de jugador y Arquitecto con emblemas por categoría.
- Añadido sello AETHERIUM en cabecera y separador ornamental.


### 0.2.7
- Añadida ilustración de cabecera distinta para el Nexus del jugador y el Centro de Control del Arquitecto.
- El arte se carga desde Aetherium Visual Assets si está instalado; sin ese paquete se mantiene la cabecera y la navegación funcional.


## Nexus del jugador y tecla única
- La tecla E abre el panel principal AETHERIUM; una segunda pulsación desde un panel AETHERIUM lo cierra.
- La tecla A ya no forma parte del atajo.
- La acción vanilla de abrir inventario se consume para evitar que se superponga con el Nexus del jugador.
- Con IMAGENES instalado, la ruta principal abre su panel Inicio; sin IMAGENES, se usa AetheriumPlayerMenuScreen como menú alternativo.
- El menú alternativo conecta Razas, Clases, Habilidades, Misiones, Facciones, Mundo y Perfil con las rutas registradas.
- El acceso Arquitecto sigue abriéndose por la orden validada del servidor; E queda reservado para el panel del jugador.


### 0.2.9 — Entrada directa al inventario AETHERIUM
- La ruta `aetherium:player/main` abre primero `AetheriumInventoryScreen` desde IMAGENES.
- Se mantiene fallback a la portada anterior si la clase de inventario no está disponible.
- La tecla E continúa centralizada en GUI-MOD: abre/cierra el panel de jugador y no permite que se abra el inventario vanilla.
