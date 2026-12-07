# Changelog

## 0.2.5
- Conecta RouterScreen y CategoryScreen al motor visual PACK mediante un puente opcional por reflexión.
- Mantiene fallback local si PACK no está instalado o su API no está disponible.

## 0.2.4
- Declara IMAGENES y PACK como integraciones opcionales en los metadatos Fabric.
- Conserva las rutas fallback si falta cualquiera de los módulos.

## 0.2.3
- Sincroniza la versión del integrador y documenta los contratos de navegación con IMAGENES y PACK.
- Mantiene fallback seguro y retorno a la pantalla de origen.

## 0.2.2
- Pasa la pantalla de origen al abrir IMAGENES para que ESC y Cerrar regresen al menú anterior.
- Mantiene fallback si IMAGENES no ofrece el constructor compatible.

## 0.2.1
- Corrige el orden de registro para que las rutas de catálogo de IMAGENES no sean sobrescritas por pantallas fallback.

## 0.2.0
- Conecta Razas, Clases y Habilidades con las fichas de catálogo del servidor cuando IMAGENES está instalado.
- Mantiene pantallas fallback si falta el módulo.

## 0.1.2
- Añade controles gráficos propios y rutas del jugador y Arquitecto.

## 0.1.1
- Añade apertura por mensaje del servidor, navegación de categorías y retorno.

## 0.1.0
- Base Fabric 1.21.4 / Java 21, registro central de pantallas y atajo A+E.

 
## 0.2.6
- Emblemas diferenciados para las categorías del jugador y del Arquitecto.
- Sello central y separador ornamental en la cabecera.


## 0.2.7
- Añadido arte de cabecera celestial para jugador y abismal para Arquitecto.
- El arte es opcional y no bloquea la apertura de los menús si falta el paquete visual.


## 0.2.8
- Añadido Nexus del jugador fallback con tarjetas de navegación y perfil.
- E abre y cierra el panel AETHERIUM; eliminado el atajo A + E.
- Se intercepta la acción vanilla de inventario para evitar la doble apertura con E.
- Añadido registro de mixin cliente y traducciones actualizadas.


## 0.2.9
- Conecta la ruta principal del jugador con el nuevo inventario personalizado de IMAGENES.
- Mantiene fallback seguro a la pantalla de inicio anterior si el módulo de inventario no está disponible.
