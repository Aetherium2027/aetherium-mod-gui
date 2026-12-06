# Changelog

## 0.2.2
- Pasa la pantalla de origen al abrir IMAGENES para que ESC y Cerrar regresen al menú anterior.
- Mantiene el fallback si la versión instalada de IMAGENES no ofrece el constructor compatible.

## 0.1.0 - Initial integration scaffold
- Added Fabric 1.21.4 / Java 21 client mod bootstrap.
- Added central screen registry and routing API.
- Added first full-window navigation placeholder and A+E shortcut.
- Added GitHub Actions build and artifact upload.


## 0.1.1
- Added server plugin-message routing for player and Architect menus.
- Added category routes and return navigation.
- Made the A+E shortcut override the inventory action when the chord is pressed.
- Fixed Gradle metadata and Minecraft input API usage.

## 0.1.2
- Replaced vanilla-style buttons with custom full-screen clickable controls.
- Added separate player and Architect Control Center navigation routes.
- Added category landing pages for the Architect departments.


## 0.2.0
- Connected the player Races, Classes and Skills routes to the IMAGENES server-backed catalog screens when the module is installed.
- Preserved category-screen fallback when IMAGENES is absent or cannot be loaded.


## 0.2.1
- Fixed registration order so IMAGENES catalog routes are not overwritten by fallback category screens.
