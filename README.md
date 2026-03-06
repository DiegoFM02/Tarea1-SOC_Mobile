# SOC Mobile

SOC Mobile es una aplicación diseñada para analistas de seguridad y equipos de respuesta a incidentes (CSIRT). Permite la gestión centralizada de alertas, el monitoreo de logs y la ejecución de acciones defensivas rápidas directamente desde un dispositivo móvil.

## Estructura del Proyecto

La aplicación utiliza una arquitectura de **Single Activity** con múltiples **Fragments** para una navegación fluida y eficiente.

### Activity
- **MainActivity**: Actúa como el host principal de la aplicación. Gestiona la navegación a través de un `BottomNavigationView`, permitiendo al usuario intercambiar entre las diferentes funcionalidades sin perder el contexto.

### Fragments
- **InputFragment (Registro de Incidentes)**: Permite a los analistas ingresar información crítica sobre nuevas amenazas, como direcciones IP sospechosas y descripciones detalladas de payloads o actividades maliciosas utilizando componentes de entrada de texto.
- **ButtonsFragment (Acciones Rápidas)**: Contiene controles para la respuesta inmediata ante incidentes. Incluye botones para aislar hosts de la red, bloquear puertos específicos y un Floating Action Button (FAB) para la creación automática de tickets en Jira.
- **SelectionFragment (Configuración y Selección)**: Permite configurar las preferencias de notificación mediante switches y definir el nivel de severidad de los incidentes (Baja, Media, Alta, Crítica) utilizando RadioButtons.
- **ListFragment (Monitor de Logs)**: Presenta un historial de eventos de seguridad en tiempo real mediante un `ListView`. Los analistas pueden revisar intentos de fuerza bruta, detecciones de malware y actualizaciones del sistema.
- **InfoFragment (Información)**: Muestra detalles técnicos y educativos sobre los componentes utilizados en la aplicación.

## Instrucciones de Uso

1. **Navegación**: Utilice la barra de navegación inferior para desplazarse entre las cinco secciones principales de la app.
2. **Reportar un Incidente**: Diríjase a la pestaña de **Entrada**, ingrese la IP de origen y describa la anomalía detectada.
3. **Ejecutar Acciones**: En la pestaña de **Botones**, puede presionar "Aislar Host" si detecta un compromiso activo. Use el botón flotante (+) para generar un ticket de seguimiento.
4. **Configurar Alertas**: En la sección de **Selección**, asegúrese de tener activadas las notificaciones para no perder eventos críticos y defina la prioridad del incidente actual.
5. **Revisar Historial**: Entre a la pestaña de **Lista** para visualizar los últimos logs del sistema. Al tocar un elemento de la lista, se mostrará un detalle rápido del evento.

## Capturas de pantalla de la aplicación

![Pantalla de Registro de Incidentes](Capturas/RegistroIncidentes.png)
![Acciones rápidas](Capturas/Acciones.png)
![Pantalla Configuración](Capturas/Configuracion.png)
![Pantalla Monitor de Logs](Capturas/Logs.png)
![Pantalla de Información](Capturas/Info.png)