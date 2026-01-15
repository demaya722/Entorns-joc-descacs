# Activitat: Implementació d'un Joc d'Escacs

## Descripció de l'Activitat
Aquesta activitat consisteix en desenvolupar un programa funcional del joc d'escacs des de zero. Els estudiants hauran de crear un sistema complet que permeti jugar partides d'escacs per terminal, implementant totes les regles bàsiques i gestionant totes les interaccions necessàries.

## Objectius d'Aprenentatge
- Dissenyar i implementar programes complexos amb múltiples components
- Aplicar lògica de validació i regles de joc específiques
- Gestionar estats de programa i fluxos de control
- Crear interfícies d'usuari per a aplicacions de terminal
- Organitzar codi de manera modular i estructurada

## Requeriments Obligatoris

### 1. Inicialització del Joc
- Crear tauler 8×8 amb disposició inicial de peces
- Demanar noms dels jugadors i assignar colors (blanques/negres)
- Assignar torn inicial a les blanques

### 2. Representació Visual
- Mostrar tauler per consola després de cada moviment
- Utilitzar la següent notació:
  - Majúscules per peces blanques: P, T, C, A, Q, K
  - Minúscules per peces negres: p, t, c, a, q, k
  - Punt (.) per caselles buides
  - Coordenades: columnes a-h, files 1-8

### 3. Entrada de Moviments
- Sistema d'entrada amb format "columna fila columna fila" (ex: "e2 e4")
- Validació del format d'entrada
- Opció d'abandonament amb la comanda "Abandonar"

### 4. Moviments de Peces
- Implementar regles correctes per totes les peces:
  - Peó: avançar i capturar en diagonal
  - Torre: moviments horitzontals/verticals
  - Cavall: moviments en "L"
  - Alfil: moviments diagonals
  - Reina: combinació de torre i alfil
  - Rei: una casella en qualsevol direcció
- Validar que els moviments són legals
- Evitar moviments il·legals (fora de tauler, impossibles, etc.)
- No permetre capturar peces pròpies
- Controlar que només es moguin peces del color del torn actual

### 5. Gestió del Joc
- Alternar torns entre jugadors
- Guardar historial de moviments
- Mostrar resum de jugades al final de la partida
- Preguntar si es vol jugar una altra partida
- Mantenir jugadors entre partides (canviant qui juga amb blanques)

## Requeriments Opcionals (Extra)
- Detecció d'escac al rei
- Finalització per escac i mat
- Promoció de peons
- Enroc
- Desfer últim moviment

## Metodologia de Treball

### Fase 1: Disseny
- Crear diagrama de flux del programa
- Planificar estructura modular del codi
- Definir les classes/funcions necessàries

### Fase 2: Implementació
- Dividir el desenvolupament en mòduls:
  - Gestió del tauler
  - Implementació de peces
  - Validació de moviments
  - Interfície d'usuari
- Testar cada component per separat
- Integrar components progressivament

### Fase 3: Proves i Ajustos
- Provar totes les regles implementades
- Verificar el comportament en casos límit
- Optimitzar i refactoritzar codi

## Estructura Modular Recomanada

### Mòduls Principals
1. **Tauler**
   - Representació de l'estat del joc
   - Inicialització i visualització
   - Gestió de posicions de peces

2. **Peces**
   - Classes/funcions per a cada tipus de peça
   - Regles de moviment específiques
   - Validació de moviments legals

3. **Joc**
   - Gestió de torns
   - Control del flux de la partida
   - Historial de moviments

4. **Entrada/Sortida**
   - Lectura de moviments de l'usuari
   - Validació del format d'entrada
   - Visualització del tauler i missatges

## Criteris d'Avaluació
- **Funcionalitat completa**: Implementació de tots els requeriments obligatoris
- **Correctesa**: Regles implementades correctament i sense errors
- **Modularitat**: Codi ben estructurat i organitzat
- **Llegibilitat**: Noms descriptius, comentaris adequats, format consistent
- **Robustesa**: Gestió adequada d'entrades incorrectes i errors
- **Documentació**: Codi ben comentat i estructura clara

## Exemple d'Execució