# Roko Wallet wiki

The project wiki, as an [Astro Starlight](https://starlight.astro.build) site with navigation, search and dark mode.

Pages are Markdown files in `src/content/docs/`. Each page needs a `title` in its frontmatter, and pages link to each other with site routes (`/components/module-shared-ui-core/#primarybutton`).

- `index.md` – home page
- `component-list.md` – every composable in the app (name and path)
- `components/` – the used components: one page per module, plus `images/`

```bash
npm install
npm run dev      # http://localhost:4321
npm run build    # static site in dist/
npm run preview  # serve dist/
```

Requires Node 22.12 or newer.

## Component images

Each component image comes from a `@Preview` next to the component in the app's source, with static sample data, rendered in the light and dark theme. Screens with a Paparazzi screenshot test use that test's committed baseline instead.

Each module's `WikiPreviewsTest` (in `src/test`) lists which preview shows which component. To re-render all images after changing a component or its preview:

```bash
wiki/scripts/render-images.sh
```

It runs the `WikiPreviewsTest`s with `-Pwiki` (they're skipped otherwise, so they never become screenshot baselines), crops the snapshots with `scripts/CropImages.java` and writes them to `src/content/docs/components/images/` as `Name.png` and `Name-dark.png`.
