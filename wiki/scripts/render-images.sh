#!/usr/bin/env bash
# Renders the component images of the wiki from the components' @Preview functions,
# in the light and dark theme, and copies them into src/content/docs/components/images.
#
# The previews to render are listed in each module's WikiPreviewsTest.
# Run from anywhere: wiki/scripts/render-images.sh
set -euo pipefail

repo="$(cd "$(dirname "$0")/../.." && pwd)"
images="$repo/wiki/src/content/docs/components/images"
cd "$repo"

mapfile -t modules < <(
  find feature shared -path '*/src/test/*' -name WikiPreviewsTest.kt | sed 's#/src/test/.*##' | sort -u
)

tasks=()
for module in "${modules[@]}"; do
  tasks+=(":${module//\//:}:recordPaparazziDebug")
done

./gradlew "${tasks[@]}" -Pwiki --tests '*WikiPreviewsTest' --continue --max-workers=6

for module in "${modules[@]}"; do
  java wiki/scripts/CropImages.java "$module/src/test/snapshots/images" "$images" > /dev/null
done

echo "Rendered images for ${#modules[@]} modules into ${images#"$repo"/}"
