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
