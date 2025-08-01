from pathlib import Path
import re

# Mapeo de identificadores en inglés a español
mappings = {
    # Clases e interfaces
    r'\bMain\b': 'Principal',
    r'\bCourse\b': 'Curso',
    r'\bUser\b': 'Usuario',
    r'\bSubscriber\b': 'Suscriptor',
    r'\bCourseRepo\b': 'RepositorioCurso',
    r'\bCourseService\b': 'ServicioCurso',
    r'\bUserRepo\b': 'RepositorioUsuario',
    r'\bUserService\b': 'ServicioUsuario',
    r'\bSubscriberDBRepo\b': 'RepositorioDBSuscriptor',
    r'\bSubscriberDBService\b': 'ServicioDBSuscriptor',
    r'\bCourseRepoInt\b': 'RepositorioCursoInt',
    r'\bUserRepoInt\b': 'RepositorioUsuarioInt',
    r'\bDatabaseConfig\b': 'ConfiguracionBaseDatos',
    r'\bUserScans\b': 'EscaneosUsuario',
    # Métodos comunes
    r'\bgetAll\b': 'obtenerTodos',
    r'\bfindById\b': 'buscarPorId',
    r'\bcreate\b': 'crear',
    r'\bupdate\b': 'actualizar',
    r'\bdelete\b': 'eliminar',
    r'\bsave\b': 'guardar',
    # Getters y Setters
    r'\bgetId\b': 'obtenerId',
    r'\bsetId\b': 'establecerId',
    r'\bgetName\b': 'obtenerNombre',
    r'\bsetName\b': 'establecerNombre',
    r'\bgetPhone\b': 'obtenerTelefono',
    r'\bsetPhone\b': 'establecerTelefono',
}

# Ajusta esta ruta a donde esté tu carpeta src
base_path = Path(__file__).parent / 'src'

# Procesar todos los .java
for java_file in base_path.rglob('*.java'):
    text = java_file.read_text(encoding='utf-8')
    original = text
    for pattern, replacement in mappings.items():
        text = re.sub(pattern, replacement, text)
    if text != original:
        java_file.write_text(text, encoding='utf-8')
        print(f'Reemplazado en: {java_file}')

print("¡Refactorización completada!")
