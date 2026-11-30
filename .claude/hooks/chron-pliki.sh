#!/bin/bash
# Hook PreToolUse: blokuje edycję konfiguracji produkcyjnej i plików z sekretami.
PLIK=$(jq -r '.tool_input.file_path')
case "$PLIK" in
  *.env|*application-prod.yml) echo "Plik $PLIK jest chroniony" >&2; exit 2 ;;
esac
exit 0
